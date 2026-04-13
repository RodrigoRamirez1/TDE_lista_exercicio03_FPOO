import domain.Diretor;
import domain.Escola;

void main(){
    Diretor diretor = new Diretor("Fulano da Silva", 20);
    Escola escola = new Escola("EEB Silva e Silva", "São Paulo/SP", diretor);
    escola.apresentarEscola(escola, diretor);
}
