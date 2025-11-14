package QUESTAO2;

public class main {
    public static void main(String[] args) {
        
        calculadoraRisco calculadora = new calculadoraRisco();

        calculadora.setStrategy(new riscoAgressivo());
        System.out.println("Risco agressivo: " + calculadora.calcular(8000, 50000, 30));

        calculadora.setStrategy(new riscoModerado());
        System.out.println("Risco moderado: " + calculadora.calcular(8000, 50000, 30));

        calculadora.setStrategy(new riscoConservador());
        System.out.println("Risco conservador: " + calculadora.calcular(8000, 50000, 30));
        
    }
}

