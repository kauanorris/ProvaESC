package q1;
import java.util.Scanner;

public class Main {

    // --- 1. INTERFACE DO PRODUTO: Define a estrutura comum para todos os relatórios. ---
    public interface Relatorio {
        void prepararDados();
        void formatar();
        void gerar();
    }

    // --- 2. PRODUTOS CONCRETOS (Relatórios Específicos) ---

    public static class RelatorioDiario implements Relatorio {
        @Override
        public void prepararDados() {
            System.out.println("-> Relatório Diário: Puxando dados da base 'TransacoesDiarias' (Foco: Entrega x Coleta).");
        }

        @Override
        public void formatar() {
            System.out.println("-> Relatório Diário: Formatando em dashboard resumido.");
        }

        @Override
        public void gerar() {
            System.out.println("✅ Relatório Diário gerado com sucesso.");
        }
    }

    public static class RelatorioSemanal implements Relatorio {
        @Override
        public void prepararDados() {
            System.out.println("-> Relatório Semanal: Puxando dados consolidados da base 'HistoricoSemanal' (Foco: Custo Operacional).");
        }

        @Override
        public void formatar() {
            System.out.println("-> Relatório Semanal: Formatando em relatório analítico com gráficos comparativos.");
        }

        @Override
        public void gerar() {
            System.out.println("✅ Relatório Semanal gerado com sucesso.");
        }
    }
    
    // --- 3. CRIADOR ABSTRATO: Define a interface do Factory Method e o processo comum de geração. ---
    public static abstract class CriadorRelatorio {

        // O Factory Method em si. Implementado nas subclasses.
        protected abstract Relatorio criarRelatorio();

        // Método que usa o Factory Method para delegar a criação e orquestrar o processo.
        public Relatorio processarGeracaoRelatorio() {
            Relatorio relatorio = criarRelatorio(); // Delegação da criação.

            System.out.println("\n*** INÍCIO DO PROCESSO DE GERAÇÃO ***");
            System.out.println(" Tipo de Relatório: " + relatorio.getClass().getSimpleName());
            
            // As etapas de preparação são específicas do relatório instanciado.
            relatorio.prepararDados();
            relatorio.formatar();
            relatorio.gerar();
            
            System.out.println("*** FIM DO PROCESSO DE GERAÇÃO ***");
            
            return relatorio;
        }
    }

    // --- 4. CRIADORES CONCRETOS (Fábricas Específicas) ---
    
    public static class CriadorRelatorioDiario extends CriadorRelatorio {
        @Override
        protected Relatorio criarRelatorio() {
            // A fábrica retorna o produto concreto específico.
            return new RelatorioDiario();
        }
    }

    public static class CriadorRelatorioSemanal extends CriadorRelatorio {
        @Override
        protected Relatorio criarRelatorio() {
            // A fábrica retorna o produto concreto específico.
            return new RelatorioSemanal();
        }
    }

    // --------------------------------------------------------------------------------
    // --- CLASSE PRINCIPAL E MÉTODO MAIN PARA EXECUÇÃO ---
    // --------------------------------------------------------------------------------

    public static void main(String[] args) {
        
        System.out.println("--- Sistema de Geração de Relatórios de Logística (Factory Method) ---");

        // 1. Geração do Relatório Diário
        CriadorRelatorio criadorDiario = new CriadorRelatorioDiario();
        criadorDiario.processarGeracaoRelatorio();

        System.out.println("\n" + "-".repeat(50) + "\n");

        // 2. Geração do Relatório Semanal
        CriadorRelatorio criadorSemanal = new CriadorRelatorioSemanal();
        criadorSemanal.processarGeracaoRelatorio();

        System.out.println("\n" + "-".repeat(50) + "\n");
        System.out.println("Demo de Extensibilidade: Se um 'RelatorioEmergencial' fosse adicionado, ");
        System.out.println("aqui bastaria criar 'CriadorRelatorioEmergencial' para usá-lo, ");
        System.out.println("sem alterar o código de 'CriadorRelatorio' ou dos relatórios existentes.");
    }
}