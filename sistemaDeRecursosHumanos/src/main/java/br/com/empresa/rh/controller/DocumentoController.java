package br.com.empresa.rh.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.empresa.rh.entity.DocumentoPessoal;
import br.com.empresa.rh.service.DocumentoService;

@Controller
@RequestMapping("/documentos")
public class DocumentoController {

    @Autowired
    private DocumentoService documentoPessoalService;

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("documento", new DocumentoPessoal());
        return "cadastrarDocumento";
    }

    @PostMapping("/save")
    public String saveDocumento(@ModelAttribute DocumentoPessoal documento, Model model) {
    	documentoPessoalService.save(documento);
        model.addAttribute("mensagemSucesso", "Documento cadastrado com sucesso!");
        return "cadastrarDocumento";
    }

    @GetMapping("/list")
    public String listDocumentos(Model model) {
        model.addAttribute("documentos", documentoPessoalService.findAll());
        return "listarDocumento";
    }

    @GetMapping("/edit/{id}")
    public String editDocumento(@PathVariable Long id, Model model) {
        model.addAttribute("documento", documentoPessoalService.findById(id));
        return "editarDocumento";
    }

    @PostMapping("/edit")
    public String editDocumentoPost(@ModelAttribute DocumentoPessoal documento, Model model) {
        documentoPessoalService.save(documento);
        model.addAttribute("mensagemSucesso", "Documento atualizado com sucesso!");
        return listDocumentos(model);
    }

    @GetMapping("/delete/{id}")
    public String deleteDocumento(@PathVariable Long id, Model model) {
        documentoPessoalService.deleteById(id);
        model.addAttribute("mensagemSucesso", "Documento deletado com sucesso!");
        return listDocumentos(model);
    }
}