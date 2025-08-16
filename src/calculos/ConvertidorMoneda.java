package calculos;
import modelos.Monedas;
import java.util.Scanner;

public class ConvertidorMoneda {
    public static void convertir(String monedaOrigen, String monedaDestino, VerificacionMoneda verificacion, Scanner lectura ){
        double monto;
        double montoConvertir;

        Monedas monedas = verificacion.buscarMoneda(monedaOrigen,monedaDestino);
        System.out.println("Ingrese el monto de: " + monedaOrigen);
        monto = Double.parseDouble(lectura.nextLine());
        montoConvertir=monto*monedas.conversion_rate();
        System.out.println("El valor de "+ monto + monedaOrigen + " es igual a: " + montoConvertir);
    }
}
