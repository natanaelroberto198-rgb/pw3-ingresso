package br.com.etechoracio.ingresso.entity;

import br.com.etechoracio.ingresso.enums.CategoriaFilme;
import br.com.etechoracio.ingresso.enums.ClassificacaoIndicativa;
import br.com.etechoracio.ingresso.enums.SimNao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_FILME")
public class Filme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_FILME")
    private  long id;

    @Column(name = "TX_NOME")
    private String nome;

    @Column(name = "NR_DURACAO")
    private Integer duracao;

    @Enumerated(EnumType.STRING)
    @Column(name = "TP_Categoria")
    private CategoriaFilme genero;

    @Enumerated(EnumType.STRING)
    @Column(name = "TP_CLASSIFICACAO")
    private ClassificacaoIndicativa classificacao;

    @Enumerated(EnumType.STRING)
    @Column(name = "CHK_EM_CARTAZ")
    private SimNao emCartaz;

    @Column(name = "NR_ANO")
    private Integer ano;

    @Column(name = "TX_CAPA")
    private String capa;

    @Column(name = "TX_DIRETOR")
    private String diretor;

    @Column(name = "TX_ELENCO")
    private String elenco;

    @Column(name = "TX_DESCRICAO")
    private String descricao;

    @Column(name = "NR_AVALIACAO")
    private double avaliacao;
}
