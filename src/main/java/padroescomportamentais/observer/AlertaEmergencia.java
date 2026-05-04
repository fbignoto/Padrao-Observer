package padroescomportamentais.observer;

import java.util.Observable;
import java.util.Observer;

public class AlertaEmergencia implements Observer {

    private static final int BPM_MINIMO = 40;
    private static final int BPM_MAXIMO = 150;

    private String ultimoAlerta;

    public String getUltimoAlerta() {
        return ultimoAlerta;
    }

    public void monitorar(SensorCardiaco sensor) {
        sensor.addObserver(this);
    }

    @Override
    public void update(Observable sensor, Object arg) {
        SensorCardiaco sensorCardiaco = (SensorCardiaco) sensor;
        int bpm = sensorCardiaco.getBpm();
        String paciente = sensorCardiaco.getPaciente();

        if (bpm < BPM_MINIMO) {
            this.ultimoAlerta = "ALERTA: bradicardia detectada em " + paciente + " (" + bpm + " bpm)";
        } else if (bpm > BPM_MAXIMO) {
            this.ultimoAlerta = "ALERTA: taquicardia detectada em " + paciente + " (" + bpm + " bpm)";
        } else {
            this.ultimoAlerta = "Normal: " + paciente + " com " + bpm + " bpm";
        }
    }
}
