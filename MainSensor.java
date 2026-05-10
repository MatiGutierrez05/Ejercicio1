import java.util.Scanner;

public class MainSensor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX = 3;
        SensorTemperatura[] sensores = new SensorTemperatura[MAX];

        System.out.println("REGISTRO DE SENSORES");
        for (int i = 0; i < sensores.length; i++) {
            System.out.print("Ingrese ID del Sensor " + (i+1) + ": ");
            String id = sc.nextLine();
            System.out.print("Ingrese el valor actual de temperatura: ");
            double valor = Double.parseDouble(sc.nextLine());
            System.out.print("Ingrese la unidad (C/F): ");
            String unidad = sc.nextLine();

            sensores[i] = new SensorTemperatura(id, valor, unidad);
        }

        System.out.println("\nLECTURA DE TEMPERATURAS");
        for (int i = 0; i < sensores.length; i++) {
            sensores[i].mostrarLectura();
        }
    }
}