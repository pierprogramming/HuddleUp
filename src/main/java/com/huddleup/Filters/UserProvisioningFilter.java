package com.huddleup.Filters;

import com.huddleup.Model.entities.User;
import com.huddleup.Repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class UserProvisioningFilter extends OncePerRequestFilter  {

    private final UserRepository userRepository;

    public UserProvisioningFilter(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        /*
            filter after Spring Security Authentication
         */

        // Getting authentication from Spring Security
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if(authentication != null && authentication.isAuthenticated() && authentication.getPrincipal() instanceof Jwt jwt) {
            // Get key Cloak Id
            UUID kcId = UUID.fromString(jwt.getSubject());

            if(!userRepository.existsById(kcId)) {
                User newUser = new User();
                newUser.setId(kcId);
                newUser.setFirstName(jwt.getClaimAsString("given_name"));
                newUser.setLastName(jwt.getClaimAsString("family_name"));
                newUser.setEmail(jwt.getClaimAsString("email"));

                userRepository.save(newUser);
            }
        }
        // Continue the chain
        filterChain.doFilter(request, response);
    }
}
