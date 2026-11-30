import java.util.Scanner;

public class Ejercicioregistro {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String nombre;
        String documento;
        int edad;
        String tipoUsuario;
        double temperatura;
        String motivoConsulta;
        String prioridad;

        // Nombre completo
        do {
            System.out.print("Ingrese el nombre completo: ");
            nombre = teclado.nextLine();

            if (nombre.trim().isEmpty() || nombre.trim().split(" ").length < 2) {
                System.out.println("Error: Debe ingresar nombre y apellido.");
            }

        } while (nombre.trim().isEmpty() || nombre.trim().split(" ").length < 2);

        // Documento
        do {
            System.out.print("Ingrese el documento: ");
            documento = teclado.nextLine();

            if (!documento.matches("[0-9]+")) {
                System.out.println("Error: El documento debe ser numérico.");
            } else if (documento.length() < 6 || documento.length() > 10) {
                System.out.println("Error: El documento debe tener entre 6 y 10 dígitos.");
            }

        } while (!documento.matches("[0-9]+")
                || documento.length() < 6
                || documento.length() > 10);

        // Edad
        do {
            System.out.print("Ingrese la edad: ");
            edad = teclado.nextInt();

            if (edad < 16 || edad > 100) {
                System.out.println("Error: La edad debe estar entre 16 y 100 años.");
            }

        } while (edad < 16 || edad > 100);

        teclado.nextLine();

        // Tipo de usuario
        do {
            System.out.print("Ingrese el tipo de usuario (estudiante, docente o administrativo): ");
            tipoUsuario = teclado.nextLine().toLowerCase();

            if (!tipoUsuario.equals("estudiante")
                    && !tipoUsuario.equals("docente")
                    && !tipoUsuario.equals("administrativo")) {

                System.out.println("Error: Tipo de usuario inválido.");
            }

        } while (!tipoUsuario.equals("estudiante")
                && !tipoUsuario.equals("docente")
                && !tipoUsuario.equals("administrativo"));

        // Temperatura
        do {
            System.out.print("Ingrese la temperatura corporal: ");
            temperatura = teclado.nextDouble();

            if (temperatura < 35 || temperatura > 42) {
                System.out.println("Error: La temperatura debe estar entre 35 °C y 42 °C.");
            }

        } while (temperatura < 35 || temperatura > 42);

        teclado.nextLine();

        // Motivo de consulta
        do {

            System.out.print("Ingrese el motivo de consulta: ");
            motivoConsulta = teclado.nextLine();

            if (motivoConsulta.trim().isEmpty()) {
                System.out.println("Error: El motivo de consulta no puede estar vacío.");
            }

        } while (motivoConsulta.trim().isEmpty());

        // Casos considerados de prioridad alta
        String[] casosAlta = {
            "fiebre alta",
            "dolor de cabeza",
            "dolor de cabeza leve",
            "malestar general",
            "vomito"
        };

        prioridad = "BAJA";

        for (String caso : casosAlta) {

            if (motivoConsulta.equalsIgnoreCase(caso)) {
                prioridad = "ALTA";
                break;
            }
        }

        // Resumen final
        System.out.println("\n=========== INFORMACIÓN DEL PACIENTE ===========");
        System.out.println("Nombre: " + nombre);
        System.out.println("Documento: " + documento);
        System.out.println("Edad: " + edad);
        System.out.println("Tipo de usuario: " + tipoUsuario);
        System.out.println("Temperatura: " + temperatura + " °C");
        System.out.println("Motivo de consulta: " + motivoConsulta);
        System.out.println("Prioridad de atención: " + prioridad);

        teclado.close();
    }
}