import java.io.BufferedReader;
import java.io.FileReader;

public class ProcesoHijo {
    static void main(String[] args) {
        System.out.println(cuentaVocales(args[0],args[1]));
    }

    static int cuentaVocales(String fichero, String conjuntoVocal){
        int sumaVocal = 0;
        String linea;
        try(BufferedReader br = new BufferedReader(new FileReader(fichero))){
            while ((linea = br.readLine())!= null){
                for(char caracter : linea.toCharArray()){
                    if (caracter == conjuntoVocal.charAt(0) || caracter == conjuntoVocal.charAt(1)){
                        sumaVocal += 1;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return sumaVocal;
    }
}
