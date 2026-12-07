package br.edu.ifsp.academia.dao;

import br.edu.ifsp.academia.model.Aluno;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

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


/** Acesso aos dados dos alunos em um banco SQLite local. */
public class AlunoDAO {
    private static final Path DIRETORIO_BANCO = Paths.get("data");
    private static final String URL = "jdbc:sqlite:data/academia.db";

    public AlunoDAO() throws SQLException {
        criarDiretorio();
        criarTabela();
    }

    private void criarDiretorio() throws SQLException {
        try {
            Files.createDirectories(DIRETORIO_BANCO);
        } catch (IOException e) {
            throw new SQLException("Não foi possível criar o diretório do banco de dados.", e);
        }
    }

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    private void criarTabela() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS alunos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome TEXT NOT NULL,
                    idade INTEGER NOT NULL,
                    peso REAL NOT NULL,
                    altura REAL NOT NULL,
                    objetivo TEXT NOT NULL
                )
                """;
        try (Connection connection = conectar(); Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    public void inserir(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO alunos (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = conectar(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, aluno.getNome());
            statement.setInt(2, aluno.getIdade());
            statement.setFloat(3, aluno.getPeso());
            statement.setFloat(4, aluno.getAltura());
            statement.setString(5, aluno.getObjetivo());
            statement.executeUpdate();
        }
    }
}
