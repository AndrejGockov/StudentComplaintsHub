package mk.finki.ukim.studentcomplaintshub.service;

import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ComplaintService {
    List<Complaint> listAll();

    Complaint findById(Long id);

    Complaint create(String title, String description, ComplaintType complaintType, Long userId);

    Complaint updateStatus(Long id, ComplaintStatus complaintStatus);

    Page<Complaint> findPage(String title, String description, ComplaintType complaintType, ComplaintStatus complaintStatus, User user, int pageNum, int pageSize);
}
