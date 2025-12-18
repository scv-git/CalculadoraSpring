package co.edu.uniquindio.model;

import org.springframework.stereotype.Component;


@Component
public class Calculadora {

    public double calculate(double n1, double n2, String operador){

        switch (operador) {

            case "+":
                return n1+n2;
                

            case "-":
                return n1-n2;

            
            case "*":
                return n1*n2;

            
            case "/":
                if(n2==0){
                    throw new IllegalArgumentException("Division by zero");
                } else{
                    return n1/n2;
                }


            default:
                throw new IllegalArgumentException("Operador invalido");
            
        }
    }

    public boolean isOperatorValid(String operador){
        return "+".equals(operador)||"-".equals(operador)||"*".equals(operador)||"/".equals(operador);
    }


    
}
