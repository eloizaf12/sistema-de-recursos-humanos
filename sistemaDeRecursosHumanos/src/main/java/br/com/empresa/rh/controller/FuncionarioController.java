package br.com.empresa.rh.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.empresa.rh.entity.Funcionario;
import br.com.empresa.rh.service.FuncionarioService;

@Controller
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioService funcionarioService;

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("funcionario", new Funcionario());
        return "cadastrarFuncionario";
    }

    @PostMapping("/save")
    public String saveFuncionario(@ModelAttribute Funcionario funcionario, Model model) {
        if (funcionarioService.existsByEmail(funcionario.getEmail())) {
            model.addAttribute("mensagemErro", "Funcionário com email " + funcionario.getEmail() + " já cadastrado.");
            return "cadastrarFuncionario";
        }
        funcionarioService.save(funcionario);
        model.addAttribute("mensagemSucesso", "Funcionário cadastrado com sucesso!");
        return "cadastrarFuncionario";
    }

    @GetMapping("/list")
    public String listFuncionario(Model model) {
        model.addAttribute("funcionarios", funcionarioService.findAll());
        return "listarFuncionario";
    }

    @GetMapping("/edit/{id}")
    public String editFuncionario(@PathVariable Long id, Model model) {
        model.addAttribute("funcionario", funcionarioService.findById(id));
        return "editarFuncionario";
    }

    @PostMapping("/edit")
    public String editFuncionarioPost(@ModelAttribute Funcionario funcionario, Model model) {
        if ((!funcionarioService.findById(funcionario.getId()).getEmail().equals(funcionario.getEmail())) 
            && funcionarioService.existsByEmail(funcionario.getEmail())) {
            model.addAttribute("mensagemErro", "Funcionário com email " + funcionario.getEmail() + " já existe.");
            return listFuncionario(model);
        }
        funcionarioService.save(funcionario);
        model.addAttribute("mensagemSucesso", "Funcionário atualizado com sucesso!");
        return listFuncionario(model);
    }

    @GetMapping("/delete/{id}")
    public String deleteFuncionario(@PathVariable Long id, Model model) {
        funcionarioService.deleteById(id);
        model.addAttribute("mensagemSucesso", "Funcionário deletado com sucesso!");
        return listFuncionario(model);
    }
}