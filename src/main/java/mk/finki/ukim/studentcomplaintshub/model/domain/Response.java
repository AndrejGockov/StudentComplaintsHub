package mk.finki.ukim.studentcomplaintshub.model.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import mk.finki.ukim.studentcomplaintshub.model.enums.ComplaintStatus;

import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Response extends BaseEntity {
    private String description;

    private LocalDateTime respondedOn;

    private ComplaintStatus updatedComplaintStatus;

    @ManyToOne
    @ToString.Exclude
//    @JoinColumn(name = "complaint_id", nullable = false, unique = true)
    private Complaint complaint;

    @ManyToOne
//    @JoinColumn(name = "responded_by_id", nullable = false)
    private User user;
}
