package mk.finki.ukim.studentcomplaintshub.web;

import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.service.ComplaintService;
import mk.finki.ukim.studentcomplaintshub.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@Controller
@RequestMapping({"/complaints"})
public class ComplaintController {
    private final UserService userService;
    private final ComplaintService complaintService;

    @GetMapping
    public String listAllComplaints(Model model) {
        return "master-template";
    }

    @GetMapping("/my-complaints")
    public String myComplaints(Model model){

        return "master-template";
    }

    @GetMapping("/{id}")
    public String findById(@PathVariable Long id, Model model){
        return "master-template";
    }

    @GetMapping("/new-complaint")
    public String addComplaint(Model model) {
        model.addAttribute("bodyContent", "complaint-form");
        model.addAttribute("complaintTypes", ComplaintType.values());
        return "master-template";
    }

    @PostMapping
    public String create(@RequestParam String title,
                         @RequestParam String description,
                         @RequestParam ComplaintType complaintType,
                         @AuthenticationPrincipal User user) {
        complaintService.create(title, description, complaintType, user.getId());
        System.out.println(complaintService.listAll());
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
