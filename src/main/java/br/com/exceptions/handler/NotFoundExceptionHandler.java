package br.com.exceptions.handler;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.*;

@ApplicationScoped
@Provider
public class NotFoundExceptionHandler implements ExceptionMapper<NotFoundException> {
    @Override
    public Response toResponse(NotFoundException e) {
        Map<String, String> msg = new HashMap<>();
        msg.put("msg",e.getMessage());

        return Response.status(Response.Status.NOT_FOUND)
                .entity(msg)
                .build();
    }
}
