package mk.finki.ukim.studentcomplaintshub.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/complaints"})
public class ComplaintController {

    @GetMapping
    public String listAllComplaints(Model model) {
        return "master-template";
    }

    @PostMapping
    public String create() {
        return "redirect:/";
    }

    // When a teacher/admin responds to a students complaints
    @PostMapping("/respond/{id}")
    public String respond(@PathVariable Long id) {
        return "redirect:/complaints";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        return "redirect:/";
    }
}
