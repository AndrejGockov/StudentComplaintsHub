package mk.finki.ukim.studentcomplaintshub.model.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Complaint extends BaseEntity{
    private String title;

    private String description;

    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private ComplaintType complaintType;

    @Enumerated(EnumType.STRING)
    private ComplaintStatus complaintStatus;

    @ManyToOne
//    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "complaint")
    List<Response> responses;

    public Complaint(String title, String description, LocalDateTime createdAt, ComplaintType complaintType, ComplaintStatus complaintStatus, User user) {
        this.title = title;
        this.description = description;
        this.createdAt = createdAt;
        this.complaintType = complaintType;
        this.complaintStatus = complaintStatus;
        this.user = user;
        responses = new ArrayList<>();
    }
}
