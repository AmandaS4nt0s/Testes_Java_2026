package org.example;

public class Livro {
    private String titulo;
    private String autor;
    private double preco;
    private boolean disponivel;

    public Livro (String titulo, String autor, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
        this.disponivel = true;
    }
    //Testar se o cadastro do livro permite inserir preço zerado ou negativo
    //Testar se o cadastro permite inserir um novo livro com Título e/ou Autor nulo
    //Testar "comprar" um livro que não está cadastrado

    public void cadastrarLivro(String titulo, String autor, double preco) {

        if (preco <= 0) {
            throw new IllegalArgumentException("O preço do livro não pode ser zerado ou negativo.");
        }
        if (titulo == null || autor == null) {
            throw new IllegalArgumentException("O Título e/ou Autor não pode ser vazio.");
        }
    }

    public boolean verificarDisponibilidade(Livro livroBuscado) {

        if (!disponivel) {
            throw new IllegalArgumentException("O livro buscado está indisponível.");
        }
        return false;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }
}