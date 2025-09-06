package Livraria;

import java.util.Scanner;

public class Livro {

// propriedade ou atributos
    String titulo;
    String autor;
    String categoria;
    int qtddepagina;
    int isbn;
    double preco;

    //MÉTODO CONSTRUTOR
    // Obs : no metodo construtor não se coloca o tipo da variavel "void, int, etc..
    public  Livro(){

        Scanner teclado = new Scanner(System.in);

        System.out.println("Escreva o nome do livro :");
        this.titulo = teclado.nextLine();

        System.out.println("Escreva o autor do livro :");
        this.autor = teclado.nextLine();

        System.out.println("Escreva o numero de paginas do livro :");
        this.qtddepagina = teclado.nextInt();

        System.out.println("Escreva o valor do livro :");
        this.preco = teclado.nextDouble();

        System.out.println("Escreva o isbn do livro :");
        this.isbn = teclado.nextInt();
        teclado.nextLine();

        System.out.println("Escreva categoria do livro :");
        this.categoria = teclado.nextLine();
    }

    //MÉTODOS OU OPERAÇÕES

    public void abriLivro(){
        System.out.println("Livro aberto !!!");
    }

    public void lerLivro(){
        System.out.println("Livro lido !!!");
    }

    public void fecharLivro(){
        System.out.println("Livro fechado !!!");
    }

    public void venderLivro(){
        System.out.println("Livro vendido !!!");
    }
}
