package tech.ada.web2.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import tech.ada.web2.dto.BancoBrasilApiDto;

import java.util.List;

@FeignClient(
        value = "BrasilApiClient",
        url = "https://brasilapi.com.br/api/banks/v1"
)
public interface BrasilApiClient {

    @GetMapping()
    public List<BancoBrasilApiDto> getBancos();


    @GetMapping("/{code}")
    public BancoBrasilApiDto getBanco(@PathVariable String code);
}
