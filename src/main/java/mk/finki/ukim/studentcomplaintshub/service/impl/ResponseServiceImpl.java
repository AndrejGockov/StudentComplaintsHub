package mk.finki.ukim.studentcomplaintshub.service.impl;

import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.Complaint;
import mk.finki.ukim.studentcomplaintshub.model.domain.Response;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;
import mk.finki.ukim.studentcomplaintshub.model.exceptions.InvalidArgumentsException;
import mk.finki.ukim.studentcomplaintshub.model.exceptions.ResponseNotByIdException;
import mk.finki.ukim.studentcomplaintshub.repository.ResponseRepository;
import mk.finki.ukim.studentcomplaintshub.service.ComplaintService;
import mk.finki.ukim.studentcomplaintshub.service.ResponseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static mk.finki.ukim.studentcomplaintshub.service.specifications.FieldFilterSpecification.filterContainsText;
import static mk.finki.ukim.studentcomplaintshub.service.specifications.FieldFilterSpecification.filterEqualsV;

@Service
@AllArgsConstructor
public class ResponseServiceImpl implements ResponseService {
    private final ResponseRepository responseRepository;
    private final ComplaintService complaintService;

    @Override
    public List<Response> listAll() {
        return responseRepository.findAll();
    }

    @Override
    public Response findById(Long id) {
        return responseRepository
                .findById(id)
                .orElseThrow(() -> new ResponseNotByIdException(id));
    }

    @Override
    public Response create(Long complaintId, String description, ComplaintStatus updatedComplaintStatus, User user) {
        if(description == null || description.isEmpty()) {
            throw new InvalidArgumentsException();
        }

        Complaint complaint = complaintService.findById(complaintId);
        Response response = new Response(description, LocalDateTime.now(), updatedComplaintStatus, complaint, user);
        return responseRepository.save(response);
    }

    @Override
    public Response update(Long id, String description, ComplaintStatus updatedComplaintStatus, User user) {
        Response response = findById(id);

        if (user.getId() != response.getUser().getId()) {
            throw new InvalidArgumentsException();
        }

        if(description == null || description.isEmpty()) {
            throw new InvalidArgumentsException();
        }

        response.setDescription(description);
        response.setUpdatedComplaintStatus(updatedComplaintStatus);
        complaintService.updateStatus(response.getComplaint().getId(), updatedComplaintStatus);

        return responseRepository.save(response);
    }

    @Override
    public Response deleteById(Long id) {
        Response response = findById(id);
        responseRepository.delete(response);
        return response;
    }

    @Override
    public Page<Response> findPage(String complaintTitle, ComplaintType complaintType, ComplaintStatus updatedComplaintStatus, int pageNum, int pageSize) {
        Specification<Response>specification = Specification.allOf(
                filterContainsText(Response.class, "complaint.title", complaintTitle),
                filterEqualsV(Response.class, "complaint.complaintType", complaintType),
                filterEqualsV(Response.class, "updatedComplaintStatus", updatedComplaintStatus)
        );

        return responseRepository.findAll(specification, PageRequest.of(pageNum, pageSize));
    }
}
