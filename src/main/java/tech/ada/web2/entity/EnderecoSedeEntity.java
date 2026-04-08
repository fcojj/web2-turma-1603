package tech.ada.web2.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "endereco_sede")
public class EnderecoSedeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String logradouro;

    @OneToOne(mappedBy = "enderecoSede") //campo da outra tabela que mapeia o relacionamento, nao cria coluna na tabela
    private BancoEntity banco;

}
