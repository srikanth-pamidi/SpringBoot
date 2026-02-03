package com.globalneo.moviebooking.controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/theatres")
public class TheatreController {

    @GetMapping
    public String getTheatres() {
        return "Theatre list";
    }
}
