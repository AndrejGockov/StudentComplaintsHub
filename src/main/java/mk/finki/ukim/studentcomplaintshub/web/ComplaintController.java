package mk.finki.ukim.studentcomplaintshub.web;

import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.model.enums.Role;
import mk.finki.ukim.studentcomplaintshub.service.ComplaintService;
import mk.finki.ukim.studentcomplaintshub.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@Controller
@RequestMapping({"/complaints"})
public class ComplaintController {
    private final UserService userService;
    private final ComplaintService complaintService;

    @GetMapping
    public String listAll(@RequestParam(required = false) String title,
                          @RequestParam(required = false) String description,
                          @RequestParam(required = false) LocalDateTime createdAt,
                          @RequestParam(required = false) ComplaintType complaintType,
                          @RequestParam(required = false) ComplaintStatus complaintStatus,
                          @RequestParam(defaultValue = "1") int pageNum,
                          @RequestParam(defaultValue = "10") int pageSize,
                          @AuthenticationPrincipal User user,
                          Model model) {
        model.addAttribute("bodyContent", "complaints");
        model.addAttribute("complaints", complaintService.findPage(title, description, createdAt, complaintType, complaintStatus, user, pageNum - 1, pageSize));
        model.addAttribute("complaintTypes", ComplaintType.values());
        model.addAttribute("complaintStatuses", ComplaintStatus.values());

        return "master-template";
    }

    @GetMapping("/{id}")
    public String findComplaintById(@PathVariable Long id,
                                    Model model) {
        model.addAttribute("bodyContent", "");
        model.addAttribute("complaint", complaintService.findById(id));
        return "master-template";
    }

    @PreAuthorize("hasRole('Student')")
    @GetMapping("/new-complaint")
    public String addComplaint(Model model) {
        model.addAttribute("bodyContent", "complaint-form");
        model.addAttribute("complaintTypes", ComplaintType.values());
        return "master-template";
    }

    @PreAuthorize("hasRole('Student')")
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
    @PreAuthorize("hasAnyRole('Professor', 'Admin')")
    @PostMapping("/respond/{id}")
    public String respond(@PathVariable Long id) {
        return "redirect:/complaints";
    }

    @PreAuthorize("hasAnyRole('Professor', 'Admin')")
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        complaintService.deleteById(id);
        return "redirect:/";
    }
}
