package br.dev.borges.OSApi.domain.dto;

import br.dev.borges.OSApiApplication.StatusOrdemServico;
import jakarta.validation.constraints.NotNull;

public record AtualizaStatusDTO(
    @NotNull(message = "Status é obrigatório")
        StatusOrdemServico status
){}
