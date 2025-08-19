package com.foro.hub.api.rest.infra.security;

import com.foro.hub.api.rest.user.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TokenService tokenService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String path = request.getServletPath();
        if (path.startsWith("/topics")){
            System.out.println("Filtro llamado");
            var tokenJWT = recoveringToken(request);
            System.out.println("Token JWT: "+tokenJWT);
            if (tokenJWT != null) {
                var subject = tokenService.getSubject(tokenJWT);
                var user = userRepository.findByEmail(subject);

                var authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());

                SecurityContextHolder.getContext().setAuthentication(authentication);
                System.out.println("Usuario Logueado");
            }
        }

        filterChain.doFilter(request, response);
    }

    private String recoveringToken(HttpServletRequest request) {
        var authorizationHeader = request.getHeader("Authorization");
        System.out.println("Authorization header: "+authorizationHeader);
        if (authorizationHeader != null) {
            var token =authorizationHeader.replace("bearer ", "");
            System.out.println("Token found: "+token);
            return token;
        }
        return null;
    }
}

//        System.out.println("Filtro llamado");
//        var authorizationHeader = request.getHeader("Authorization");
//
//        if (authorizationHeader != null) {
//            var tokenJWT = authorizationHeader.replace("bearer ", "");
//
//            try {
//                var subject = tokenService.getSubject(tokenJWT);
//                if (subject != null) {
//                    var user = userRepository.findByEmail(subject);
//                    System.out.println(user);
//                    var authentication = new UsernamePasswordAuthenticationToken(
//                            user,
//                            null,
//                            user.getAuthorities()
//                    );
//                    SecurityContextHolder.getContext().setAuthentication(authentication);
//                }
//            } catch (Exception e) {
//                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//                response.getWriter().write("Invalid or expired token");
//            }
//
//        }
//
//    }
//}




//        var tokenJWT = recoveringToken(request);
//        if (tokenJWT != null){
//            var subject = tokenService.getSubject(tokenJWT);
//            var user = userRepository.findByEmail(subject);
//
//            var authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
//
//            SecurityContextHolder.getContext().setAuthentication(authentication);
//            System.out.println("Usuario Logueado");
//        }
//
//        filterChain.doFilter(request, response);
//    }
//
//    private String recoveringToken(HttpServletRequest request) {
//        var authorizationHeader = request.getHeader("Authorization");
//        if (authorizationHeader != null){
//            return authorizationHeader.replace("bearer ", "");
//        }
//        return null;
//    }
