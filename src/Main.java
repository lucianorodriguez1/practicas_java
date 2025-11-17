import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<String> palabras = List.of("Java", "spring", "API", "micro", "java", "REST", "spring");
        List<String> filtrarstrings = Funciones.filtrarStringsMayor4Char(palabras);
        System.out.println("TEST 1");
        System.out.println(filtrarstrings);
        System.out.println("");

        List<String> mayusculastrings = Funciones.convertirStringsAMayusculas(palabras);
        System.out.println("TEST 2");
        System.out.println(mayusculastrings);
        System.out.println("");


        List<String> mayusculasstringsgrandes = Funciones.convertirMayusACharsGrandes(palabras);
        System.out.println("TEST 3");
        System.out.println(mayusculasstringsgrandes);
        System.out.println("");


        List<Alumno> alumnos = List.of(
                new Alumno("Juan", 20, 8.59),
                new Alumno("Ana", 22, 6.0),
                new Alumno("Pedro", 19, 9.1),
                new Alumno("Maria", 21, 7.0)
        );



        List<Integer> numeros = List.of(1, 2, 3, 4, 5, 10, 20, 30, 40, 99);


        List<String> fechas = List.of(
                "2000-01-15",
                "1998-05-03",
                "1989-12-30",
                "2005-07-21",
                "1990-03-10"
        );


        List<String> posiblesNombres = List.of(
                "Juan",
                "",
                "Ana",
                "",
                "Pedro",
                "",
                "  Maria  "
        );

        List<Integer> enteros = new ArrayList<>();

        List<String> nombres = List.of("Juan", null, "Ana", "", "Pedro", null, "  Maria  ");


    }
}