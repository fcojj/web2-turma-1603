package tech.ada.web2.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tech.ada.web2.dto.BancoResponseDto;
import tech.ada.web2.service.BancoService;

import java.util.List;

@RestController
@RequestMapping("/bancos")
@RequiredArgsConstructor
@Slf4j
public class BancoController {

    private final BancoService service;
    private final String meuPrimeiroBean;


    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping()
    public BancoResponseDtoPaginado getBancos(@RequestParam(required = false) String nome,
                                            @RequestParam(required = false, defaultValue = "0") Integer pagina,
                                            @RequestParam(required = false, defaultValue = "2") Integer quantidadeItensPorPagina) {




        //return service.getBancos(nome);
        return service.getBancosPaginado(nome, pagina, quantidadeItensPorPagina);
    }

  /*  @GetMapping("/{id}")
    public ResponseEntity<Banco> getBancoById(@PathVariable Long id){
        for(Banco banco : bancos){
            if(banco.getId().equals(id)){
                return ResponseEntity.ok(banco);
            }
        }

        return ResponseEntity.notFound().build();
    }*/

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping()
    public ResponseEntity<BancoResponseDto> criarBanco(@RequestBody @Valid BancoRequestDto banco){

        log.info(meuPrimeiroBean);

        var bancoSaved = service.save(banco);
        return new ResponseEntity<>(bancoSaved, HttpStatus.CREATED);
    }

    /*@DeleteMapping("/{id}")
    public ResponseEntity<Banco> deletarBanco(@PathVariable Long id){
        for(Banco banco : bancos){
            if(banco.getId().equals(id)){
                bancos.remove(banco);
                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Banco> atualizarBanco(@PathVariable Long id, @RequestBody Banco banco){
        for(Banco bancoEncontrado : bancos){
            if(bancoEncontrado.getId().equals(id)){
                bancoEncontrado.setNome(banco.getNome());
                bancoEncontrado.setIspb(banco.getIspb());

                return ResponseEntity.ok(bancoEncontrado);
            }
        }

        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Banco> atualizarPartialBanco(@PathVariable Long id, @RequestBody Banco banco) {
        return bancos.stream()
                     .filter(b -> b.getId().equals(id))
                     .findFirst()
                     .map(bancoEncontrado -> {
                            if (StringUtils.hasText(banco.getNome())) {
                                bancoEncontrado.setNome(banco.getNome());
                            }
                            if (StringUtils.hasText(banco.getIspb())) {
                                bancoEncontrado.setIspb(banco.getIspb());
                            }
                            return ResponseEntity.ok(bancoEncontrado);
                     })
                     .orElse(ResponseEntity.notFound().build());
    }*/

    @PostMapping("/load-by-bean")
    public ResponseEntity<Void> loadBancosByBean(){

        service.loadBancosByBean();

        return ResponseEntity.noContent().build();
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PostMapping("/load-by-external-api")
    public void loadBancosByExternalApi(){
        service.carregaBancosFromBrasilApi();
    }
}