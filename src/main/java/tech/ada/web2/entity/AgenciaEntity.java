package tech.ada.web2.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "agencia")
public class AgenciaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private int numero;

    @OneToOne
    //endereco_sede_id=nome da chave estrangeira
    //idEnderecoSede=nome da coluna da tabela endereco_sede que sera referenciada
    @JoinColumn(name = "endereco_sede_id", referencedColumnName = "id")  // cria uma chave estrangeira com nome endereco_sede_id
    private EnderecoSedeEntity enderecoSede;

    @ManyToOne(fetch = FetchType.LAZY) // quando recupera uma agencia nao trazer logo o banco
    @JoinColumn(name = "banco_id", referencedColumnName = "id") // cria uma chave estrangeira com nome fk_banco
    private BancoEntity banco;

}
