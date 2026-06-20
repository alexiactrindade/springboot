package com.alexia.restaurante.controller;


import com.alexia.restaurante.exception.ObjetoNaoEncontradoException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionController {
    @ExceptionHandler(ObjetoNaoEncontradoException.class)

    public String objetoNaoEncontradoException(ObjetoNaoEncontradoException ex, Model model) {
        model.addAttribute("erro", ex.getMessage());
        return "erro";
    }
}
