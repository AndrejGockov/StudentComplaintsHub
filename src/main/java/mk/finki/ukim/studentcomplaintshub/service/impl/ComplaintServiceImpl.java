package mk.finki.ukim.studentcomplaintshub.service.impl;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.model.enums.Role;
import mk.finki.ukim.studentcomplaintshub.model.exceptions.ComplaintNotFoundByIdException;
import mk.finki.ukim.studentcomplaintshub.repository.ComplaintRepository;
import mk.finki.ukim.studentcomplaintshub.service.ComplaintService;
import mk.finki.ukim.studentcomplaintshub.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static mk.finki.ukim.studentcomplaintshub.service.specifications.FieldFilterSpecification.*;

@Service
@AllArgsConstructor
public class ComplaintServiceImpl implements ComplaintService {
    private final ComplaintRepository complaintRepository;
    private final UserService userService;

    @Override
    public List<Complaint> listAll() {
        return complaintRepository.findAll();
    }

    @Override
    public Complaint findById(Long id) {
        return complaintRepository
                .findById(id)
                .orElseThrow(() -> new ComplaintNotFoundByIdException(id));
    }

    @Override
    public List<Complaint> findComplaintsByUserId(Long userId) {
        return complaintRepository.findComplaintsByUserId(userId);
    }

    @Override
    public Complaint create(String title, String description, ComplaintType complaintType, Long userId) {
        User user = userService.findById(userId);
        Complaint complaint = new Complaint(title, description, LocalDateTime.now(), complaintType, ComplaintStatus.PENDING, user);
        return complaintRepository.save(complaint);
    }

    @Override
    public Complaint updateStatus(Long id, ComplaintStatus complaintStatus) {
        Complaint complaint = findById(id);
        complaint.setComplaintStatus(complaintStatus);
        return complaintRepository.save(complaint);
    }

    @Override
    public Complaint deleteById(Long id) {
        Complaint complaint = findById(id);
        complaintRepository.delete(complaint);
        return complaint;
    }

    @Override
    public Page<Complaint> findPage(String title, String description, LocalDateTime createdAt, ComplaintType complaintType, ComplaintStatus complaintStatus, User user, int pageNum, int pageSize) {
        Specification<Complaint>specification;


        if(user.getRole().equals(Role.Student)){
            specification= Specification.allOf(
                    filterContainsText(Complaint.class, "title", title),
                    filterContainsText(Complaint.class, "description", description),
                    greaterThan(Complaint.class, "createdAt", createdAt),
                    filterEqualsV(Complaint.class, "complaintType", complaintType),
                    filterEqualsV(Complaint.class, "complaintStatus", complaintStatus),
                    filterEqualsV(Complaint.class, "user", user)
            );
        }else{
            specification= Specification.allOf(
                    filterContainsText(Complaint.class, "title", title),
                    filterContainsText(Complaint.class, "description", description),
                    greaterThan(Complaint.class, "createdAt", createdAt),
                    filterEqualsV(Complaint.class, "complaintType", complaintType),
                    filterEqualsV(Complaint.class, "complaintStatus", complaintStatus)
            );
        }

        return complaintRepository.findAll(specification, PageRequest.of(pageNum, pageSize));
    }
}
