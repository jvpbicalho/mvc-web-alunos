package com.exemplo.mvc.controller;

import com.exemplo.mvc.model.Aluno;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

/**
 * CONTROLLER
 * ----------
 * Coordena o fluxo entre a requisição HTTP (View) e o Model.
 * - NÃO valida regra de negócio (isso é responsabilidade do Model).
 * - NÃO renderiza HTML (isso é responsabilidade da View/Thymeleaf).
 * Apenas recebe os dados, aciona o Model e escolhe qual View exibir.
 */
@Controller
public class AlunoController {

    // Armazenamento em memória (didático). Em um projeto real,
    // isso seria substituído por um banco de dados / repositório.
    private final List<Aluno> alunos = new ArrayList<>();

    /**
     * GET /alunos -> exibe o formulário de cadastro.
     */
    @GetMapping("/alunos")
    public String formulario() {
        return "alunos-form"; // nome do template em resources/templates
    }

    /**
     * POST /alunos -> recebe os dados do formulário, cria o Aluno
     * e exibe a lista atualizada.
     */
    @PostMapping("/alunos")
    public String cadastrar(
            @RequestParam String nome,
            @RequestParam String matricula,
            Model model
    ) {
        try {
            // A criação do Aluno dispara a validação dentro do Model.
            alunos.add(new Aluno(nome, matricula));
        } catch (IllegalArgumentException e) {
            // Controller apenas repassa o erro para a View tratar.
            model.addAttribute("erro", e.getMessage());
            return "alunos-form";
        }

        model.addAttribute("alunos", alunos);
        return "alunos-lista";
    }
}
