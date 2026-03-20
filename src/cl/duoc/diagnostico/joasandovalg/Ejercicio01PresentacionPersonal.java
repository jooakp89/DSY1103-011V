package cl.duoc.diagnostico.joasandovalg;
public class Ejercicio01PresentacionPersonal {

    public static void main(String[] args) {
         int edad = 21;
         String carrera = "Ing Informatica";
         int semestre = 3;
         String nombre = "Joaquin Sandoval";
         boolean tieneexperiencia = true;

        String experiencia = tieneexperiencia ? "Sí" : "No";

        System.out.println("=== Tarjeta de Presentación ===");
        System.out.println("Nombre    : " + nombre);
        System.out.println("Edad      : " + edad + " años");
        System.out.println("Carrera   : " + carrera);
        System.out.println("Semestre  : " + semestre);
        System.out.println("Experiencia laboral: " + experiencia);
    }
}

/*en este ejercicio me piden crear una "pantalla" de presentacion con datos ya establecidos sin usar scanner

*/