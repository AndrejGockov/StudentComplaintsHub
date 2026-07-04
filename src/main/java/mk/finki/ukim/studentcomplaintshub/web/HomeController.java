package mk.finki.ukim.studentcomplaintshub.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;

@Controller
@RequestMapping(path = {"/home", "/"})
public class HomeController {
    @GetMapping
    public String home(Model model){
        model.addAttribute("bodyContent", "index");
        return "master-template";
    }

    @GetMapping("/access_denied")
    public String accessDeniedPage(Model model) {
        model.addAttribute("bodyContent", "access-denied");
        return "master-template";
    }
}