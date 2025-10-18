package com.guilhermeguedes.tarefas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity @Table(name = "tarefas")
public class Tarefa {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank @Column(nullable = false)
  private String nome;

  @NotNull
  private LocalDate dataEntrega;

  @NotBlank
  private String responsavel;

  @NotNull
  @JsonFormat(pattern = "dd/MM/yyyy")
  private LocalDate dataEntrega;

  // getters/setters
  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }
  public String getNome(){ return nome; }
  public void setNome(String nome){ this.nome = nome; }
  public LocalDate getDataEntrega(){ return dataEntrega; }
  public void setDataEntrega(LocalDate dataEntrega){ this.dataEntrega = dataEntrega; }
  public String getResponsavel(){ return responsavel; }
  public void setResponsavel(String responsavel){ this.responsavel = responsavel; }
}
