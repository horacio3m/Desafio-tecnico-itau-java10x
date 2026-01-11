package dev.java10x.itauJava10x.Docs;
import org.springframework.http.ResponseEntity;
import dev.java10x.itauJava10x.Transacoes.TransacaoRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
name="Transaçoes",
description="Endpoints de criacação e deleção de transaçoes"
)
public interface TransacaoControllerDoc {

    @Operation (summary="Cria Transacao",
    description="Recebe uma transacao valida e adiciona em uma lista"
)
    @ApiResponse(
    responseCode="201",
    description="Transaçao criada com sucesso"
)

    @ApiResponse(
    responseCode="422",
    description="Erro de validaçao capturado"
)
    @ApiResponse(
    responseCode="400",
    description="Erro inesperado no servidor"
)
    ResponseEntity<Void> adcionar(@RequestBody TransacaoRequest transacaoRequest);



    @Operation (summary="Deleta a Transacao",
    description="Remove todas as transaçoes adicionadas a lista"
)
    @ApiResponse(
    responseCode="200",
    description="Todas as transaçoes foram deletadas"
)
    ResponseEntity<Void> deletar();


}
