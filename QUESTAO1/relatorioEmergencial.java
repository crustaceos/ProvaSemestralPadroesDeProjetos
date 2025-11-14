package QUESTAO1;

public class relatorioEmergencial implements relatorio{

    @Override
    public String fonteDados(String fonte) {

        System.out.println("A fonte do relatório em emergencial é: ");
        return fonte;

    }

    @Override
    public String priorizacaoMetricas(String metricas) {
        
        System.out.println("As metricas utilizadas no relatório emergencial são: ");
        return metricas;

    }

    @Override
    public String formato(String formato) {

        System.out.println("O formato do relatório emergencial é: ");
        return formato ;

    }

    @Override
    public String regraEspecifica(String regra) {
        
        return regra;

    }
    
}
