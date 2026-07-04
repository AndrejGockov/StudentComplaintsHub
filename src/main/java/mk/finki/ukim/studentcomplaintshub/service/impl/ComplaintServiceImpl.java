package mk.finki.ukim.studentcomplaintshub.service.impl;

import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.model.exceptions.ComplaintNotFoundByIdException;
import mk.finki.ukim.studentcomplaintshub.repository.ComplaintRepository;
import mk.finki.ukim.studentcomplaintshub.service.ComplaintService;
import mk.finki.ukim.studentcomplaintshub.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ComplaintServiceImpl implements ComplaintService {
    private final ComplaintRepository complaintRepository;
    private final UserService userService;

    @Override
    public List<Complaint> findAll() {
        return complaintRepository.findAll();
    }

    @Override
    public Complaint findById(Long id) {
        return complaintRepository
                .findById(id)
                .orElseThrow(() -> new ComplaintNotFoundByIdException(id));
    }

    @Override
    public Complaint create(String title, String description, ComplaintType complaintType, Long userId) {
        User user = userService.findById(userId);
        Complaint complaint = new Complaint(title, description, LocalDateTime.now(), complaintType, ComplaintStatus.PENDING, user);
        return complaintRepository.save(complaint);
    }

    @Override
    public Complaint deleteById(Long id) {
        Complaint complaint = findById(id);
        complaintRepository.delete(complaint);
        return complaint;
    }

    @Override
    public Page<Complaint> findPage(int pageNumber, int pageSize) {
        return null;
    }
}
