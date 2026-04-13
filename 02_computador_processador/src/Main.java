import domain.Computador;
import domain.Processador;

void main(){
    Processador processador = new Processador ("AMD", 5.7);
    Computador computador = new Computador("DDR4", processador);
    computador.detalhes(computador.getMemoriaRam(), processador);
}
