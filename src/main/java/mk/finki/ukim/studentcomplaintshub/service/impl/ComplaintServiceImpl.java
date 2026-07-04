package mk.finki.ukim.studentcomplaintshub.service.impl;

import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.repository.ComplaintRepository;
import mk.finki.ukim.studentcomplaintshub.service.ComplaintService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ComplaintServiceImpl implements ComplaintService {
    private final ComplaintRepository complaintRepository;

    @Override
    public List<Complaint> findAll() {
        return List.of();
    }

    @Override
    public Optional<Complaint> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public Complaint create(String title, String description, ComplaintType complaintType, Long userId) {
        return null;
    }

    @Override
    public Optional<Complaint> deleteById(Long id) {
        return Optional.empty();
    }

    @Override
    public Page<Complaint> findPage(int pageNumber, int pageSize) {
        return null;
    }
}
