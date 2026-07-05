package mk.finki.ukim.studentcomplaintshub.web;

import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.enums.Role;
import mk.finki.ukim.studentcomplaintshub.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/register")
@AllArgsConstructor
public class RegisterController {
    private final UserService userService;

    @GetMapping
    public String getRegisterPage(Model model) {
        model.addAttribute("bodyContent", "register");
        model.addAttribute("roles", Role.values());
        return "master-template";
    }

    @PostMapping
    public String register(@RequestParam String firstName,
                           @RequestParam String lastName,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String repeatPassword,
                           @RequestParam Role role,
                           Model model) {
        try {
            userService.register(firstName, lastName, email, password, repeatPassword, role);
            return "redirect:/login";
        } catch (RuntimeException e) {
            model.addAttribute("bodyContent", "register");
            model.addAttribute("roles", Role.values());
            model.addAttribute("error", e.getMessage());
            return "master-template";
        }
    }
}
