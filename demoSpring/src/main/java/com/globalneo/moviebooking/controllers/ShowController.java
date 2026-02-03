package com.globalneo.moviebooking.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

	@RestController
	@RequestMapping("/shows")
	public class ShowController {

	    @GetMapping("/movie/{movieId}")
	    public String getShowsByMovie() {
	        return "Shows for movie";
	    }
	}

