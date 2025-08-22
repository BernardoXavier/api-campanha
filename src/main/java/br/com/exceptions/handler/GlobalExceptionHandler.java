package br.com.exceptions.handler;

import br.com.domain.Problema;
import br.com.exceptions.GlobalException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.LocalDateTime;

@Provider
@ApplicationScoped
public class GlobalExceptionHandler implements ExceptionMapper<GlobalException> {

    @Override
    public Response toResponse(GlobalException e) {
        e.printStackTrace();
        Problema problema = new Problema(Response.Status.BAD_REQUEST.getStatusCode(), LocalDateTime.now(), e.getMessage());
        return Response.status(Response.Status.BAD_REQUEST).entity(problema).type(MediaType.APPLICATION_JSON).build();
    }
}