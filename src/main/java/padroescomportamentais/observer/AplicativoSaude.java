package padroescomportamentais.observer;

import java.util.Observable;
import java.util.Observer;

public class AplicativoSaude implements Observer {

    private String nomeApp;
    private String ultimaNotificacao;

    public AplicativoSaude(String nomeApp) {
        this.nomeApp = nomeApp;
    }

    public String getUltimaNotificacao() {
        return ultimaNotificacao;
    }

    public void vincular(SensorCardiaco sensor) {
        sensor.addObserver(this);
    }

    @Override
    public void update(Observable sensor, Object arg) {
        SensorCardiaco sensorCardiaco = (SensorCardiaco) sensor;
        this.ultimaNotificacao = nomeApp + ": batimento de " + sensorCardiaco.getBpm() +
                " bpm sincronizado para " + sensorCardiaco.getPaciente();
    }
}
