import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Uso de las interfaces de java.util.function en los Streams
        List<String> nombres = List.of("Ana", "Pedro", "Juan");

        nombres.stream()
                .filter(n -> n.length() > 3)   // acá usamos un Predicate<String>
                .map(String::toUpperCase)      // acá usamos un Function<String,String>
                .forEach(System.out::println); // acá usamos un Consumer<String>

    }
}
