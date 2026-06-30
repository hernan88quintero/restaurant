package com.restaurant.auth.security;
import com.restaurant.auth.repository.UserRepository;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
@Component @RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwt; private final UserRepository users;
    @Override protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)
      throws ServletException,IOException {
        var header=req.getHeader("Authorization");
        if(header!=null&&header.startsWith("Bearer ")&&SecurityContextHolder.getContext().getAuthentication()==null){
            try{
                users.findByEmailIgnoreCaseAndDeletedFalse(jwt.subject(header.substring(7))).filter(u->u.isActive()).ifPresent(u->{
                    var authorities=u.getRoles().stream().flatMap(r->r.getPermissions().stream())
                        .map(p->new SimpleGrantedAuthority(p.getCode())).distinct().toList();
                    SecurityContextHolder.getContext().setAuthentication(
                        new UsernamePasswordAuthenticationToken(u.getEmail(),null,authorities));
                });
            }catch(JwtException ignored){}
        }
        chain.doFilter(req,res);
    }
}
