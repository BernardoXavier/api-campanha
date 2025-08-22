package br.com.exceptions.handler;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
@Provider
public class RuntimeExceptionHandler implements ExceptionMapper<RuntimeException> {
    @Override
    public Response toResponse(RuntimeException ex) {
        ex.printStackTrace();

        Map<String, String> result = new HashMap<>();
        result.put("msg", ex.getMessage());
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(result)
                .build();
    }
}
