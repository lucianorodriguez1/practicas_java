import java.util.List;

public class Funciones {
    //filtrar palabras con chars > 4
    static List<String> filtrarStringsMayor4Char(List<String> l){
        return l.stream().filter(s ->s.length()>4).toList();
    }
    //
     //convertir todas las palabras a mayusculas
    static List<String> convertirStringsAMayusculas(List<String> l){
        return l.stream().map(s->s.toUpperCase()).toList();
    }

    //convertir a mayusculas las palabras con chars > 4
    static List<String> convertirMayusACharsGrandes(List<String> l){
        return l.stream()
                .filter(s->s.length()>4)
                .map(s->s.toUpperCase())
                .toList();
    }
    //forma para mapear elementos especificos
    /*
    static List<String> convertirMayusACharsGrandes(List<String> l) {
    return l.stream()
     .map(s -> s.length() > 4 ? s.toUpperCase() : s) // Aplica mayúsculas si la longitud > 4, de lo contrario, mantiene la palabra original
     .toList();
}
     */



}
