package QUESTAO2;

public class riscoConservador implements riscoStrategy {

    @Override
    public double calcularRisco(double renda, double valorGuardado, int idade) {

        return (renda * 0.1) + (valorGuardado * 0.05) - (idade * 0.02);

    }
}

