package com.mrsapien.godamsetu;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class AppApplicationTests {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Test
	void contextLoads() {
	}

	@Test
	void flywayRanV1OnTheFreshDatabase() {
		Integer rows = jdbcTemplate.queryForObject(
				"SELECT count(*) FROM schema_marker", Integer.class);
		assertThat(rows).isEqualTo(1);
	}
}