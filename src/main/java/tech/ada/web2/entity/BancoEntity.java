package tech.ada.web2.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "banco")
@Builder
public class BancoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;
    @Column(nullable = false, unique = true, length = 8)
    private String ispb;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn // cria uma coluna endereco_sede_id na tabela banco que referencia a tabela endereco_sede
    private EnderecoSedeEntity enderecoSede;

    @OneToMany(mappedBy = "banco") // campo da outra tabela que mapeia o relacionamento, nao cria coluna na tabela
    private List<AgenciaEntity> agencias;
}
