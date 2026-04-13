package domain;

public class Computador {

    private String memoriaRam;
    private Processador processador;

    public Computador() {
    }

    public Computador(String memoriaRam, Processador processador) {
        this.memoriaRam = memoriaRam;
        this.processador = processador;
    }

    public String getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(String memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public Processador getProcessador() {
        return processador;
    }

    public void setProcessador(Processador processador) {
        this.processador = processador;
    }

    public void detalhes(String memoriaRam, Processador processador){
        IO.println("Memoria RAM: " + memoriaRam + " - Marca Processador: " + processador.getMarca() +  " - Velocidade Processador: " + processador.getVelocidadeGhz() + " Ghz");
    }

    @Override
    public String toString() {
        return "Computador{" +
                "memoriaRam='" + memoriaRam + '\'' +
                ", processador=" + processador.toString() +
                '}';
    }
}
