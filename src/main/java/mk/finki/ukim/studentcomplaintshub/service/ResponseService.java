package mk.finki.ukim.studentcomplaintshub.service;

import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.Response;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface ResponseService {
    List<Response> listAll();

    Response findById(Long id);

    Response create(String description, LocalDateTime respondedOn, ComplaintStatus updatedComplaintStatus, Long complaintId, User user);

    Response update(Response response);

    Response deleteById(Long id);

    Page<Response> findPage(String complaintTitle, ComplaintType complaintType, ComplaintStatus updatedComplaintStatus, int pageNum, int pageSize);
}
