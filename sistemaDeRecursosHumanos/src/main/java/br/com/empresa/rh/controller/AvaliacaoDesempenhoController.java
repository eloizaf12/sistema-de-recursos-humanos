package br.com.empresa.rh.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.empresa.rh.entity.AvaliacaoDesempenho;
import br.com.empresa.rh.service.AvaliacaoService;

@Controller
@RequestMapping("/avaliacoes")
public class AvaliacaoDesempenhoController {

    @Autowired
    private AvaliacaoService avaliacaoDesempenhoService;

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("avaliacao", new AvaliacaoDesempenho());
        return "cadastrarAvaliacao";
    }

    @PostMapping("/save")
    public String saveAvaliacao(@ModelAttribute AvaliacaoDesempenho avaliacao, Model model) {
        avaliacaoDesempenhoService.save(avaliacao);
        model.addAttribute("mensagemSucesso", "Avaliação cadastrada com sucesso!");
        return "cadastrarAvaliacao";
    }

    @GetMapping("/list")
    public String listAvaliacoes(Model model) {
        model.addAttribute("avaliacoes", avaliacaoDesempenhoService.findAll());
        return "listarAvaliacao";
    }

    @GetMapping("/edit/{id}")
    public String editAvaliacao(@PathVariable Long id, Model model) {
        model.addAttribute("avaliacao", avaliacaoDesempenhoService.findById(id));
        return "editarAvaliacao";
    }

    @PostMapping("/edit")
    public String editAvaliacaoPost(@ModelAttribute AvaliacaoDesempenho avaliacao, Model model) {
        avaliacaoDesempenhoService.save(avaliacao);
        model.addAttribute("mensagemSucesso", "Avaliação atualizada com sucesso!");
        return listAvaliacoes(model);
    }

    @GetMapping("/delete/{id}")
    public String deleteAvaliacao(@PathVariable Long id, Model model) {
        avaliacaoDesempenhoService.deleteById(id);
        model.addAttribute("mensagemSucesso", "Avaliação deletada com sucesso!");
        return listAvaliacoes(model);
    }
}