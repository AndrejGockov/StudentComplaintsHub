package mk.finki.ukim.studentcomplaintshub.repository;

import mk.finki.ukim.studentcomplaintshub.model.domain.Response;
import mk.finki.ukim.studentcomplaintshub.repository.specifications.JpaSpecificationRepository;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResponseRepository extends JpaSpecificationRepository<Response, Long> {
}
