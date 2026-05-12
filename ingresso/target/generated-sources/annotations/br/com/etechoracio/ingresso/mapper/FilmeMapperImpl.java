package br.com.etechoracio.ingresso.mapper;

import br.com.etechoracio.ingresso.DTO.FilmeResponseDTO;
import br.com.etechoracio.ingresso.entity.Filme;
import br.com.etechoracio.ingresso.enums.CategoriaFilme;
import br.com.etechoracio.ingresso.enums.ClassificacaoIndicativa;
import br.com.etechoracio.ingresso.enums.SimNao;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-12T15:10:17-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.1 (Oracle Corporation)"
)
@Component
public class FilmeMapperImpl implements FilmeMapper {

    @Override
    public List<FilmeResponseDTO> toResponseDTOList(List<Filme> entities) {
        if ( entities == null ) {
            return null;
        }

        List<FilmeResponseDTO> list = new ArrayList<FilmeResponseDTO>( entities.size() );
        for ( Filme filme : entities ) {
            list.add( filmeToFilmeResponseDTO( filme ) );
        }

        return list;
    }

    protected FilmeResponseDTO filmeToFilmeResponseDTO(Filme filme) {
        if ( filme == null ) {
            return null;
        }

        Long id = null;
        String nome = null;
        Integer duracao = null;
        Integer ano = null;
        String capa = null;
        ClassificacaoIndicativa classificacao = null;
        String diretor = null;
        String elenco = null;
        String descricao = null;
        Double avaliacao = null;

        id = filme.getId();
        nome = filme.getNome();
        duracao = filme.getDuracao();
        ano = filme.getAno();
        capa = filme.getCapa();
        classificacao = filme.getClassificacao();
        diretor = filme.getDiretor();
        elenco = filme.getElenco();
        descricao = filme.getDescricao();
        avaliacao = filme.getAvaliacao();

        CategoriaFilme categoria = null;
        SimNao emCartaz = null;

        FilmeResponseDTO filmeResponseDTO = new FilmeResponseDTO( id, nome, duracao, ano, capa, categoria, classificacao, emCartaz, diretor, elenco, descricao, avaliacao );

        return filmeResponseDTO;
    }
}
