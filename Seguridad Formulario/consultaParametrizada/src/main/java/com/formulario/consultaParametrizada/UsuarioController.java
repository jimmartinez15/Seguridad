package com.formulario.consultaParametrizada;


import com.formulario.consultaParametrizada.Usuario;
import com.formulario.consultaParametrizada.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/")
    public String mostrarFormulario() {
        return "formulario";
    }

    @PostMapping("/buscar")
    public String buscarUsuario(@RequestParam("id") Long id, Model model) {
        Usuario usuario = usuarioRepository.findUsuarioByIdParametrizado(id);
        model.addAttribute("usuario", usuario);
        return "resultado";
    }
}
