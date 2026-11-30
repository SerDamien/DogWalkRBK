package com.rbk.db.real_postgres;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@SpringBootApplication
@RestController
public class RealPostgresApplication {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public static void main(String[] args) {
		SpringApplication.run(RealPostgresApplication.class, args);
	}


	@GetMapping("/repeat/{str}/{times}")
	public String repeat(@PathVariable String str, @PathVariable int times) {
		final String repeat = jdbcTemplate.queryForList("select repeat ('" + str + "', " + times+")", String.class).get(0);
		return String.format("Hello user, repeat string is, according to db: %s!", repeat);
	}
}
