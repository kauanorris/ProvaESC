package q3;

import java.util.ArrayList;
import java.util.List;


    // ==========================================================
    // Observer: 
    // ==========================================================

interface SensorSubject {
    void attach(SensorObserver observer);
    void detach(SensorObserver observer);
    void notifyObservers();
}

interface SensorObserver {
    void update(String sensorId, double temperatura, double umidade, double poluicao);
}

class EnvironmentalSensor implements SensorSubject {
    private String sensorId;
    private double temperatura;
    private double umidade;
    private double poluicao;
    private List<SensorObserver> observers = new ArrayList<>();

    public EnvironmentalSensor(String sensorId) {
        this.sensorId = sensorId;
    }

    @Override
    public void attach(SensorObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println(" Módulo inscrito: " + observer.getClass().getSimpleName());
        }
    }

    @Override
    public void detach(SensorObserver observer) {
        observers.remove(observer);
        System.out.println(" Módulo desinscrito: " + observer.getClass().getSimpleName());
    }

    @Override
    public void notifyObservers() {
        System.out.println("\n--- Notificação do Sensor " + sensorId + " ---");
        for (SensorObserver observer : observers) {
            observer.update(this.sensorId, this.temperatura, this.umidade, this.poluicao);
        }
    }

    public void setNewData(double temperatura, double umidade, double poluicao) {
        System.out.println("\n[Sensor " + sensorId + "]: Novos dados coletados: Temp=" + temperatura + "°C, Umid=" + umidade + "%, Poluição=" + poluicao);
        this.temperatura = temperatura;
        this.umidade = umidade;
        this.poluicao = poluicao;
        
        notifyObservers();
    }
}
class ControlPanelModule implements SensorObserver {
    @Override
    public void update(String sensorId, double temperatura, double umidade, double poluicao) {
        System.out.println("📊 [Painel de Controle]: Atualizado do Sensor " + sensorId + 
                           " -> Exibindo Temp: " + temperatura + "°C");
    }
}

class AlertModule implements SensorObserver {
    private static final double TEMP_LIMIT = 30.0;
    
    @Override
    public void update(String sensorId, double temperatura, double umidade, double poluicao) {
        System.out.print("🚨 [Módulo de Alerta]: Verificando condições...");
        if (temperatura > TEMP_LIMIT) {
            System.out.println("!!! ALERTA ATIVADO !!! Temperatura (" + temperatura + "°C) acima do limite de " + TEMP_LIMIT + "°C.");
        } else {
            System.out.println(" Nenhuma anomalia crítica.");
        }
    }
}

class HistoricalLoggingModule implements SensorObserver {
    @Override
    public void update(String sensorId, double temperatura, double umidade, double poluicao) {
        System.out.println("💾 [Módulo de Registro Histórico]: Dados do Sensor " + sensorId + 
                           " salvos no banco de dados.");
    }
}

public class Main {
    public static void main(String[] args) {
        EnvironmentalSensor sensor01 = new EnvironmentalSensor("S01-RegiaoA");

        SensorObserver panel = new ControlPanelModule();
        SensorObserver alerts = new AlertModule();
        SensorObserver logger = new HistoricalLoggingModule();

        System.out.println("--- FASE DE INSCRIÇÃO ---");
        sensor01.attach(panel);
        sensor01.attach(alerts);
        sensor01.attach(logger);
        System.out.println("------------------------\n");
        System.out.println("\n--- SIMULAÇÃO 1: Coleta de Dados Normais ---");
        sensor01.setNewData(25.5, 60.2, 15.0);
        
        System.out.println("\n--- SIMULAÇÃO 2: Coleta de Dados com Anomalia ---");
        sensor01.setNewData(31.2, 55.0, 25.5);
        
        SensorObserver backupLogger = new HistoricalLoggingModule();
        System.out.println("\n--- ADICIONANDO NOVO MÓDULO ---");
        sensor01.attach(backupLogger);
        
        System.out.println("\n--- SIMULAÇÃO 3: Nova Leitura (com novo módulo) ---");
        sensor01.setNewData(28.0, 70.0, 10.0);
        
        System.out.println("\n--- REMOVENDO MÓDULO DE ALERTA ---");
        sensor01.detach(alerts);
        
        System.out.println("\n--- SIMULAÇÃO 4: Leitura final (Alerta removido) ---");
        sensor01.setNewData(32.0, 45.0, 30.0); 
    }
}