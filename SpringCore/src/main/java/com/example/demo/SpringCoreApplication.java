package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages="com.example.demol1")
public class SpringCoreApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx =
                SpringApplication.run(SpringCoreApplication.class, args);

        ctx.close();
		
	}

}
