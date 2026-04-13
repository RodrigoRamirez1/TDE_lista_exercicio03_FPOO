import domain.Bateria;
import domain.Celular;

void main(){
    Bateria bateria = new Bateria(3000,60);
    Celular celular = new Celular("Samsung", "S24+", bateria);

    celular.usar(70);
    celular.carregar();
}
