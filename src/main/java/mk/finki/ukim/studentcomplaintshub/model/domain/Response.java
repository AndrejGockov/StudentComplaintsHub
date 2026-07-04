package mk.finki.ukim.studentcomplaintshub.model.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Response extends BaseEntity {
    private String description;

    @OneToOne
//    @JoinColumn(name = "complaint_id", nullable = false, unique = true)
    private Complaint complaint;

    @ManyToOne
//    @JoinColumn(name = "responded_by_id", nullable = false)
    private User respondedBy;
}
