import domain.Autor;
import domain.Livro;

void main(){

    Autor autor = new Autor("Machado de Assis", "brasileiro");
    Livro livro = new Livro("Dom Casmurro", 1899, autor);
    livro.descricao(livro.getTitulo(), autor);
}
