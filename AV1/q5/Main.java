package q5;

public class Main {


    // ==========================================================
    // Singleton:
    // ==========================================================

    private static class Logger {

        private static volatile Logger instance;

        private Logger() {
            System.out.println(">>> Logger instanciado. Configurando componentes de registro (apenas uma vez).");
        }

        public static Logger getInstance() {
            if (instance == null) {
                synchronized (Logger.class) {
                    if (instance == null) {
                        instance = new Logger();
                    }
                }
            }
            return instance;
        }

        public void log(String level, String message) {
            String logEntry = String.format("[%s] [%s] %s", java.time.LocalTime.now(), level, message);
            
            System.out.println("Log registrado: " + logEntry);
        }
        
        public String getHashCode() {
            return Integer.toHexString(this.hashCode());
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Teste de Concorrência do Logger Singleton ---");

        Runnable loggerTask = () -> {
    
            Logger logger = Logger.getInstance();
            String threadName = Thread.currentThread().getName();
            
            if (threadName.equals("Thread-A")) {
                 logger.log("ERRO", threadName + ": Falha de I/O detectada.");
            } else if (threadName.equals("Thread-B")) {
                 logger.log("EVENTO", threadName + ": Processamento de dados concluído.");
            } else {
                 logger.log("AUDITORIA", threadName + ": Acesso de rotina.");
            }
            
            System.out.println("-> " + threadName + " usa HashCode: " + logger.getHashCode());
        };

        Thread threadA = new Thread(loggerTask, "Thread-A");
        Thread threadB = new Thread(loggerTask, "Thread-B");
        Thread threadC = new Thread(loggerTask, "Thread-C");

        threadA.start();
        threadB.start();
        threadC.start();

        try {
            threadA.join();
            threadB.join();
            threadC.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\n--- Conclusão do Teste ---");
        Logger finalLogger = Logger.getInstance();
        finalLogger.log("FINAL", "Thread Principal: Verificação final de log.");
        System.out.println("-> Thread Principal usa HashCode: " + finalLogger.getHashCode());
        
    }
}