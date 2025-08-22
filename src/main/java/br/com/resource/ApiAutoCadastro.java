package br.com.resource;

import br.com.dto.CadastroDTO;
import br.com.service.RabbitService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


@Path("/sorteio")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ApiAutoCadastro {

    @Inject
    RabbitService service;


    @POST
    @Path("/cadastro")
    public Response criarCadastro(){
        CadastroDTO dto = new CadastroDTO();
        service.enviar(dto);
        return Response.ok().build();
    }


}
