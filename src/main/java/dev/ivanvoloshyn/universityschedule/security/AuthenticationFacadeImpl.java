package dev.ivanvoloshyn.universityschedule.security;

import org.springframework.stereotype.Component;

@Component
public class AuthenticationFacadeImpl implements AuthenticationFacade {
    @Override
    public String getUserName() {
        return "";
    }
}
