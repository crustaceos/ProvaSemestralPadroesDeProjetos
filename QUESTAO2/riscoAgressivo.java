package QUESTAO2;

public class riscoAgressivo implements riscoStrategy {

    @Override
    public double calcularRisco(double renda, double valorGuardado, int idade) {

         return (renda * 0.4) + (valorGuardado * 0.2) - (idade * 0.1);

    }

}
