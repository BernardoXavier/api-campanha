package br.com.exceptions.handler;

import br.com.exceptions.ApiNotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;


@Provider
public class ApiNotFoundExceptionHandler implements ExceptionMapper<ApiNotFoundException> {
    @Override
    public Response toResponse(ApiNotFoundException e) {
        String mensagem = e.getMessage();

        return Response.status(Response.Status.NOT_FOUND).entity(mensagem).build();
    }
}
