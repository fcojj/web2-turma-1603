package tech.ada.web2.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class BancoRequestDto {
    @NotNull(message = "O nome do banco é obrigatório")
    private String nome;

    //@NotBlank(message = "O ISPB do banco é obrigatório")
    //@Size(min = 8, max = 8, message = "O ISPB do banco deve conter exatamente 8 caracteres")
    @Pattern(regexp = "\\d{8}", message = "O ISPB do banco deve conter exatamente 8 dígitos numéricos")
    private String ispb;
}