package tech.ada.web2.controller;


import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tech.ada.web2.dto.BancoResponseDto;
import tech.ada.web2.service.BancoService;

@RestController
@RequestMapping("/bancos")
@RequiredArgsConstructor
public class BancoController {

    private final BancoService service;


    @GetMapping()
    public List<BancoResponseDto> getBancos(@RequestParam(required = false) String nome,
                                            @RequestParam(required = false, defaultValue = "0") Integer pagina,
                                            @RequestParam(required = false, defaultValue = "2") Integer quantidadeItensPorPagina) {
        //return service.getBancos(nome);
        return service.getBancosPaginado(nome, pagina, quantidadeItensPorPagina).getResultados();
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

    @PostMapping()
    public ResponseEntity<BancoResponseDto> criarBanco(@RequestBody BancoRequestDto banco){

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
}