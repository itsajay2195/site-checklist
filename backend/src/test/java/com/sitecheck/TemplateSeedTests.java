package com.sitecheck;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class TemplateSeedTests {

	@Autowired
	private JdbcTemplate jdbc;

	@Test
	void loadsAllStandardChecklists() {
		assertThat(lists("DESIGN")).isEqualTo(7);
		assertThat(items("DESIGN")).isEqualTo(74);
		assertThat(lists("CONSTRUCTION")).isEqualTo(14);
		assertThat(items("CONSTRUCTION")).isEqualTo(145);
	}

	private int lists(String stage) {
		return jdbc.queryForObject(
				"SELECT count(*) FROM checklist_template WHERE stage = ?", Integer.class, stage);
	}

	private int items(String stage) {
		return jdbc.queryForObject("""
				SELECT count(*) FROM template_item i
				JOIN checklist_template t ON t.id = i.template_id
				WHERE t.stage = ?""", Integer.class, stage);
	}
}
