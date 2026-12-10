package edu.daw.ut2_clase_repe.controler;

import edu.daw.ut2_clase_repe.model.Libro;
import edu.daw.ut2_clase_repe.service.LibroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class LibroController {
    //Inyección por constructor (recomendada, ver sección Spring Boot)
    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // Página principal: lista de libros
    @GetMapping("/libros")
    public String listarLibros(Model model) {
        model.addAttribute("libros", libroService.obtenerTodos());
        return "libros";  // → templates/libros.html
    }

    // Detalle de un libro
    @GetMapping("/libros/{id}")
    public String verLibro(@PathVariable Long id, Model model) {
        Libro libro = libroService.buscarPorId(id);
        if (libro == null) {
            // No existe ningún libro con ese id: volvemos al catálogo en vez
            // de mostrar una página de error (la plantilla fallaría con null)
            return "redirect:/libros";
        }
        model.addAttribute("libro", libro);
        return "libro-detalle";  // → templates/libro-detalle.html
    }
}
