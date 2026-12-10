package com.example.lyn_order;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class OrderPageController {

    private final JdbcTemplate jdbc;

    public OrderPageController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/orders-page")
    public String ordersPage(Model model) {
        var orders = jdbc.queryForList(
    "SELECT o.id, c.name AS customer, o.title, o.quantity, o.status, o.deadline " +
    "FROM orders o JOIN customers c ON o.customer_id = c.id ORDER BY o.id");
        model.addAttribute("orders", orders);
        return "orders";
    }
@GetMapping("/orders/edit")
public String edit(@RequestParam int id, Model model) {
    var order = jdbc.queryForMap(
        "SELECT * FROM orders WHERE id = ?", id);
    model.addAttribute("order", order);
    return "edit";
}

    @GetMapping("/orders/delete")
public String delete(@RequestParam int id) {
    jdbc.update("DELETE FROM orders WHERE id = ?", id);
    return "redirect:/orders-page";
}

@PostMapping("/orders/update")
public String update(@RequestParam int id,
                     @RequestParam String title,
                     @RequestParam int quantity,
                     @RequestParam String status,
                     @RequestParam String deadline) {
    jdbc.update("UPDATE orders SET title = ?, quantity = ?, status = ?, deadline = ? WHERE id = ?",
            title, quantity, status, java.sql.Date.valueOf(deadline), id);
    return "redirect:/orders-page";
}

}