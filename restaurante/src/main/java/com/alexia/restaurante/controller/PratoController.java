package com.alexia.restaurante.controller;

import com.alexia.restaurante.exception.ObjetoNaoEncontradoException;
import com.alexia.restaurante.model.Prato;
import com.alexia.restaurante.repository.PratoRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.naming.Binding;
import java.util.List;

@Controller
@RequestMapping("/pratos") // www.restaurante.com/PRATOS
@RequiredArgsConstructor // cria os construtor do prato controller
public class PratoController {
    private final PratoRepository pratoRepository; // FINAL indica que a classe não pode ser transmitida por herança
    @GetMapping
    public String buscarPratos(Model model) {
        List<Prato> pratos = pratoRepository.findAll();
        model.addAttribute("pratos", pratos);
        return "/pratos/todos-pratos";
    }

    @GetMapping("novo-prato")
    public String novoPrato(Model model) {
        model.addAttribute("prato", new Prato());
        return "/pratos/novo-prato";
    }

    @PostMapping("salvar")
    public String salvarPrato(@Valid Prato prato, BindingResult result, RedirectAttributes redirect) {
        if (result.hasErrors()) return "pratos/novo-prato";
        pratoRepository.save(prato);
        redirect.addFlashAttribute("mensagem", "Prato salvo com sucesso");
        return "redirect:/pratos";
     }

     @PostMapping("{id}/excluir")
    public String excluirPrato(@PathVariable Long id) {
        Prato prato = pratoRepository.findById(id).orElseThrow(() ->
            new ObjetoNaoEncontradoException(String.format("Prato com id %d não encontrado", id))); // SE EU ENCONTRAR O PRATO, TE MANDO O PRATO. SE NÃO, TE MANDO UMA EXCEÇÃO!
     pratoRepository.delete(prato);
     return "redirect:/pratos"; // em métodos post, o redirect é obrigatório nos returns
    }
}
