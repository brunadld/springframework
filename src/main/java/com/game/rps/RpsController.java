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
    
    @GetMapping("/resposta")
    public String select(@RequestParam String option, Model model) {
        String c = computerChoice();

        model.addAttribute("user", option);
        model.addAttribute("computer", c);
        model.addAttribute("result", result(option, c));
        return "resultado";
    }

    public String computerChoice() {
        Random rand = new Random();
        int x = rand.nextInt(1, 3);

        switch (x) {
            case 1:
                return "rock";
            case 2:
                return "paper";
            case 3:
                return "scissors";
            default:
                return "";
        }
    }
    
    public String result(String u, String c) {
        if(c.equals(u)) {
            return "It's a TIE!";
        }

        switch(c) {
            case "rock":
                if(u == "scissors") {
                    return "COMPUTER wins!";
                }
                break;
            
            case "paper":
                if(u == "rock") {
                    return "COMPUTER wins!";
                }
                break;
            
            case "scissors":
                if(u == "paper") {
                    return "COMPUTER wins!";
                }
                break;

            default:
                break;
        }
        
        return "USER wins!";
    }
}
