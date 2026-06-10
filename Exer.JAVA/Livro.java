import java.util.Scanner;

public class Livro extends Publicacao {
    private String Autor;

    public Livro () {

    }

    public Livro (String autor, int id, String nome, int ano) {
        super(id, nome, ano);
        this.autor = autor;
    }
    public String getautor (){
        return autor;
    }
    public void setautor (){
        this.autor = autor;
    }

    @Override
    public void emprestar() {
        System.out.println ("O livro foi emprestado com sucesso!")
    }
        @Override
    public void devolver() {
        System.out.println (" O livro foi devolvido com sucesso!")

    }

}