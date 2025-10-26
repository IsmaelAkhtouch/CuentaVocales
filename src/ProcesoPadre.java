import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class ProcesoPadre {
    static void main() {
        int sumaVocales = 0;
        String[] vocales = {"aá","eé","ií","oó","uú"};
        for (String conjuntoVocal : vocales){
            ProcessBuilder pb = new ProcessBuilder("java", "-cp", System.getProperty("java.class.path"), "ProcesoHijo","ficheros/texto.txt", conjuntoVocal);
            try {
                Scanner sc = new Scanner(new InputStreamReader(pb.start().getInputStream()));
                int numVocal = sc.nextInt();
                System.out.println("La repetición de la vocal "+conjuntoVocal.charAt(0)+ " es: "+numVocal);
                sumaVocales += numVocal;
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("El total de vocales es: "+sumaVocales);
    }
}
