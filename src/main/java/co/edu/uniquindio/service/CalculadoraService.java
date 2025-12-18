package co.edu.uniquindio.service;

import co.edu.uniquindio.model.Calculadora;
import org.springframework.stereotype.Service;


@Service
public class CalculadoraService {

    private final Calculadora calculadora;

    public CalculadoraService(Calculadora calculadora) {
        this.calculadora = calculadora;
    }

    public double calculateService(double n1, double n2,String operator){
        return calculadora.calculate(n1,n2,operator);
    }

    public boolean isOperatorValidService(String operator){
        return calculadora.isOperatorValid(operator);
    }


}
