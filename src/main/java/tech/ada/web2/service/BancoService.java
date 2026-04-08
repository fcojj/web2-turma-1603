package tech.ada.web2.service;

import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.ada.web2.dto.BancoResponseDto;
import tech.ada.web2.repository.BancoRepository;

@Service
@RequiredArgsConstructor
public class BancoService {

    //@Autowired
    private BancoRepository repository;

    public List<BancoResponseDto> getBancos(String nome) {
        var listaDeBancosDb = repository.getBancos();
        //converte a lista de bancos para uma lista de BancoDto, que é a classe que será retornada para o cliente
        var bancoDtos = listaDeBancosDb.stream()
                              .map(banco -> new BancoResponseDto(banco.getId(), banco.getNome(), banco.getIspb()))
                              .toList();

        if(nome == null) {
            return bancoDtos;
        }

        List<BancoResponseDto> bancosEncontrados = new ArrayList<>();
        for(BancoResponseDto banco : bancoDtos) {
            if(banco.nome().toLowerCase().contains(nome.toLowerCase())) {
                bancosEncontrados.add(banco);
            }
        }


        return bancosEncontrados;
    }
}