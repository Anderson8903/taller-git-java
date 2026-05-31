import java.util.Scanner;

public class Sistema {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese usuario: ");
        String usuario = scanner.nextLine();

        System.out.print("Ingrese contrasena: ");
        String contrasena = scanner.nextLine();

        if (!validarUsuario(usuario, contrasena)) {
            System.out.println("Usuario o contrasena incorrectos.");
            scanner.close();
            return;
        }

        System.out.println("Login exitoso.");
        System.out.print("Ingrese un numero: ");
        int numero = scanner.nextInt();

        if (numero % 2 == 0) {
            System.out.println("El numero " + numero + " es par.");
        } else {
            System.out.println("El numero " + numero + " es impar.");
        }

        scanner.close();
    }

    public static boolean validarUsuario(String usuario, String contrasena) {
        String usuarioCorrecto = "admin";
        String contrasenaCorrecta = "1234";

        return usuario.equals(usuarioCorrecto) && contrasena.equals(contrasenaCorrecta);
    }
}
