package mk.finki.ukim.studentcomplaintshub.config;

import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.Response;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.model.enums.Role;
import mk.finki.ukim.studentcomplaintshub.repository.ComplaintRepository;
import mk.finki.ukim.studentcomplaintshub.repository.ResponseRepository;
import mk.finki.ukim.studentcomplaintshub.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@AllArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ComplaintRepository complaintRepository;
    private final ResponseRepository responseRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return; // already seeded, don't duplicate on restart
        }

        // --- Users: 3 students, 1 professor, 1 admin ---
        User student1 = userRepository.save(new User("Ana", "Petrova", "ana.petrova@student.mk", passwordEncoder.encode("password"), Role.Student));
        User student2 = userRepository.save(new User("Marko", "Ilievski", "marko.ilievski@student.mk", passwordEncoder.encode("password"), Role.Student));
        User student3 = userRepository.save(new User("Elena", "Trajkovska", "elena.trajkovska@student.mk", passwordEncoder.encode("password"), Role.Student));

        User professor = userRepository.save(new User("Goran", "Stojanov", "goran.stojanov@finki.ukim.mk", passwordEncoder.encode("password"), Role.Professor));
        User admin = userRepository.save(new User("Bojana", "Kostova", "bojana.kostova@finki.ukim.mk", passwordEncoder.encode("password"), Role.Admin));

        // --- Complaints: 10 total, spread across the 3 students ---
        Complaint c1 = complaintRepository.save(new Complaint("Grade dispute in Databases", "I believe my exam was graded incorrectly, missing 5 points.", LocalDateTime.now().minusDays(20), ComplaintType.ACADEMIC, ComplaintStatus.PENDING, student1));
        Complaint c2 = complaintRepository.save(new Complaint("Broken projector in room 219", "The projector has not worked for two weeks.", LocalDateTime.now().minusDays(18), ComplaintType.ADMINISTRATIVE, ComplaintStatus.PENDING, student2));
        Complaint c3 = complaintRepository.save(new Complaint("Missing scholarship payment", "My scholarship for this month has not been transferred.", LocalDateTime.now().minusDays(17), ComplaintType.FINANCIAL, ComplaintStatus.PENDING, student3));
        Complaint c4 = complaintRepository.save(new Complaint("Unfair group project grading", "Our whole team got the same grade despite unequal contribution.", LocalDateTime.now().minusDays(15), ComplaintType.ACADEMIC, ComplaintStatus.PENDING, student1));
        Complaint c5 = complaintRepository.save(new Complaint("Tuition refund not processed", "I withdrew from a course but was not refunded the tuition difference.", LocalDateTime.now().minusDays(14), ComplaintType.FINANCIAL, ComplaintStatus.PENDING, student2));
        Complaint c6 = complaintRepository.save(new Complaint("Incorrect exam schedule", "Two of my exams were scheduled for the same time slot.", LocalDateTime.now().minusDays(12), ComplaintType.ADMINISTRATIVE, ComplaintStatus.PENDING, student3));
        Complaint c7 = complaintRepository.save(new Complaint("Professor unresponsive to emails", "I've sent 3 emails over 2 weeks without any reply.", LocalDateTime.now().minusDays(10), ComplaintType.CODE_OF_CONDUCT, ComplaintStatus.PENDING, student1));
        Complaint c8 = complaintRepository.save(new Complaint("Library access card not working", "My student card stopped granting library access.", LocalDateTime.now().minusDays(8), ComplaintType.ADMINISTRATIVE, ComplaintStatus.PENDING, student2));
        Complaint c9 = complaintRepository.save(new Complaint("Inappropriate remarks during lecture", "A classmate made offensive comments during a group session.", LocalDateTime.now().minusDays(5), ComplaintType.CODE_OF_CONDUCT, ComplaintStatus.PENDING, student3));
        Complaint c10 = complaintRepository.save(new Complaint("Noisy construction during exams", "Construction noise outside made it hard to concentrate during the exam.", LocalDateTime.now().minusDays(2), ComplaintType.ADMINISTRATIVE, ComplaintStatus.PENDING, student1));

        // --- Responses: some complaints get 1-2 responses that change status ---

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

        // c5: single response, under investigation
        responseRepository.save(new Response(
                "Case forwarded to the bursar's office for refund verification.",
                LocalDateTime.now().minusDays(12), ComplaintStatus.UNDER_INVESTIGATION, c5, admin));
        c5.setComplaintStatus(ComplaintStatus.UNDER_INVESTIGATION);
        complaintRepository.save(c5);

        // c7: two responses - professor explains, then resolved
        responseRepository.save(new Response(
                "Apologies for the delay, I was traveling for a conference.",
                LocalDateTime.now().minusDays(6), ComplaintStatus.UNDER_INVESTIGATION, c7, professor));
        responseRepository.save(new Response(
                "Replied to all pending emails directly. Please check your inbox.",
                LocalDateTime.now().minusDays(4), ComplaintStatus.RESOLVED, c7, professor));
        c7.setComplaintStatus(ComplaintStatus.RESOLVED);
        complaintRepository.save(c7);

        // c9: single response, resolved
        responseRepository.save(new Response(
                "Matter reviewed with both parties. Warning issued and situation resolved.",
                LocalDateTime.now().minusDays(3), ComplaintStatus.RESOLVED, c9, admin));
        c9.setComplaintStatus(ComplaintStatus.RESOLVED);
        complaintRepository.save(c9);
    }
}