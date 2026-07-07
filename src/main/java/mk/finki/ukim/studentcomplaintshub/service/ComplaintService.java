package mk.finki.ukim.studentcomplaintshub.service;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.model.enums.Role;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ComplaintService {
    List<Complaint> listAll();

    Complaint findById(Long id);

    List<Complaint> findComplaintsByUserId(Long userId);

    Complaint create(String title, String description, ComplaintType complaintType, Long userId);

    Complaint updateStatus(Long id, ComplaintStatus complaintStatus);

    Complaint deleteById(Long id);

    Page<Complaint> findPage(String title, String description, LocalDateTime createdAt, ComplaintType complaintType, ComplaintStatus complaintStatus, User user, int pageNum, int pageSize);
}
