package QUESTAO2;

public class calculadoraRisco {

    private riscoStrategy strategy;

    public void setStrategy(riscoStrategy strategy) {

        this.strategy = strategy;

    }

    public double calcular(double renda, double valorGuardado, int idade) {

        return strategy.calcularRisco(renda, valorGuardado, idade);

    }
}

