package com.game.rps;

import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class RpsController {

    @GetMapping("/")
    public String opt() {
        return "index";
    }

    @GetMapping("/selection")
    public String userName(@RequestParam String username, Model model) {
        model.addAttribute("username", username.toUpperCase());
        return "selection";
    }
    
    
    @GetMapping("/resposta")
    public String select(@RequestParam String option, @RequestParam String username, Model model) {
        String c = computerChoice();

        model.addAttribute("user", option);
        model.addAttribute("computer", c);
        model.addAttribute("result", result(option, c, username));
        model.addAttribute("username", username);
        return "resultado";
    }

    public String computerChoice() {
        Random rand = new Random();
        int x = rand.nextInt(1, 4);

        return switch (x) {
            case 1 -> "rock";
            case 2 -> "paper";
            case 3 -> "scissors";
            default -> "";
        };
    }
    
    public String result(String u, String c, String n) {
        if(c.equals(u)) {
            return "It's a TIE!";
        }

        switch(c) {
            case "rock" -> {
                if(u.equals("scissors")) {
                    return "COMPUTER wins!";
                }
            }
            
            case "paper" -> {
                if(u.equals("rock")) {
                    return "COMPUTER wins!";
                }
            }
            
            case "scissors" -> {
                if(u.equals("paper")) {
                    return "COMPUTER wins!";
                }
            }

            default -> {
            }
        }
        
        return n + " wins!";
    }
}
