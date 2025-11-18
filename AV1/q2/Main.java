package q2;

public class Main {

    // ==========================================================
    // Strategy: 
    // ==========================================================
    public interface CalculoRiscoStrategy {
        
        double calcularRisco(double pontuacaoBase);
    }

    public static class ModeloAgressivoStrategy implements CalculoRiscoStrategy {
        @Override
        public double calcularRisco(double pontuacaoBase) {
            double fatorAgressivo = 1.5;
            System.out.println("-> Usando Modelo Agressivo (Fator: " + fatorAgressivo + ")");
            return pontuacaoBase * fatorAgressivo + 5.0; 
        }
    }

    public static class ModeloModeradoStrategy implements CalculoRiscoStrategy {
        @Override
        public double calcularRisco(double pontuacaoBase) {
            double fatorModerado = 1.0;
            System.out.println("-> Usando Modelo Moderado (Fator: " + fatorModerado + ")");
            return pontuacaoBase * fatorModerado;
        }
    }

    public static class ModeloConservadorStrategy implements CalculoRiscoStrategy {
        @Override
        public double calcularRisco(double pontuacaoBase) {
            double fatorConservador = 0.6;
            System.out.println("-> Usando Modelo Conservador (Fator: " + fatorConservador + ")");
            // Fórmula conservadora: Diminui o peso e subtrai uma penalidade.
            return pontuacaoBase * fatorConservador - 2.0;
        }
    }

    public static class AnaliseInvestimento {
        private CalculoRiscoStrategy estrategia;
        
        public AnaliseInvestimento(CalculoRiscoStrategy estrategiaInicial) {
            this.estrategia = estrategiaInicial;
        }

        public void setEstrategia(CalculoRiscoStrategy novaEstrategia) {
            System.out.println("\n--- Estratégia de cálculo alterada em tempo de execução. ---");
            this.estrategia = novaEstrategia;
        }

        public double executarCalculoRisco(int idCliente, double dadosCliente) {
            System.out.println("--- Executando análise para o Cliente #" + idCliente + " ---");
            System.out.println("Dados iniciais do cliente: " + dadosCliente);
            
            double indiceRisco = estrategia.calcularRisco(dadosCliente);
            
            System.out.println("Índice de Risco Final Calculado: " + String.format("%.2f", indiceRisco));
            System.out.println("----------------------------------------------");
            return indiceRisco;
        }
    }

    public static void main(String[] args) {
        
        double pontuacaoCliente1 = 20.0;
        double pontuacaoCliente2 = 35.0;

        CalculoRiscoStrategy estrategiaInicial = new ModeloModeradoStrategy();
        AnaliseInvestimento analise = new AnaliseInvestimento(estrategiaInicial);
        
        System.out.println("### CLIENTE 1: Configuração Padrão (Moderada) ###");
        analise.executarCalculoRisco(101, pontuacaoCliente1);
        
        CalculoRiscoStrategy novaEstrategia = new ModeloAgressivoStrategy();
        analise.setEstrategia(novaEstrategia);
        
        System.out.println("\n### CLIENTE 2: Configuração Específica (Agressiva) ###");
        analise.executarCalculoRisco(202, pontuacaoCliente2);

        CalculoRiscoStrategy testeEstrategia = new ModeloConservadorStrategy();
        analise.setEstrategia(testeEstrategia);
        
        System.out.println("\n### TESTE: Nova Regra de Cálculo (Conservadora) ###");
        analise.executarCalculoRisco(303, pontuacaoCliente1);
    }
}
