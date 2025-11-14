package QUESTAO1;

public class relatorioFactory {
    
     public static relatorio criarRelatorio(String tipo) {

        switch (tipo) {

            case "diario":
                return new relatorioDiario();
            case "emergencial":
                return new relatorioEmergencial();
            case "semanal":
                return new relatorioSemanal();
            default:
                throw new IllegalArgumentException("Tipo de relatório ainda não criado!");

        }
    }

}
