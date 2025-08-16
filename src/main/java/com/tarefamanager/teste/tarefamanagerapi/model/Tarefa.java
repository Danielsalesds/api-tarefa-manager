package com.tarefamanager.teste.tarefamanagerapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Tarefa {

    @Id
    private String id;

    private boolean ativo;
    private Long numero;
    private String titulo;
    private String descricao;
    private String responsavel;
    private String prioridade;
    private String deadline;
    private boolean isDeleted;
    private boolean isConcluido;




    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
    public Long getNumero() {
        return numero;
    }

    public void setNumero(Long numero) {
        this.numero = numero;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        this.isDeleted = deleted;
    }

    public boolean isConcluido() {
        return isConcluido;
    }

    public void setConcluido(boolean concluido) {
        this.isConcluido = concluido;
    }

    @Override
    public String toString() {
        return "Tarefa{" +
                "id='" + id + '\'' +
                ", numero=" + numero +
                ", titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", responsavel='" + responsavel + '\'' +
                ", prioridade='" + prioridade + '\'' +
                ", deadline='" + deadline + '\'' +
                ", isDeleted=" + isDeleted +
                ", isConcluido=" + isConcluido +
                ", ativo=" + ativo +
                '}';
    }
}
