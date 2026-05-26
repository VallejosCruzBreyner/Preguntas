
package ejercicios;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/**
 *
 * @author BREYNER
 */
public class EjercicioCorreoContraseñaWhile {
    public static void main(String[] args) {
        Scanner Lector=new Scanner(System.in);
        String regexCorreo = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        Pattern pattern = Pattern.compile(regexCorreo);
        
        int intentos = 0;
        boolean accesoConcedido = false;
        
        while (intentos < 5) {
            System.out.print("Ingrese su correo electronico: ");
            String correo = Lector.nextLine();
            System.out.print("Ingrese su clave de acceso: ");
            String clave = Lector.nextLine();
            Matcher matcher = pattern.matcher(correo);
            
            if (matcher.matches() && clave.equals("P@55w0rd")) {
                System.out.println("Bienvenido al sistema");
                accesoConcedido = true;
                break; 
            } else {
                System.out.println("Acceso denegado\n");
                intentos++;
            }
        }
        if (!accesoConcedido) {
            System.out.println("Cuenta suspendida");
        }
        
        Lector.close();
    }
}
