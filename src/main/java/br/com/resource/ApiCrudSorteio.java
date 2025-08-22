package br.com.resource;

import br.com.dto.SituacaoSorteioDTO;
import br.com.dto.SorteioDTO;
import br.com.dto.TipoSorteioDTO;
import br.com.entity.oracle.DomDocumentoFiscalEntity;
import br.com.entity.postgresql.FundamentacaoLegalEntity;
import br.com.entity.postgresql.NaturezaJuridicaEntity;
import br.com.entity.postgresql.TipoPorteEmpresaEntity;
import br.com.service.SorteioService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;


import java.util.List;
import java.util.Map;

@Path("/sorteio")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ApiCrudSorteio {

    @Inject
    SorteioService service;


    @POST
    public Response criarSorteio(@RequestBody SorteioDTO dto) {
        SorteioDTO resultado = service.createSorteio(dto, 1L);
        return Response.status(Response.Status.CREATED)
                .entity(resultado).build();
    }

    @PUT
    public Response update(@RequestBody SorteioDTO dto) {
        SorteioDTO resultado = service.updateSorteio(dto, 1L);
        return Response.status(Response.Status.OK)
                .entity(resultado).build();
    }

    @PUT
    @Path("/salvarEditar")
    public SorteioDTO salvarEditarSorteio(@RequestBody SorteioDTO dto){
        return service.salvarEditarSorteio(dto);
    }

    @POST
    @Path("/criarEnviarAprovacao")
    public SorteioDTO criarEnviarAprovacao(@RequestBody SorteioDTO dto){
        return service.enviarAprovacao(dto, 1L);
    }

    @PUT
    @Path("/editarEnviarAprovacao")
    public SorteioDTO editarEnviarAprovacao(@RequestBody SorteioDTO dto){
        return service.enviarAprovacao(dto, 2L);
    }

    @POST
    @Path("/criarEnviarAnaliseImpacto")
    public SorteioDTO criarEnviarAnaliseImpacto(@RequestBody SorteioDTO dto){
        return service.enviarAnaliseImpacto(dto, 1L);
    }

    @PUT
    @Path("/editarEnviarAnaliseImpacto")
    public SorteioDTO editarEnviarAnaliseImpacto(@RequestBody SorteioDTO dto){
        return service.enviarAnaliseImpacto(dto, 2L);
    }

    @PUT
    @Path("/ativarCampanha/{seqCadastro}/{seqSorteio}")
    public SorteioDTO listarSorteiosPaginado(@PathParam("seqCadastro") Long seqCadastro, @PathParam("seqSorteio") Long seqSorteio){
        return service.ativarSorteio(seqCadastro, seqSorteio);
    }

    @GET
    @Path("/{seqSorteio}")
    public SorteioDTO buscaSorteioPorId(@PathParam("seqSorteio") Long id){
        return service.buscaSorteioPorId(id);
    }

    @GET
    @Path("/listarSorteios")
    public Map<String, Object> listarSorteiosPaginado(@QueryParam("pagina") int pagina,
                                                         @QueryParam("tamanhoPagina") int tamanhoPagina){
        return service.listarSorteiosPaginado(pagina, tamanhoPagina);
    }

    @GET
    @Path("/listaTipoSorteio")
    public List<TipoSorteioDTO> listarTipoSorteio(){
        return service.listarTipoSorteio();
    }

    @GET
    @Path("/listaSituacaoSorteio")
    public List<SituacaoSorteioDTO> listarSituacaoSorteio(){
        return service.listarSituacaoSorteio();
    }

    @GET
    @Path("/listaFundamentacoesLegais")
    public List<FundamentacaoLegalEntity> listarFundamentacoesLegais(){
        return service.listarFundamentacoesLegais();
    }

    @GET
    @Path("/listaPorteEmpresa")
    public List<TipoPorteEmpresaEntity> listarPorteEmpresa(){
        return service.listarPorteEmpresa();
    }

    @GET
    @Path("/listaNaturezaJuridica")
    public List<NaturezaJuridicaEntity> listarNaturezaJuridica(){
        return service.listarNaturezaJuridica();
    }

    @GET
    @Path("/listaNotaFiscal")
    public List<DomDocumentoFiscalEntity> listarNotaFiscal(){
        return service.listarNotaFiscal();
    }

    @GET
    @Path("/checkCodTipoSorteioEmUso/{codTipoSorteio}")
    public Response isCodigoTipoSorteioEmUso(@PathParam("codTipoSorteio") int codTipoSorteio) {
        // utilizado externamente na api-crud-dominios
        boolean emUso = service.isCodigoTipoSorteioEmUso(codTipoSorteio);
        return Response.ok(emUso).build();
    }

    @GET
    @Path("/checkCodSituacaoSorteioEmUso/{codSituacaoSorteio}")
    public Response isCodigoSituacaoSorteioEmUso(@PathParam("codSituacaoSorteio") int codSituacaoSorteio) {
        // utilizado externamente na api-crud-dominios
        boolean emUso = service.isCodigoSituacaoSorteioEmUso(codSituacaoSorteio);
        return Response.ok(emUso).build();
    }
}
