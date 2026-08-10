package co.javeriana.qu.quiz.controller;

import co.javeriana.qu.quiz.model.producto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class ProductoController {

    @GetMapping("/productos")
    public String listarProductos(Model model) {

        List<Producto> productos = Arrays.asList(
                new Producto("Computador", 2500000, "Tecnología"),
                new Producto("Teclado", 120000, "Tecnología"),
                new Producto("Escritorio", 750000, "Oficina"),
                new Producto("Silla", 450000, "Oficina"),
                new Producto("Monitor", 900000, "Tecnología")
        );

        model.addAttribute("productos", productos);

        return "productos";
    }
}
