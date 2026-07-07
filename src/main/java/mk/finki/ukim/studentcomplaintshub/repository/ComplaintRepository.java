package mk.finki.ukim.studentcomplaintshub.repository;

import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.repository.specifications.JpaSpecificationRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintRepository extends JpaSpecificationRepository<Complaint, Long> {
    List<Complaint> findComplaintsByUserId(Long userId);
}
