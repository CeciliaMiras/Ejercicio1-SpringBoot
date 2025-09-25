package com.CorporativoX.SpringBoot.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HerlloWorldRestController {
    @GetMapping("/ruta")
    public String helloWorld(){
        return "Hola Mundo!!";
    }
}
