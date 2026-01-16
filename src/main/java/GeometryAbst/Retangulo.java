package GeometryAbst;

public class Retangulo extends Figura {
    private double largura;
    private double comprimento;

    public Retangulo(double x, double y, double largura, double comprimento) {
        super(x, y);
        this.largura = largura;
        this.comprimento = comprimento;
    }

    @Override
    public double area() {
        return largura * comprimento;
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }

    public double getComprimento() {
        return comprimento;
    }

    public void setComprimento(double comprimento) {
        this.comprimento = comprimento;
    }

    @Override
    public String toString() {
        return "Retangulo at position (" + x + ", " + y + ") with largura " + largura + " and comprimento " + comprimento;
    }
}