package tech.ada.web2.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class BancoRequestDto {
    private String nome;
    private String ispb;
}