package GeometryAbst;

public class MainFiguras {
    public static void main(String[] args) {
        Figura[] figuras = new Figura[150];

        int contador = 0;

        System.out.println("Criando 50 círculos...");
        for (int i = 1; i <= 50; i++) {
            figuras[contador] = new Circulo(0, 0, i);
            contador++;
        }

        System.out.println("Criando 50 retângulos...");
        for (int i = 1; i <= 50; i++) {
            figuras[contador] = new Retangulo(0, 0, i, i);
            contador++;
        }

        System.out.println("Criando 50 triângulos...");
        for (int i = 1; i <= 50; i++) {
            figuras[contador] = new Triangulo(0, 0, i, i, i);
            contador++;
        }

        double somaAreas = 0.0;
        for (Figura figura : figuras) {
            somaAreas += figura.area();
        }

        System.out.println("\n===== Resultado =====");
        System.out.println("Número total de figuras: " + figuras.length);
        System.out.println("Soma das áreas de todas as figuras: " + String.format("%.2f", somaAreas));

        double somaCirculos = 0.0;
        double somaRetangulos = 0.0;
        double somaTriangulos = 0.0;

        for (int i = 0; i < 50; i++) {
            somaCirculos += figuras[i].area();
        }

        for (int i = 50; i < 100; i++) {
            somaRetangulos += figuras[i].area();
        }

        for (int i = 100; i < 150; i++) {
            somaTriangulos += figuras[i].area();
        }

        System.out.println("\nSoma das áreas por tipo:");
        System.out.println("Círculos: " + String.format("%.2f", somaCirculos));
        System.out.println("Retângulos: " + String.format("%.2f", somaRetangulos));
        System.out.println("Triângulos: " + String.format("%.2f", somaTriangulos));

        System.out.println("\nVerificação: " + String.format("%.2f", (somaCirculos + somaRetangulos + somaTriangulos)));
    }
}
