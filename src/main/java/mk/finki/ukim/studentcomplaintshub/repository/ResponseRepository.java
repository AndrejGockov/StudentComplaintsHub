package mk.finki.ukim.studentcomplaintshub.repository;

import mk.finki.ukim.studentcomplaintshub.model.domain.Response;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResponseRepository extends JpaRepository<Response, Long> {
}
