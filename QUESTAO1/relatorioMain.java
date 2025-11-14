package QUESTAO1;

public class relatorioMain {
    
    public static void main(String[] args) {

        
        relatorio relatorio1 = relatorioFactory.criarRelatorio("diario");
        System.out.println("=== Relatório Diário ===");
        System.out.println(relatorio1.fonteDados("Banco diário\n"));
        System.out.println(relatorio1.priorizacaoMetricas("Métricas do dia\n"));
        System.out.println(relatorio1.formato("PDF\n"));
        System.out.println(relatorio1.regraEspecifica("Gerente pode abrir\n"));
        System.out.println();
        
        relatorio relatorio2 = relatorioFactory.criarRelatorio("semanal");
        System.out.println("=== Relatório Semanal ===");
        System.out.println(relatorio2.fonteDados("DataLake\n"));
        System.out.println(relatorio2.priorizacaoMetricas("Métricas semanais\n"));
        System.out.println(relatorio2.formato("Excel\n"));
        System.out.println(relatorio2.regraEspecifica("Todos podem abrir\n"));
        System.out.println();

        relatorio relatorio3 = relatorioFactory.criarRelatorio("emergencial");
        System.out.println("=== Relatório Emergencial ===");
        System.out.println(relatorio3.fonteDados("Sistema em tempo real\n"));
        System.out.println(relatorio3.priorizacaoMetricas("Alertas urgentes\n"));
        System.out.println(relatorio3.formato("TXT\n"));
        System.out.println(relatorio3.regraEspecifica("Somente o coordenador pode abrir"));
        System.out.println();
    }
}
