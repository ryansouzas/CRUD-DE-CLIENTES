package com.projeto.CrudClientes.dto;

import com.projeto.CrudClientes.entities.Client;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class ClientDTO {

    private Long id;

    @Size(min = 3, max = 80, message = "Nome precisa ter de 3 a 80 caracteres!")
    @NotBlank(message = "Campo inválido!")
    private String name;

    @Size(min = 11, max = 11, message = "CPF deve ter 11 dígitos!")
    private String cpf;

    @PositiveOrZero(message = "Renda não pode ser negativa!")
    private Double income;

    @PastOrPresent(message = "A data não pode ser futura!")
    private LocalDate birthDate;

    @PositiveOrZero(message = "A quantidade de filhos não pode ser negativa!")
    private Integer children;

    public ClientDTO(){

    }

    public ClientDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.income = income;
        this.birthDate = birthDate;
        this.children = children;
    }

    public ClientDTO(Client entity){
        id = entity.getId();
        name = entity.getName();
        cpf = entity.getCpf();
        income = entity.getIncome();
        birthDate = entity.getBirthDate();
        children = entity.getChildren();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public Double getIncome() {
        return income;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Integer getChildren() {
        return children;
    }
}
