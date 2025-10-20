import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("SISTEMA VETERINARIA\n");

        System.out.println("Generación de datos\n");

        // Crear 500 dueños
        Dueno[] duenos = new Dueno[500];
        for (int i = 0; i < duenos.length; i++) {
            long idDueno = i + 1;
            String telefono = "502-" + (10000000 + i);

            if (i % 2 == 0) {
                duenos[i] = new Dueno(
                        idDueno,
                        "Dueño " + idDueno,
                        telefono,
                        "dueno" + idDueno + "@email.com",
                        "Dirección " + idDueno
                );
            } else {
                duenos[i] = new Dueno(idDueno, "Dueño " + idDueno, telefono);
            }
        }

        // Crear 1000 mascotas
        Paciente[] pacientes = new Paciente[1000];
        for (int i = 0; i < pacientes.length; i++) {
            long idPaciente = i + 1;
            String especie = (i % 2 == 0) ? "perro" : "gato";
            int edadMeses = (i % 120) + 1;
            double pesoKg = 1.0 + (i % 30);

            pacientes[i] = new Paciente(
                    idPaciente,
                    "Mascota " + idPaciente,
                    especie,
                    "mestizo",
                    edadMeses,
                    pesoKg
            );
        }

        // Imprimir primeros 3 dueños
        System.out.println("Primeros 3 dueños:");
        for (int i = 0; i < 3; i++) {
            System.out.println(duenos[i].resumen());
        }

        // Imprimir primeras 6 mascotas
        System.out.println("\nPrimeras 6 mascotas:");
        for (int i = 0; i < 6; i++) {
            System.out.println(pacientes[i].resumen());
        }

        System.out.println("\n\nReportes\n");

        // 1. Conteo de cachorros
        int contadorCachorros = 0;
        for (int i = 0; i < pacientes.length; i++) {
            if (pacientes[i].esCachorro()) {
                contadorCachorros++;
            }
        }
        System.out.println("1. Cachorros (< 12 meses): " + contadorCachorros);

        // 2. Distribución por especie
        int contadorPerros = 0;
        int contadorGatos = 0;
        for (int i = 0; i < pacientes.length; i++) {
            if (pacientes[i].getEspecie().equals("perro")) {
                contadorPerros++;
            } else if (pacientes[i].getEspecie().equals("gato")) {
                contadorGatos++;
            }
        }
        System.out.println("\n2. Distribución por especie:");
        System.out.println("   Perros: " + contadorPerros);
        System.out.println("   Gatos: " + contadorGatos);

        // 3. Peso promedio por especie
        double sumaPerros = 0;
        double sumaGatos = 0;
        for (int i = 0; i < pacientes.length; i++) {
            if (pacientes[i].getEspecie().equals("perro")) {
                sumaPerros += pacientes[i].getPesoKg();
            } else {
                sumaGatos += pacientes[i].getPesoKg();
            }
        }
        double promedioPerros = sumaPerros / contadorPerros;
        double promedioGatos = sumaGatos / contadorGatos;
        System.out.println("\n3. Peso promedio por especie:");
        System.out.println("   Perros: " + String.format("%.2f", promedioPerros) + " kg");
        System.out.println("   Gatos: " + String.format("%.2f", promedioGatos) + " kg");

        // 4. Top 5 mascotas más longevas
        System.out.println("\n4. Top 5 mascotas más longevas:");
        boolean[] yaUsado = new boolean[pacientes.length];

        for (int top = 0; top < 5; top++) {
            int indiceMayor = -1;
            int edadMaxima = -1;

            for (int i = 0; i < pacientes.length; i++) {
                if (!yaUsado[i] && pacientes[i].getEdadMeses() > edadMaxima) {
                    edadMaxima = pacientes[i].getEdadMeses();
                    indiceMayor = i;
                }
            }

            if (indiceMayor != -1) {
                yaUsado[indiceMayor] = true;
                System.out.println("   " + (top + 1) + ". " + pacientes[indiceMayor].resumen());
            }
        }

        System.out.println("\n\nCitas\n");

        // Crear 40 citas
        Cita[] citas = new Cita[40];
        LocalDateTime fechaBase = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0);

        for (int i = 0; i < 40; i++) {
            Paciente pacienteCita = pacientes[i];
            LocalDateTime fechaCita = fechaBase.plusHours(i);
            citas[i] = new Cita(i + 1, fechaCita, pacienteCita);
        }

        System.out.println("Se crearon 40 citas para los próximos días\n");

        // 2. Acciones por condiciones
        System.out.println("Procesando acciones según ID de cita:");
        for (int i = 0; i < citas.length; i++) {
            long idCita = citas[i].getId();

            if (idCita % 2 == 0) {
                citas[i].reagendar();
                System.out.println("  Cita #" + idCita + " reagendada");
            } else if (idCita % 3 == 0) {
                citas[i].cancelar("no puede asistir");
            } else {
                citas[i].marcarAtendida();
            }
        }

        // 3. Resumen final
        System.out.println("\n\nResumen de todas las citas:");
        for (int i = 0; i < citas.length; i++) {
            System.out.println(citas[i].resumen());
        }
    }
}