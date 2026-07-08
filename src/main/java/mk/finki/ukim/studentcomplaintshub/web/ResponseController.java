package mk.finki.ukim.studentcomplaintshub.web;

import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.service.ComplaintService;
import mk.finki.ukim.studentcomplaintshub.service.ResponseService;
import mk.finki.ukim.studentcomplaintshub.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@AllArgsConstructor
@RequestMapping({"/responses"})
public class ResponseController {
    private final UserService userService;
    private final ComplaintService complaintService;
    private final ResponseService responseService;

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
}
