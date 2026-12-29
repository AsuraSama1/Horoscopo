import java.util.Scanner;
public class Horoscopo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduzca el mes");
        int mes = sc.nextInt();


        switch(mes){

            case 1:
                System.out.println("Introduzca el dia de nacimiento: ");    
                int fechaNacimiento = sc.nextInt(); 
                
                if (fechaNacimiento >= 1 && fechaNacimiento <= 19 ) {
                    System.out.println("Tu horoscopo es Capricornio");
                }else if(fechaNacimiento >= 20 && fechaNacimiento <= 31){
                    System.out.println("Tu horoscopo es Acuario");
                }else{
                   System.out.println("Fecha no valida");
                }
                break;

            default:
                System.out.println("XDXDXDXd");
                break;

        }
        

    }
}