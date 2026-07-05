package mk.finki.ukim.studentcomplaintshub.web;

import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/login")
@AllArgsConstructor
public class LoginController {

    @GetMapping
    public String getLoginPage(Model model) {
        model.addAttribute("bodyContent", "login");
        return "master-template";
    }

    @PostMapping
    public String login(Model model, HttpServletRequest req) {
        return "redirect:/products";
//        User user;
//
//        try {
//            user = this.authService.login(username, password);
//            req.getSession().setAttribute("user", user);
//            return "redirect:/products";
//        } catch (RuntimeException e) {
//            model.addAttribute("error", e.getMessage());
//            model.addAttribute("bodyContent", "login");
//            return "master-template";
//        }
    }
}
