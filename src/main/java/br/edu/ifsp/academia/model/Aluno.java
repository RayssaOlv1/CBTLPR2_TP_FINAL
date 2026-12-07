package br.edu.ifsp.academia.model;

/*
Dupla: João Victor Lima Venceslau - Rayssa Silva de Oliveira

Crie uma tela para cadastro de aluno de academia com os seguintes requisitos,
os seguintes campos são obrigatórios:
1. Nome (String)
2. Idade (int)
3. Peso (float)
4. Altura (float)
5. Objetivo (String)
A tela deve conter os seguintes botões:
1. Incluir (registra no banco de dados, sem consistência)
2. Limpar
3. Apresenta Dados
4. Sair
**/


/** Representa os dados de um aluno da academia. */
public class Aluno {
    private String nome;
    private int idade;
    private float peso;
    private float altura;
    private String objetivo;

    public Aluno() {
    }

    public Aluno(String nome, int idade, float peso, float altura, String objetivo) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
        this.objetivo = objetivo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }
}
