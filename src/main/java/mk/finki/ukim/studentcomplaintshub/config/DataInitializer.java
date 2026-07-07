package mk.finki.ukim.studentcomplaintshub.config;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.Response;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.model.enums.Role;
import mk.finki.ukim.studentcomplaintshub.repository.ComplaintRepository;
import mk.finki.ukim.studentcomplaintshub.repository.ResponseRepository;
import mk.finki.ukim.studentcomplaintshub.service.ComplaintService;
import mk.finki.ukim.studentcomplaintshub.service.UserService;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@AllArgsConstructor
public class DataInitializer{
    private final UserService userService;
    private final ComplaintRepository complaintRepository;
    private final ComplaintService complaintService;
    private final ResponseRepository responseRepository;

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
        responseRepository.save(new Response(
                "Reviewed the exam. The grading was correct; points were miscounted on my end initially, but confirmed accurate on re-check.",
                LocalDateTime.now().minusDays(18), ComplaintStatus.RESOLVED, c1, professor));
        c1.setComplaintStatus(ComplaintStatus.RESOLVED);
        complaintRepository.save(c1);

        // c2: two responses - first moves to under investigation, second resolves it
        responseRepository.save(new Response(
                "Maintenance has been notified and a replacement projector is being sourced.",
                LocalDateTime.now().minusDays(15), ComplaintStatus.UNDER_INVESTIGATION, c2, admin));
        responseRepository.save(new Response(
                "New projector installed and tested. Issue resolved.",
                LocalDateTime.now().minusDays(10), ComplaintStatus.RESOLVED, c2, admin));
        c2.setComplaintStatus(ComplaintStatus.RESOLVED);
        complaintRepository.save(c2);

        // c3: single response, under investigation
        responseRepository.save(new Response(
                "Forwarded to the finance office; scholarship payments are being processed this week.",
                LocalDateTime.now().minusDays(14), ComplaintStatus.UNDER_INVESTIGATION, c3, admin));
        c3.setComplaintStatus(ComplaintStatus.UNDER_INVESTIGATION);
        complaintRepository.save(c3);

        // c4: single response, under investigation
        responseRepository.save(new Response(
                "Reviewing individual contribution logs submitted by group members.",
                LocalDateTime.now().minusDays(13), ComplaintStatus.UNDER_INVESTIGATION, c4, professor));
        c4.setComplaintStatus(ComplaintStatus.UNDER_INVESTIGATION);
        complaintRepository.save(c4);

        // c5: single response, under investigation
        responseRepository.save(new Response(
                "Case forwarded to the bursar's office for refund verification.",
                LocalDateTime.now().minusDays(12), ComplaintStatus.UNDER_INVESTIGATION, c5, admin));
        c5.setComplaintStatus(ComplaintStatus.UNDER_INVESTIGATION);
        complaintRepository.save(c5);

        // c6: single response, resolved
        responseRepository.save(new Response(
                "Exam schedule conflict confirmed and corrected. Updated schedule has been published.",
                LocalDateTime.now().minusDays(9), ComplaintStatus.RESOLVED, c6, admin));
        c6.setComplaintStatus(ComplaintStatus.RESOLVED);
        complaintRepository.save(c6);

        // c7: two responses - professor explains, then resolved
        responseRepository.save(new Response(
                "Apologies for the delay, I was traveling for a conference.",
                LocalDateTime.now().minusDays(6), ComplaintStatus.UNDER_INVESTIGATION, c7, professor));
        responseRepository.save(new Response(
                "Replied to all pending emails directly. Please check your inbox.",
                LocalDateTime.now().minusDays(4), ComplaintStatus.RESOLVED, c7, professor));
        c7.setComplaintStatus(ComplaintStatus.RESOLVED);
        complaintRepository.save(c7);

        // c8: two responses - investigated, then resolved
        responseRepository.save(new Response(
                "Access issue reported to the library IT desk for investigation.",
                LocalDateTime.now().minusDays(7), ComplaintStatus.UNDER_INVESTIGATION, c8, admin));
        responseRepository.save(new Response(
                "Card re-encoded and access restored. Please test and confirm.",
                LocalDateTime.now().minusDays(6), ComplaintStatus.RESOLVED, c8, admin));
        c8.setComplaintStatus(ComplaintStatus.RESOLVED);
        complaintRepository.save(c8);

        // c9: single response, resolved
        responseRepository.save(new Response(
                "Matter reviewed with both parties. Warning issued and situation resolved.",
                LocalDateTime.now().minusDays(3), ComplaintStatus.RESOLVED, c9, admin));
        c9.setComplaintStatus(ComplaintStatus.RESOLVED);
        complaintRepository.save(c9);

        // c10: single response, under investigation
        responseRepository.save(new Response(
                "Facilities has been notified about the construction noise complaint. Reviewing options to reduce disruption during exam periods.",
                LocalDateTime.now().minusDays(1), ComplaintStatus.UNDER_INVESTIGATION, c10, admin));
        c10.setComplaintStatus(ComplaintStatus.UNDER_INVESTIGATION);
        complaintRepository.save(c10);
    }
}