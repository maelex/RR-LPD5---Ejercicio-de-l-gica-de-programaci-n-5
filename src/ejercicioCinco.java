import java.util.*;

/*
Crear un programa en Java que realice lo siguiente:

* Crear un diccionario Español-Inglés, que contenga al menos 20 palabras (con traducción).
* Utilizar un objeto HashMap para almacenar los pares de palabras.
* Escoger al azar 5 palabras en español del minidiccionario.
* Pedir al usuario que teclee la traducción al inglés de cada una de las palabras y comprobará si son correctas.
* Al final debe mostrar por consola cuántas respuestas correctas e incorrectas tiene el usuario.

Al final de tu práctica, tienes que subir el ejercicio a tu repositorio de GitHub.

Colócalo en un repositorio llamado logica-programacion-5.
*/
public class ejercicioCinco {
    public static void main(String[] args) {
        // Declaracion del diccionario como hashMap
        HashMap<String, String> diccionario = new HashMap<>();
        diccionario.put("Oso", "Bear");
        diccionario.put("Calle", "Street");
        diccionario.put("Casa", "Home");
        diccionario.put("Libro", "Book");
        diccionario.put("Dinero", "Money");
        diccionario.put("Perro", "Dog");
        diccionario.put("Mesa", "Table");
        diccionario.put("Lentes", "Glasses");
        diccionario.put("Cielo", "Sky");
        diccionario.put("Celular", "Smartphone");
        diccionario.put("Toro", "Bull");
        diccionario.put("Hielo", "Ice");
        diccionario.put("Caliente", "Hot");
        diccionario.put("Clima", "Whether");
        diccionario.put("Piso", "Flour");
        diccionario.put("Puerta", "Door");
        diccionario.put("Fotografiá", "Picture");
        diccionario.put("Canción", "Song");
        diccionario.put("Rojo", "Red");
        diccionario.put("Contenedor", "Container");

        List<String> palabras = new ArrayList<>(diccionario.keySet());
        Collections.shuffle(palabras);

        // Tomar las primeras 5 palabras de la lista mezclada
        List<String> palabrasSeleccionadas = palabras.subList(0, 5);

        Scanner scanner = new Scanner(System.in);
        int correctas = 0;
        int incorrectas = 0;

        for (String p : palabrasSeleccionadas){
            System.out.print("¿Cuál es la traducción de '" + p + "'? ");
            String respuestaUsuario = scanner.nextLine().trim();

            // Obtener la traducción correcta del diccionario
            String traduccion = diccionario.get(p);

            if (respuestaUsuario.equals(traduccion)) {
                System.out.println("¡Correcto!");
                correctas++; // Incrementa los aciertos
            } else {
                System.out.println("Incorrecto. Tu respuesta fue: '" + respuestaUsuario + "'. La respuesta correcta era: '" + traduccion + "'");
                incorrectas++; // Incrementa los errores
            }
        }
        // Resultado final
        System.out.println("Resultados finales");
        System.out.println("Respuestas correctas: " + correctas);
        System.out.println("Respuestas incorrectas: " + incorrectas);
    }
}
