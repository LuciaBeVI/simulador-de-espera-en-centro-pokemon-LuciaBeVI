package main;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {

        String[] nombres = {"Pikachu", "Bulbasaur", "Charmander", "Squirtle", "Jigglypuff", "Meowth"};
        int[] hp = {35, 45, 39, 60, 115, 40};
        int[] velocidad = {90, 45, 65, 43, 20, 90};
        int[] ataque = {55, 49, 52, 48, 45, 35};
        boolean[] paralizado = {false, true, false, false, false, true};
        double[] tiempoEspera = {2.5, 1.0, 3.0, 0.5, 4.0, 2.0};
        String[] ultimaAccion = new String[6];

        // calcular promedio, mínimo y máximo del tiempo de espera
        double promedio = Arrays.stream(tiempoEspera).average().orElse(0);
        double min = Arrays.stream(tiempoEspera).min().orElse(Double.NaN);
        double max = Arrays.stream(tiempoEspera).max().orElse(Double.NaN);

        System.out.println("Tiempo de espera promedio: " + String.format("%.2f", promedio));
        System.out.println("Tiempo de espera mínimo: " + min);
        System.out.println("Tiempo de espera máximo: " + max);

        // qué Pokémon se atiende primero
        // menor tiempo de espera. Si hay empate, mayor velocidad gana
        int primerIndex = IntStream.range(0, tiempoEspera.length)
                .boxed()
                .min(Comparator.comparingDouble((Integer i) -> tiempoEspera[i])
                        .thenComparingInt(i -> -velocidad[i]))
                .orElse(0);

        System.out.println("\nEl Pokémon que se atiende primero es: " + nombres[primerIndex]);

        // acción para cada Pokémon según su estado
        IntStream.range(0, nombres.length)
                .forEach(i -> {
                    if (paralizado[i]) {
                        ultimaAccion[i] = "Quitar parálisis";
                    } else if (hp[i] < 50 && ataque[i] >= 50) {
                        ultimaAccion[i] = "Curar HP urgente";
                    } else if (hp[i] < 50) {
                        ultimaAccion[i] = "Curar HP";
                    } else {
                        ultimaAccion[i] = "Esperar";
                    }
                });

        // mostrar la última acción de cada Pokémon
        System.out.println("\nÚltima acción de cada Pokémon:");
        IntStream.range(0, nombres.length)
                .forEach(i -> System.out.println(nombres[i] + ": " + ultimaAccion[i]));
    }
}


