package com.marcelo.primeiraapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Map;
import java.util.HashMap;


@RestController
public class HelloController {
	
	@GetMapping("/hello")
	public String Hello() {
		return "Olá Marcelo, tua primeira API está funcionando 😎🔥";
	}
	
    @GetMapping("/somar")
    public String somar(@RequestParam int a,
                        @RequestParam int b) {

        int resultado = a + b;

        return "A soma de " + a + " + " + b + " é = " + resultado;
    }

    @GetMapping("/info")
    public Map<String, String> info() {
        Map<String, String> dados = new HashMap<>();

        dados.put("nome", "Marcelo");
        dados.put("status", "API funcionando");
        dados.put("versao", "1.0");

        return dados;
    }

}