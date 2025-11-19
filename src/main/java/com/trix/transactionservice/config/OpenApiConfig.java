package com.trix.transactionservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

  @Bean
  public OpenAPI myOpenAPI() {
    // Konfigurasi Server (Opsional, berguna jika nanti ada dev/prod server)
    Server localServer = new Server();
    localServer.setUrl("http://localhost:8080");
    localServer.setDescription("Server Lokal");

    // Konfigurasi Informasi API
    Info info = new Info()
        .title("Transaction Service API")
        .version("1.0")
        .description("API untuk mengelola dan merekap data transaksi keuangan (Live Code Test).");

    return new OpenAPI()
        .info(info)
        .servers(List.of(localServer));
  }
}