package mk.finki.ukim.studentcomplaintshub.repository;

import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
}
