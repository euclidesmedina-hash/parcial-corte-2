package com.example.app_cafe.controller;

import com.example.app_cafe.model.Finca;
import com.example.app_cafe.repository.FincaRepository;
import com.example.app_cafe.repository.UsuarioRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/fincas")
public class FincaController {

    private final FincaRepository fincaRepo;
    private final UsuarioRepository usuarioRepo;

    public FincaController(FincaRepository fincaRepo, UsuarioRepository usuarioRepo) {
        this.fincaRepo = fincaRepo;
        this.usuarioRepo = usuarioRepo;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("fincas", fincaRepo.findAll());
        return "finca-lista";
    }

    @GetMapping("/nueva")
    public String mostrarFormulario(Model model) {
        model.addAttribute("finca", new Finca());
        model.addAttribute("usuarios", usuarioRepo.findAll());
        return "finca-formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Finca finca) {
        fincaRepo.save(finca);
        return "redirect:/fincas";
    }

}
