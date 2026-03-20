package cl.duoc.diagnostico.joasandovalg;

public class Ejercicio02MayorDeEdad {

    public static void main(String[] args) {
        int edad = 15;
        String nombre = "juanito perez";

        if (edad >= 18) {
            System.out.println("Bienvenido/a," + nombre + "\n" +
                    "Puedes completar el trámite de forma autónoma.");
        } else {
            System.out.println("Hola," + nombre + "\n" +
                    "Eres menorete, Debes asistir con tu tutor legal para completar este trámite.\n" +
                    "Tu edad registrada: 15 años.");
        }
    }
}

/* En este ejercicio me solicitaron un programa que indica si eres mayor o menor de edad
para completar un tramite de manera autonoma, usamos if para evaluar la edad mayor o igual a 18

 */