package tech.ada.web2.controller;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import tech.ada.web2.dto.BancoResponseDto;

import java.util.List;

@Data
@AllArgsConstructor
@Builder
public class BancoResponseDtoPaginado {
    //paginacao info
    private Integer totalPaginas;
    private Long totalElementos;
    private Integer quantidadeItensPorPagina;
    private Integer pagina;
    //conteudo da consulta
    private List<BancoResponseDto> resultados;
}
