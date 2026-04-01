package com.example.Zomato;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ZomatoApplication {
    private static final Logger log =
            LoggerFactory.getLogger(ZomatoApplication.class);

	public static void main(String[] args) {

        log.error("🔥🔥 MAIN METHOD LOG 🔥🔥");
        SpringApplication.run(ZomatoApplication.class, args);
	}

}
