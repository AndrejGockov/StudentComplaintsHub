package mk.finki.ukim.studentcomplaintshub.web;

import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.Response;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.service.ComplaintService;
import mk.finki.ukim.studentcomplaintshub.service.ResponseService;
import mk.finki.ukim.studentcomplaintshub.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@AllArgsConstructor
@RequestMapping({"/responses"})
public class ResponseController {
    private final UserService userService;
    private final ResponseService responseService;
    private final ComplaintService complaintService;

    @GetMapping
    public String listAll(@RequestParam(required = false) String complaintTitle,
                          @RequestParam(required = false) ComplaintType complaintType,
                          @RequestParam(required = false) ComplaintStatus updatedComplaintStatus,
                          @RequestParam(defaultValue = "1") int pageNum,
                          @RequestParam(defaultValue = "10") int pageSize,
                          Model model) {
        model.addAttribute("bodyContent", "responses");
        model.addAttribute("responses", responseService.findPage(complaintTitle, complaintType, updatedComplaintStatus, pageNum - 1, pageSize));
        model.addAttribute("complaintTypes", ComplaintType.values());
        model.addAttribute("complaintStatuses", ComplaintStatus.values());

        return "master-template";
    }

    // When a teacher/admin responds to a students complaints
    @PreAuthorize("hasAnyRole('Professor', 'Admin')")
    @PostMapping("/respond/{id}")
    public String create(@PathVariable Long id,
                         @RequestParam String description,
                         @RequestParam ComplaintStatus updatedComplaintStatus,
                         @AuthenticationPrincipal User user,
                         RedirectAttributes redirectAttributes) {
        try {
            responseService.create(id, description, updatedComplaintStatus, user);
            complaintService.updateStatus(id, updatedComplaintStatus);
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/complaints/{id}";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String description,
                         @RequestParam ComplaintStatus updatedComplaintStatus,
                         @AuthenticationPrincipal User user){
        Response response = responseService.findById(id);
        responseService.update(id, description, updatedComplaintStatus, user);
        return "redirect:/complaints/" + response.getComplaint().getId();
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        Response response = responseService.findById(id);
        responseService.deleteById(id);
        return "redirect:/complaints/" + response.getComplaint().getId();
    }
}
