package co.edu.uniquindio.controller;

import co.edu.uniquindio.service.CalculadoraService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/calculadora")
public class CalculadoraController {
    private final CalculadoraService calculadoraService;

    public CalculadoraController(CalculadoraService calculadoraService) {
        this.calculadoraService = calculadoraService;
    }

    @GetMapping("/calcular")
     public double calculate(@RequestParam double num1
            ,@RequestParam double num2
            ,@RequestParam String operador){
        operador= operador.trim();
        if (operador.isEmpty()) {
            operador = "+";
        }

        return calculadoraService.calculateService(num1, num2, operador);
    }




}
