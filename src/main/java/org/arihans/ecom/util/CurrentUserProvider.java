package org.arihans.ecom.util;

import org.arihans.ecom.model.AuthenticatedUser;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class CurrentUserProvider {

    public AuthenticatedUser getCurrentUser(){
      return (AuthenticatedUser) Objects.requireNonNull( SecurityContextHolder.getContext().getAuthentication().getPrincipal());
    }

}
