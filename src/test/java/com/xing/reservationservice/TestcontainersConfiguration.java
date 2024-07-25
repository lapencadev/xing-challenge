package com.xing.reservationservice;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.FixedHostPortGenericContainer;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.utility.DockerImageName;
import org.testcontainers.utility.MountableFile;

@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

    static final GenericContainer<?> MOCK_SERVER_CONTAINER;

    static {
        MOCK_SERVER_CONTAINER = new FixedHostPortGenericContainer("mockserver/mockserver")
                .withFixedExposedPort(8888, 1080)
                .withEnv("MOCKSERVER_INITIALIZATION_JSON_PATH", "/tmp/initializerJson.json")
                .withCopyFileToContainer(MountableFile.forHostPath("docker/mockserver/initializerJson.json"), "/tmp/initializerJson.json");
        MOCK_SERVER_CONTAINER.start();
    }

    @Bean
    @ServiceConnection
    MongoDBContainer mongoDbContainer() {
        return new MongoDBContainer(DockerImageName.parse("mongo:latest"));
    }

}
