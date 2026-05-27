package ru.vsu;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(System.getProperty("teach.port",
                System.getenv().getOrDefault("PORT", "8080")));
        String contextPath = System.getProperty("teach.contextPath", "");

        File webapp = resolveWebapp();
        File baseDir = Files.createTempDirectory("teach-tomcat-").toFile();
        baseDir.deleteOnExit();

        Tomcat tomcat = new Tomcat();
        tomcat.setBaseDir(baseDir.getAbsolutePath());
        tomcat.setPort(port);
        tomcat.getConnector();

        Context ctx = tomcat.addWebapp(contextPath, webapp.getAbsolutePath());
        ctx.setParentClassLoader(Main.class.getClassLoader());

        File classes = new File("target/classes").getAbsoluteFile();
        if (classes.exists()) {
            WebResourceRoot resources = new StandardRoot(ctx);
            resources.addPreResources(new DirResourceSet(resources,
                    "/WEB-INF/classes", classes.getAbsolutePath(), "/"));
            ctx.setResources(resources);
        }

        tomcat.start();
        String displayPath = contextPath.isEmpty() ? "/" : contextPath;
        System.out.println("=== Education Management ===");
        System.out.println("Tomcat запущен: http://localhost:" + port + displayPath);
        System.out.println("Чтобы остановить — Ctrl+C");
        tomcat.getServer().await();
    }

    private static File resolveWebapp() throws LifecycleException {
        Path[] candidates = {
                Path.of("src/main/webapp"),
                Path.of("teach/src/main/webapp"),
                Path.of("../src/main/webapp")
        };
        for (Path candidate : candidates) {
            File file = candidate.toAbsolutePath().toFile();
            if (file.exists() && file.isDirectory()) {
                return file;
            }
        }
        throw new LifecycleException("Не найден каталог src/main/webapp. " +
                "Запускайте Main из корня проекта (где лежит pom.xml).");
    }
}
