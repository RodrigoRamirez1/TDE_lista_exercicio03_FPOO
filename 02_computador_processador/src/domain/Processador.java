package domain;

public class Processador {

    private String marca;
    private Double velocidadeGhz;

    public Processador() {
    }

    public Processador(String marca, Double velocidadeGhz) {
        this.marca = marca;
        this.velocidadeGhz = velocidadeGhz;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Double getVelocidadeGhz() {
        return velocidadeGhz;
    }

    public void setVelocidadeGhz(Double velocidadeGhz) {
        this.velocidadeGhz = velocidadeGhz;
    }

    @Override
    public String toString() {
        return "Processador{" +
                "marca='" + marca + '\'' +
                ", velocidadeGhz=" + velocidadeGhz +
                '}';
    }
}
