package desafio.itau.springboot.dto;

import jakarta.validation.constraints.NotNull;

public class TransactionRequest {
    
    @NotNull
    private Double valor;

    public Double getValor() {
        return valor;
    }

}
