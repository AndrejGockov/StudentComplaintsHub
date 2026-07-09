package mk.finki.ukim.studentcomplaintshub.config;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.model.enums.Role;
import mk.finki.ukim.studentcomplaintshub.service.ComplaintService;
import mk.finki.ukim.studentcomplaintshub.service.ResponseService;
import mk.finki.ukim.studentcomplaintshub.service.UserService;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class DataInitializer {
    private final UserService userService;
    private final ComplaintService complaintService;
    private final ResponseService responseService;

    @PostConstruct
    public void initData() {
        // Don't create duplicates
        if (!userService.findAll().isEmpty()) {
            return;
        }

        // --- Users ---
        User student1 = userService.register("Ana", "Petrova", "ana.petrova@student.mk", "password", "password", Role.Student);
        User student2 = userService.register("Marko", "Ilievski", "marko.ilievski@student.mk", "password", "password", Role.Student);
        User student3 = userService.register("Elena", "Trajkovska", "elena.trajkovska@student.mk", "password", "password", Role.Student);
        User professor = userService.register("Goran", "Stojanov", "goran.stojanov@finki.ukim.mk", "password", "password", Role.Professor);
        User admin = userService.register("Bojana", "Kostova", "bojana.kostova@finki.ukim.mk", "password", "password", Role.Admin);

        // --- Complaints: 10 total, spread across the 3 students ---
        Complaint c1 = complaintService.create("Grade dispute in Databases", "I believe my exam was graded incorrectly, missing 5 points.", ComplaintType.ACADEMIC, student1.getId());
        Complaint c2 = complaintService.create("Broken projector in room 219", "The projector has not worked for two weeks.", ComplaintType.ADMINISTRATIVE, student2.getId());
        Complaint c3 = complaintService.create("Missing scholarship payment", "My scholarship for this month has not been transferred.", ComplaintType.FINANCIAL, student3.getId());
        Complaint c4 = complaintService.create("Unfair group project grading", "Our whole team got the same grade despite unequal contribution.", ComplaintType.ACADEMIC, student1.getId());
        Complaint c5 = complaintService.create("Tuition refund not processed", "I withdrew from a course but was not refunded the tuition difference.", ComplaintType.FINANCIAL, student2.getId());
        Complaint c6 = complaintService.create("Incorrect exam schedule", "Two of my exams were scheduled for the same time slot.", ComplaintType.ADMINISTRATIVE, student3.getId());
        Complaint c7 = complaintService.create("Professor unresponsive to emails", "I've sent 3 emails over 2 weeks without any reply.", ComplaintType.CODE_OF_CONDUCT, student1.getId());
        Complaint c8 = complaintService.create("Library access card not working", "My student card stopped granting library access.", ComplaintType.ADMINISTRATIVE, student2.getId());
        Complaint c9 = complaintService.create("Inappropriate remarks during lecture", "A classmate made offensive comments during a group session.", ComplaintType.CODE_OF_CONDUCT, student3.getId());
        Complaint c10 = complaintService.create("Noisy construction during exams", "Construction noise outside made it hard to concentrate during the exam.", ComplaintType.ADMINISTRATIVE, student1.getId());

        // --- Responses to complaints ---

        // c1: single response, resolved by professor
        responseService.create(c1.getId(),
                "Reviewed the exam. The grading was correct; points were miscounted on my end initially, but confirmed accurate on re-check.",
                ComplaintStatus.RESOLVED, professor);
        complaintService.updateStatus(c1.getId(), ComplaintStatus.RESOLVED);

        // c2: two responses - first moves to under investigation, second resolves it
        responseService.create(c2.getId(),
                "Maintenance has been notified and a replacement projector is being sourced.",
                ComplaintStatus.UNDER_INVESTIGATION, admin);
        responseService.create(c2.getId(),
                "New projector installed and tested. Issue resolved.",
                ComplaintStatus.RESOLVED, admin);
        complaintService.updateStatus(c2.getId(), ComplaintStatus.RESOLVED);

        // c3: single response, under investigation
        responseService.create(c3.getId(),
                "Forwarded to the finance office; scholarship payments are being processed this week.",
                ComplaintStatus.UNDER_INVESTIGATION, admin);
        complaintService.updateStatus(c3.getId(), ComplaintStatus.UNDER_INVESTIGATION);

        // c4: single response, under investigation
        responseService.create(c4.getId(),
                "Reviewing individual contribution logs submitted by group members.",
                ComplaintStatus.UNDER_INVESTIGATION, professor);
        complaintService.updateStatus(c4.getId(), ComplaintStatus.UNDER_INVESTIGATION);

        // c5: single response, under investigation
        responseService.create(c5.getId(),
                "Case forwarded to the bursar's office for refund verification.",
                ComplaintStatus.UNDER_INVESTIGATION, admin);
        complaintService.updateStatus(c5.getId(), ComplaintStatus.UNDER_INVESTIGATION);

        // c6: single response, resolved
        responseService.create(c6.getId(),
                "Exam schedule conflict confirmed and corrected. Updated schedule has been published.",
                ComplaintStatus.RESOLVED, admin);
        complaintService.updateStatus(c6.getId(), ComplaintStatus.RESOLVED);

        // c7: two responses - professor explains, then resolved
        responseService.create(c7.getId(),
                "Apologies for the delay, I was traveling for a conference.",
                ComplaintStatus.UNDER_INVESTIGATION, professor);
        responseService.create(c7.getId(),
                "Replied to all pending emails directly. Please check your inbox.",
                ComplaintStatus.RESOLVED, professor);
        complaintService.updateStatus(c7.getId(), ComplaintStatus.RESOLVED);

        // c8: two responses - investigated, then resolved
        responseService.create(c8.getId(),
                "Access issue reported to the library IT desk for investigation.",
                ComplaintStatus.UNDER_INVESTIGATION, admin);
        responseService.create(c8.getId(),
                "Card re-encoded and access restored. Please test and confirm.",
                ComplaintStatus.RESOLVED, admin);
        complaintService.updateStatus(c8.getId(), ComplaintStatus.RESOLVED);

        // c9: single response, resolved
        responseService.create(c9.getId(),
                "Matter reviewed with both parties. Warning issued and situation resolved.",
                ComplaintStatus.RESOLVED, admin);
        complaintService.updateStatus(c9.getId(), ComplaintStatus.RESOLVED);

        // c10: single response, under investigation
        responseService.create(c10.getId(),
                "Facilities has been notified about the construction noise complaint. Reviewing options to reduce disruption during exam periods.",
                ComplaintStatus.UNDER_INVESTIGATION, admin);
        complaintService.updateStatus(c10.getId(), ComplaintStatus.UNDER_INVESTIGATION);
    }
}