package mk.finki.ukim.studentcomplaintshub.model.enums;

import org.springframework.security.core.GrantedAuthority;

public enum Role implements GrantedAuthority {
    Student,
    Professor,
    Admin
    ;

    @Override
    public String getAuthority() {
        return "";
    }
}
