package com.example.lyn_order;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final JdbcTemplate jdbc;

    public OrderController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/customers")
    public List<Map<String, Object>> customers() {
        return jdbc.queryForList("SELECT id, name, phone FROM customers ORDER BY id");
    }

    @GetMapping("/orders")
    public List<Map<String, Object>> orders() {
        return jdbc.queryForList(
    "SELECT o.id, c.name AS customer, o.title, o.quantity, o.status, o.deadline " +
    "FROM orders o JOIN customers c ON o.customer_id = c.id ORDER BY o.id");
    }

    @GetMapping(value = "/form", produces = "text/html; charset=UTF-8")
public String form() {
    return """
        <html><body>
        <h2>注文追加</h2>
        <form method="post" action="/orders">
          顧客ID: <input name="customerId"><br>
          内容: <input name="title"><br>
          数量: <input name="quantity"><br>
          納期: <input type="date" name="deadline"><br>
          <button type="submit">追加</button>
        </form>
        </body></html>
        """;
}
@PostMapping("/orders")
public String addOrder(@RequestParam int customerId,
                       @RequestParam String title,
                       @RequestParam int quantity,
                       @RequestParam String deadline) {
    jdbc.update("INSERT INTO orders (customer_id, title, quantity, deadline) VALUES (?, ?, ?, ?)",
            customerId, title, quantity, java.sql.Date.valueOf(deadline));
    return "追加しました";
}
}