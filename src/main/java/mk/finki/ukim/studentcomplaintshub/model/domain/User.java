package mk.finki.ukim.studentcomplaintshub.model.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.enums.Role;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
public class User extends BaseEntity {
    private String firstName;

    private String lastName;

    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToMany(mappedBy = "user")
    private List<Complaint> complaints;
}
