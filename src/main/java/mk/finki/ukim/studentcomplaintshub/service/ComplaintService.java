package mk.finki.ukim.studentcomplaintshub.service;

import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface ComplaintService {
    List<Complaint> findAll();

    Optional<Complaint> findById(Long id);

    Complaint create(String title, String description, ComplaintType complaintType, Long userId);

    Optional<Complaint> deleteById(Long id);

    Page<Complaint> findPage(int pageNumber, int pageSize);
}
