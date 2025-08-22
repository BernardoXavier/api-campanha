package br.com.domain;

import java.time.LocalDateTime;

public class Problema {

    public Integer status;
    public String mensagem;
    public LocalDateTime hora;

    public Problema(Integer status, LocalDateTime hora, String mensagem) {
        this.status = status;
        this.hora = hora;
        this.mensagem = mensagem;
    }
}