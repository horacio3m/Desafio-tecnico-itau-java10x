package dev.java10x.itauJava10x.Transacoes;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

import org.springframework.stereotype.Service;

@Service
public class TransacaoService {


    public void validarTransacao(TransacaoRequest transacaoRequest) {

        // VALOR MAIOR OU IGUAL 0
        if (transacaoRequest.getValor().compareTo(BigDecimal.ZERO) < 0 ) {
            //transacao nao é valida valor menor ou igual a zero
            throw new IllegalArgumentException ("Erro: Isso nao é uma transacao valida, transacoes devem ter valor maior ou igual a zero");
        }
        // DATA MENOR OU IGULA A DATA DE HOJE
        if (transacaoRequest.getDataHora().isAfter(OffsetDateTime.now())) {
            throw new IllegalArgumentException ("Erro: Na data da transacao");
        }
        //  DATA PRESENTE(BODY NAO PODE SER VAZIO)
        // HORA PRESENTE

    }

}
