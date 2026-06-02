import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;


public class Empleado {

    private String rut;
    private String nombre;
    private LocalTime horaInicio;
    private LocalTime horaSalida;

    private static final LocalTime Hora_lin = LocalTime.of(8, 30);
    private static final LocalTime Hora_sa = LocalTime.of(17, 0);
    private static final String DIRECTORIO = "registros/";

    public Empleado(String rut, String nombre) {
        this.rut=rut;
        this.nombre=nombre;
    }

    public void setInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public void setSalida(LocalTime horaSalida) {
        this.horaSalida = horaSalida;
    }


    //el atrasp
    private boolean hayAtraso() {
        boolean atras = horaInicio.isAfter(Hora_lin);
        return atras;
    }

    private String calcularTiempoExtra(){
        if (!horaSalida.isAfter(Hora_sa)){
            return "";
        }

        Duration duracion = Duration.between(Hora_sa, horaSalida);
        long horas = duracion.toHours();
        long minutos = duracion.toMinutesPart();
        return String.format("[ TIEMPO EXTRA: %dh %dm ]", horas, minutos);
    }

    //guar

    public void guardarIngreso() throws IOException {
        new File(DIRECTORIO).mkdirs();
        String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("dd_MM_yyyy"));
        String nombreArchivo = DIRECTORIO + "Ingreso_Empleados_Fecha_" + fecha + ".txt";

        String registro = String.format("Rut: %s | Nombre: %s | Hora de ingreso: %02d:%02d",
                rut, nombre, horaInicio.getHour(), horaInicio.getMinute());

        if (hayAtraso()) registro += " [ ATRASO ]";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo, true))) {
            writer.write(registro);
            writer.newLine();
        }
        System.out.println("Ingreso guardado: " + registro);
    }

    //sali

    public void guardarSalida() throws IOException {
        new File(DIRECTORIO).mkdirs();
        String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("dd_MM_yyyy"));
        String nombreArchivo = DIRECTORIO + "Salida_Empleados_Fecha_" + fecha + ".txt";

        String registro = String.format("Rut: %s | Nombre: %s | Hora de salida: %02d:%02d ",
                rut, nombre, horaSalida.getHour(), horaSalida.getMinute());

        registro += calcularTiempoExtra();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo, true))) {
            writer.write(registro);
            writer.newLine();
        }
        System.out.println("Salida guardada: " + registro);
    }
}














