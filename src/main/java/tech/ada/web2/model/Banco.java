package tech.ada.web2.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class Banco {
    private static Long idCounter = 1L;

    private Long id;
    private String nome;
    private String ispb;
    private String senhaUsuariGerente;

    public Banco(String nome , String ispb) {
        this.nome = nome;
        this.ispb = ispb;
        this.senhaUsuariGerente = "12345";
        this.id = idCounter++;
    }
}