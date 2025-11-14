package QUESTAO1;

public class relatorioSemanal implements relatorio{

    @Override
    public String fonteDados(String fonte) {

        System.out.println("A fonte do relatório em semanal é: ");
        return fonte;

    }

    @Override
    public String priorizacaoMetricas(String metricas) {
        
        System.out.println("As metricas utilizadas no relatório Semanal são: ");
        return metricas;

    }

    @Override
    public String formato(String formato) {

        System.out.println("O formato do relatório semanal é: ");
        return formato ;

    }

    @Override
    public String regraEspecifica(String regra) {
        
        System.out.println("A regra para utilização desse relatório é utilizar um conversor Online");
        return regra;

    }
    
}
