package tech.ada.web2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import tech.ada.web2.controller.BancoRequestDto;
import tech.ada.web2.controller.BancoResponseDtoPaginado;
import tech.ada.web2.dto.BancoResponseDto;
import tech.ada.web2.entity.BancoEntity;
import tech.ada.web2.repository.BancoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BancoService {

    private final BancoRepository repository;

    public List<BancoResponseDto> getBancos(String nome) {
        List<BancoEntity> listaDeBancosDb;
        if(nome == null || nome.isEmpty()) {
            listaDeBancosDb = repository.findAll();
        } else{
            listaDeBancosDb = repository.findByNome(nome);
        }

        //converte a lista de bancos para uma lista de BancoDto, que é a classe que será retornada para o cliente
        return listaDeBancosDb.stream()
                              .map(banco -> new BancoResponseDto(banco.getId(), banco.getNome(), banco.getIspb()))
                              .toList();

    }

    public BancoResponseDtoPaginado getBancosPaginado(String nome, Integer pagina, Integer quantidadeItensPorPagina) {
        //cria um objeto pageable para fazer a paginação
        Pageable pageable = PageRequest.of(pagina, quantidadeItensPorPagina, Sort.by("id").ascending().and(Sort.by("nome")));

        //busca a pagina no banco de dados
        var bancoEntityPage = repository.searchPorNomePaginado(nome, pageable);

        //pega o conteudo da pagina e transforma em uma lista de banco dto
        var resultado = bancoEntityPage.getContent().stream()
                                        .map(banco -> new BancoResponseDto(banco.getId(), banco.getNome(), banco.getIspb()))
                                        .toList();

        //constroi o objeto de resposta com as informações de paginação e o conteudo da pagina
        return BancoResponseDtoPaginado.builder()
                .totalPaginas(bancoEntityPage.getTotalPages())
                .totalElementos(bancoEntityPage.getTotalElements())
                .quantidadeItensPorPagina(bancoEntityPage.getSize())
                .pagina(bancoEntityPage.getNumber())
                .resultados(resultado)
                .build();

    }

    public BancoResponseDto save(BancoRequestDto bancoRequestDto) {
        BancoEntity bancoEntity = new BancoEntity();
        bancoEntity.setNome(bancoRequestDto.getNome());
        bancoEntity.setIspb(bancoRequestDto.getIspb());

        BancoEntity bancoSaved = repository.save(bancoEntity);

        return new BancoResponseDto(bancoSaved.getId(), bancoSaved.getNome(), bancoSaved.getIspb());
    }

}