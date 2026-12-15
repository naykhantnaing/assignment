package com.assignment.Assignment1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
   public PageController() {
   }

   @GetMapping({""})
   public String home() {
      return "index";
   }
}
