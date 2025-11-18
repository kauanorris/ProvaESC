package q4;

public class Main {


    // ==========================================================
    // Chain of Responsibility: 
    // ==========================================================

    public static class Transaction {
        private double amount;
        private String userLocation;
        private boolean hasSuspiciousHistory;
        private String deviceId;
        private String userId;

        public Transaction(double amount, String userLocation, boolean hasSuspiciousHistory, String deviceId, String userId) {
            this.amount = amount;
            this.userLocation = userLocation;
            this.hasSuspiciousHistory = hasSuspiciousHistory;
            this.deviceId = deviceId;
            this.userId = userId;
        }

        public double getAmount() { return amount; }
        public String getUserLocation() { return userLocation; }
        public boolean hasSuspiciousHistory() { return hasSuspiciousHistory; }
        public String getDeviceId() { return deviceId; }
        public String getUserId() { return userId; }
        
        @Override
        public String toString() {
            return "Transaction [User: " + userId + ", Amount: R$" + amount + ", Location: " + userLocation + "]";
        }
    }

    public static abstract class VerificationHandler {
        private VerificationHandler nextHandler;

        public VerificationHandler setNext(VerificationHandler nextHandler) {
            this.nextHandler = nextHandler;
            return nextHandler;
        }

        public boolean handle(Transaction transaction) {
            if (!verify(transaction)) {
                System.out.println(" Transação BARRADA por: " + this.getClass().getSimpleName());
                return false; 
            }

            if (nextHandler != null) {
                return nextHandler.handle(transaction);
            }

            return true;
        }

        protected abstract boolean verify(Transaction transaction);
    }
    

    public static void main(String[] args) {
        
        System.out.println(" Montando a Cadeia de Verificações (Chain of Responsibility)...");

        VerificationHandler amountCheck = new VerificationHandler() {
            private static final double MAX_AMOUNT = 5000.0;
            @Override
            protected boolean verify(Transaction transaction) {
                if (transaction.getAmount() > MAX_AMOUNT) {
                    System.out.println(" Valor: R$" + transaction.getAmount() + " é suspeito (limite: R$" + MAX_AMOUNT + ")");
                    return false;
                }
                System.out.println(" Valor: R$" + transaction.getAmount() + " aprovado.");
                return true;
            }
        };

        VerificationHandler historyCheck = new VerificationHandler() {
            @Override
            protected boolean verify(Transaction transaction) {
                if (transaction.hasSuspiciousHistory()) {
                    System.out.println(" Histórico: O usuário possui histórico de atividades suspeitas.");
                    return false;
                }
                System.out.println(" Histórico do usuário aprovado.");
                return true;
            }
        };

        VerificationHandler deviceCheck = new VerificationHandler() {
            private static final String LAST_KNOWN_DEVICE = "DeviceId-007-User";
            @Override
            protected boolean verify(Transaction transaction) {
                if (!transaction.getDeviceId().equals(LAST_KNOWN_DEVICE)) {
                    System.out.println(" Dispositivo: " + transaction.getDeviceId() + " é incomum.");
                    return false;
                }
                System.out.println(" Dispositivo: " + transaction.getDeviceId() + " aprovado.");
                return true;
            }
        };

        VerificationHandler geoCheck = new VerificationHandler() {
            private static final String LAST_KNOWN_LOCATION = "São Paulo";
            @Override
            protected boolean verify(Transaction transaction) {
                if (!transaction.getUserLocation().equals(LAST_KNOWN_LOCATION)) {
                    System.out.println(" Localização: " + transaction.getUserLocation() + " não corresponde à última conhecida (" + LAST_KNOWN_LOCATION + ").");
                    return false;
                }
                System.out.println(" Localização: " + transaction.getUserLocation() + " aprovada.");
                return true;
            }
        };
        
        VerificationHandler newVelocityCheck = new VerificationHandler() {
            @Override
            protected boolean verify(Transaction transaction) {
                System.out.println(" Velocidade de transação aprovada (Nova Verificação).");
                return true;
            }
        };

        amountCheck
            .setNext(historyCheck)
            .setNext(deviceCheck)
            .setNext(geoCheck)
            .setNext(newVelocityCheck); 

        Transaction approvedTx = new Transaction(
            450.0, 
            "São Paulo", 
            false, 
            "DeviceId-007-User", 
            "User-444"
        );
        System.out.println("\n---  Processando Transação Aprovada: " + approvedTx + " ---");
        boolean isApproved1 = amountCheck.handle(approvedTx);
        System.out.println("Resultado Final: " + (isApproved1 ? "APROVADA" : "BARRADA"));
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        Transaction historyFailTx = new Transaction(
            100.0, 
            "São Paulo", 
            true, 
            "DeviceId-007-User", 
            "User-555"
        );
        System.out.println("---  Processando Transação Reprovada (Histórico): " + historyFailTx + " ---");
        boolean isApproved2 = amountCheck.handle(historyFailTx);
        System.out.println("Resultado Final: " + (isApproved2 ? "APROVADA" : "BARRADA"));

        System.out.println("\n" + "=".repeat(50) + "\n");
        
        Transaction geoFailTx = new Transaction(
            1000.0, 
            "Rio de Janeiro", 
            false, 
            "DeviceId-007-User", 
            "User-666"
        );
        System.out.println("---  Processando Transação Reprovada (Geolocalização): " + geoFailTx + " ---");
        boolean isApproved3 = amountCheck.handle(geoFailTx);
        System.out.println("Resultado Final: " + (isApproved3 ? "APROVADA" : "BARRADA"));
    }
}