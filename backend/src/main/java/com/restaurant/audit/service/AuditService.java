package com.restaurant.audit.service;
import com.restaurant.audit.domain.AuditLog;
import com.restaurant.audit.repository.AuditLogRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
@Service @RequiredArgsConstructor
public class AuditService {
    private final AuditLogRepository repo; private final HttpServletRequest request;
    public void record(String action,String type,Object id,String changes){
        var a=new AuditLog();var auth=SecurityContextHolder.getContext().getAuthentication();
        a.setUsername(auth==null?"system":auth.getName());a.setAction(action);a.setEntityType(type);
        a.setEntityId(id==null?null:id.toString());a.setChangesJson(changes);a.setIpAddress(request.getRemoteAddr());repo.save(a);
    }
}
