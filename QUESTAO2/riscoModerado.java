package QUESTAO2;

public class riscoModerado implements riscoStrategy {

    @Override

    public double calcularRisco(double renda, double valorGuardado, int idade) {

        return (renda * 0.25) + (valorGuardado * 0.15) - (idade * 0.05);

    }
}

