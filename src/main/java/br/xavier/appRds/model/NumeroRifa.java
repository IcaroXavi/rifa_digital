package br.xavier.appRds.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class NumeroRifa {

    @Id
    private Integer numero; // O número da rifa, de 1 a 100
    private String nomeUsuario; // Nome do usuário que selecionou

    // Getters e Setters
    public Integer getNumero() {
        return numero;
    }
    public void setNumero(Integer numero) {
        this.numero = numero;
    }
    public String getNomeUsuario() {
        return nomeUsuario;
    }
    public void setNomeUsuario(String nome) {
        this.nomeUsuario = nome;
    }
}