package mk.finki.ukim.studentcomplaintshub.service;

import mk.finki.ukim.studentcomplaintshub.model.domain.Response;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface ResponseService {
    List<Response> listAll();

    Response findById(Long id);

    Response create(Long complaintId, String description, ComplaintStatus updatedComplaintStatus, User user);

    Response update(Long id, String description, ComplaintStatus updatedComplaintStatus, User user);

    Response deleteById(Long id);

    Page<Response> findPage(String complaintTitle, ComplaintType complaintType, ComplaintStatus updatedComplaintStatus, int pageNum, int pageSize);
}
