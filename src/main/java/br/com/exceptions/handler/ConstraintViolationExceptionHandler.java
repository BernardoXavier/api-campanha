package br.com.exceptions.handler;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;


import java.util.*;

@ApplicationScoped
@Provider
public class ConstraintViolationExceptionHandler implements ExceptionMapper<ConstraintViolationException> {
    @Override
    public Response toResponse(ConstraintViolationException e) {
        Set<ConstraintViolation<?>> constraintViolations = e.getConstraintViolations();

        List<String> mensagem = new ArrayList<>();
        for (ConstraintViolation<?> violation : constraintViolations) {
            mensagem.add(violation.getMessage());
        }

        Map<String, String> msg = new HashMap<>();
        msg.put("msg", String.join(" \n ", mensagem));
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(msg)
                .build();
    }
}
