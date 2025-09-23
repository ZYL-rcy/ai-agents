package com.boyliang.aiagents;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@MapperScan("com.boyliang.aiagents.mapper")
@SpringBootApplication
public class AiAgentsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AiAgentsApplication.class, args);
	}

}
