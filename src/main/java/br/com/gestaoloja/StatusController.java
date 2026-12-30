package br.com.gestaoloja;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {
    private final JdbcTemplate jdbc;

    public StatusController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/api/status")
    public Status consultar() {
        String banco = jdbc.queryForObject("SELECT DB_NAME()", String.class);
        return new Status("ok", banco);
    }

    public record Status(String situacao, String banco) {}
}