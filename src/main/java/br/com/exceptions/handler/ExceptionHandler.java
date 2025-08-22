package br.com.exceptions.handler;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;


import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
@Provider
public class ExceptionHandler implements ExceptionMapper<Exception> {
    @Override
    public Response toResponse(Exception e) {
        Map<String, String> msg = new HashMap<>();
        msg.put("msg","Erro desconhecido!");

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(msg)
                .build();
    }
}
