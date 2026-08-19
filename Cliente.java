package org.example;

public class Cliente {

    private String nome;
    private String email;
    private boolean ativo;

    public Cliente(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.ativo = true;
    }

    public Cliente() {

    }

    public void desativar(){

        if(!ativo){
            throw new IllegalStateException("O cliente não está ativo.");

        }
        ativo = false;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public boolean isAtivo() {
        return ativo;
    }
}
