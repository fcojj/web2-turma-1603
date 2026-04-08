package tech.ada.web2.repository;

import org.springframework.stereotype.Component;
import tech.ada.web2.model.Banco;

import java.util.ArrayList;
import java.util.List;

@Component
public class BancoRepositoryMemory {

    private final List<Banco> bancos;

    public BancoRepositoryMemory() {
        bancos = new ArrayList<>();
        bancos.add(new Banco("Banco do Brasil", "00000000"));
        bancos.add(new Banco("Caixa Econômica Federal", "00360305"));
        bancos.add(new Banco("Bradesco", "06271464"));
    }

    public List<Banco> getBancos() {
        return bancos;
    }

}