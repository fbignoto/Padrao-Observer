package padroescomportamentais.observer;

import java.util.Observable;

public class SensorCardiaco extends Observable {

    private String paciente;
    private Integer bpm;

    public SensorCardiaco(String paciente) {
        this.paciente = paciente;
    }

    public String getPaciente() {
        return paciente;
    }

    public Integer getBpm() {
        return bpm;
    }

    public void registrarBatimento(Integer bpm) {
        this.bpm = bpm;
        setChanged();
        notifyObservers();
    }

    @Override
    public String toString() {
        return "SensorCardiaco{" +
                "paciente='" + paciente + '\'' +
                ", bpm=" + bpm +
                '}';
    }
}
