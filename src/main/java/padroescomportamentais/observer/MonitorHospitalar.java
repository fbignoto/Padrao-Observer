package padroescomportamentais.observer;

import java.util.Observable;
import java.util.Observer;

public class MonitorHospitalar implements Observer {

    private String descricao;
    private String ultimaLeitura;

    public MonitorHospitalar(String descricao) {
        this.descricao = descricao;
    }

    public String getUltimaLeitura() {
        return ultimaLeitura;
    }

    public void conectar(SensorCardiaco sensor) {
        sensor.addObserver(this);
    }

    @Override
    public void update(Observable sensor, Object arg) {
        SensorCardiaco sensorCardiaco = (SensorCardiaco) sensor;
        this.ultimaLeitura = descricao + " registrou " + sensorCardiaco.getBpm() +
                " bpm do paciente " + sensorCardiaco.getPaciente();
    }
}
