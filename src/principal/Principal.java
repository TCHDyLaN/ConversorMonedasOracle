package principal;
import calculos.ConvertidorMoneda;
import modelos.MenuConversor;
import calculos.VerificacionMoneda;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);

        MenuConversor pantalla = new MenuConversor();
        VerificacionMoneda consultaMoneda = new VerificacionMoneda();
        int opcion = 0;

        while(opcion != 7){
            pantalla.mostrarMenu();


            if(!lectura.hasNextInt()){
                System.out.println("Ingrese una opcion valida");
                lectura.next();
                continue;
            }



            opcion = lectura.nextInt();
            lectura.nextLine();

            if(opcion == 7){
                System.out.println("Gracias y vuelva pronto :)");
            }


            switch (opcion){
                case 1:
                    ConvertidorMoneda.convertir("USD","ARS", consultaMoneda, lectura);

                    break;

                case 2:
                    ConvertidorMoneda.convertir("ARS","USD", consultaMoneda, lectura);

                    break;
                case 3:
                    ConvertidorMoneda.convertir("USD","BRL", consultaMoneda, lectura);

                    break;

                case 4:
                    ConvertidorMoneda.convertir("USD","COP", consultaMoneda, lectura);

                    break;

                case 5:
                    ConvertidorMoneda.convertir("USD","ARS", consultaMoneda, lectura);

                    break;

                case 6:
                    ConvertidorMoneda.convertir("COP","USD", consultaMoneda, lectura);
                    break;


            }
        }

    }
}