package padroescomportamentais.observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SensorCardiacoTest {

    @Test
    void deveNotificarMonitorAoRegistrarBatimento() {
        SensorCardiaco sensor = new SensorCardiaco("João Silva");
        MonitorHospitalar monitor = new MonitorHospitalar("Monitor UTI");
        monitor.conectar(sensor);

        sensor.registrarBatimento(75);

        assertEquals("Monitor UTI registrou 75 bpm do paciente João Silva", monitor.getUltimaLeitura());
    }

    @Test
    void deveNotificarAplicativoAoRegistrarBatimento() {
        SensorCardiaco sensor = new SensorCardiaco("Maria Souza");
        AplicativoSaude app = new AplicativoSaude("HealthApp");
        app.vincular(sensor);

        sensor.registrarBatimento(88);

        assertEquals("HealthApp: batimento de 88 bpm sincronizado para Maria Souza", app.getUltimaNotificacao());
    }

    @Test
    void deveDispararAlertaDeBradicardia() {
        SensorCardiaco sensor = new SensorCardiaco("Carlos Lima");
        AlertaEmergencia alerta = new AlertaEmergencia();
        alerta.monitorar(sensor);

        sensor.registrarBatimento(35);

        assertEquals("ALERTA: bradicardia detectada em Carlos Lima (35 bpm)", alerta.getUltimoAlerta());
    }

    @Test
    void deveDispararAlertaDeTaquicardia() {
        SensorCardiaco sensor = new SensorCardiaco("Ana Pereira");
        AlertaEmergencia alerta = new AlertaEmergencia();
        alerta.monitorar(sensor);

        sensor.registrarBatimento(160);

        assertEquals("ALERTA: taquicardia detectada em Ana Pereira (160 bpm)", alerta.getUltimoAlerta());
    }

    @Test
    void deveIndicarBatimentoNormalNoAlerta() {
        SensorCardiaco sensor = new SensorCardiaco("Pedro Rocha");
        AlertaEmergencia alerta = new AlertaEmergencia();
        alerta.monitorar(sensor);

        sensor.registrarBatimento(72);

        assertEquals("Normal: Pedro Rocha com 72 bpm", alerta.getUltimoAlerta());
    }

    @Test
    void deveNotificarTodosOsObservadoresSimultaneamente() {
        SensorCardiaco sensor = new SensorCardiaco("Luiza Costa");
        MonitorHospitalar monitor = new MonitorHospitalar("Monitor Cardio");
        AplicativoSaude app = new AplicativoSaude("VidaApp");
        AlertaEmergencia alerta = new AlertaEmergencia();

        monitor.conectar(sensor);
        app.vincular(sensor);
        alerta.monitorar(sensor);

        sensor.registrarBatimento(95);

        assertEquals("Monitor Cardio registrou 95 bpm do paciente Luiza Costa", monitor.getUltimaLeitura());
        assertEquals("VidaApp: batimento de 95 bpm sincronizado para Luiza Costa", app.getUltimaNotificacao());
        assertEquals("Normal: Luiza Costa com 95 bpm", alerta.getUltimoAlerta());
    }

    @Test
    void naoDeveNotificarObservadorNaoConectado() {
        SensorCardiaco sensor = new SensorCardiaco("Roberto Alves");
        MonitorHospitalar monitor = new MonitorHospitalar("Monitor Sala");

        sensor.registrarBatimento(80);

        assertNull(monitor.getUltimaLeitura());
    }

    @Test
    void deveAtualizarLeituraAoCadaNovoBatimento() {
        SensorCardiaco sensor = new SensorCardiaco("Fernanda Lima");
        MonitorHospitalar monitor = new MonitorHospitalar("Monitor HD");
        monitor.conectar(sensor);

        sensor.registrarBatimento(60);
        assertEquals("Monitor HD registrou 60 bpm do paciente Fernanda Lima", monitor.getUltimaLeitura());

        sensor.registrarBatimento(120);
        assertEquals("Monitor HD registrou 120 bpm do paciente Fernanda Lima", monitor.getUltimaLeitura());
    }
}
