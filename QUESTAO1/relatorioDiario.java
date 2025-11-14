package QUESTAO1;

public class relatorioDiario implements relatorio {

    @Override
    public String fonteDados(String fonte) {

        System.out.println("A fonte do relatório em diario é: ");
        return fonte;

    }

    @Override
    public String priorizacaoMetricas(String metricas) {
        
        System.out.println("As metricas utilizadas no relatório diario são: ");
        return metricas;

    }

    @Override
    public String formato(String formato) {

        System.out.println("O formato do relatório diario é: ");
        return formato ;

    }

    @Override
    public String regraEspecifica(String regra) {
        
        System.out.println("A regra para utilização desse relatório é utilizar o Excel para conversão dos dados");
        return regra;

    }
    
}
