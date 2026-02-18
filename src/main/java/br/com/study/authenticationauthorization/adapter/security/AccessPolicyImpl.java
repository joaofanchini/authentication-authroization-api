package br.com.study.authenticationauthorization.adapter.security;

import br.com.study.authenticationauthorization.app.port.out.AccessPolicy;
import br.com.study.authenticationauthorization.app.security.Role;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Objects;

public class AccessPolicyImpl implements AccessPolicy {

    @Override
    public boolean canSeeCoursesValue() {
        return hasRole(Role.ADMIN);
    }

    private boolean hasRole(Role role) {
        Authentication authentication = SecurityContextHolder.getContext()
                .getAuthentication();

        if (Objects.isNull(authentication) || !authentication.isAuthenticated()) {
            return false;
        }

        return authentication.getAuthorities().stream()
                .anyMatch(grantedAuthority -> role.name().equals(grantedAuthority.getAuthority()));
    }

}
