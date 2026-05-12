package br.com.etechoracio.ingresso.DTO;

import br.com.etechoracio.ingresso.enums.CategoriaFilme;
import br.com.etechoracio.ingresso.enums.ClassificacaoIndicativa;
import br.com.etechoracio.ingresso.enums.SimNao;

public record FilmeResponseDTO(
        Long id,
        String nome,
        Integer duracao,
        Integer ano,
        String capa,
        CategoriaFilme categoria,
        ClassificacaoIndicativa classificacao,
        SimNao EmCartaz,
        String diretor,
        String elenco,
        String descricao,
        Double avaliacao
) {
}
