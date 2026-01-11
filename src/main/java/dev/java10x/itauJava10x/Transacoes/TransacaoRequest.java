package dev.java10x.itauJava10x.Transacoes;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransacaoRequest {
 
    @NotNull (message= "O valor da transação é obrigatorio: ")
    @Positive (message= "O valor da transação deve ser igual ou maior a zero: ")
    private BigDecimal valor;
    
    private OffsetDateTime dataHora;

    public BigDecimal getValor() {
        return valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }
}