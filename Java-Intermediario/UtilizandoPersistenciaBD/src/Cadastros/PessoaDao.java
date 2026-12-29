package Cadastros;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PessoaDao extends Dao {

    public void incluirPessoa(Pessoa p) throws SQLException {
        open();
        try (PreparedStatement stmt = con.prepareStatement(
                "insert into pessoa (idPessoa, nomePessoa, email) values (?, ?, ?)")) {
            stmt.setInt(1, p.getIdPessoa());
            stmt.setString(2, p.getNomePessoa());
            stmt.setString(3, p.getEmail());
            stmt.executeUpdate();
        } finally {
            close();
        }
    }

    public void alterarPessoa(Pessoa p) throws SQLException {
        open();
        try (PreparedStatement stmt = con.prepareStatement(
                "update pessoa set nomePessoa = ?, email = ? where idPessoa = ?")) {
            stmt.setString(1, p.getNomePessoa());
            stmt.setString(2, p.getEmail());
            stmt.setInt(3, p.getIdPessoa());
            stmt.executeUpdate();
        } finally {
            close();
        }
    }

    public void excluirPessoa(Pessoa p) throws SQLException {
        if (p == null) {
            throw new SQLException("Pessoa nao encontrada.");
        }
        open();
        try (PreparedStatement stmt = con.prepareStatement(
                "delete from pessoa where idPessoa = ?")) {
            stmt.setInt(1, p.getIdPessoa());
            stmt.executeUpdate();
        } finally {
            close();
        }
    }

    public Pessoa consultarPessoaIndividual(int cod) throws SQLException {
        open();
        try (PreparedStatement stmt = con.prepareStatement(
                "select idPessoa, nomePessoa, email from pessoa where idPessoa = ?")) {
            stmt.setInt(1, cod);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Pessoa(
                            rs.getInt("idPessoa"),
                            rs.getString("nomePessoa"),
                            rs.getString("email"));
                }
                return null;
            }
        } finally {
            close();
        }
    }

    public List<Pessoa> ListarPessoas() throws SQLException {
        open();
        List<Pessoa> listaPessoas = new ArrayList<>();
        try (PreparedStatement stmt = con.prepareStatement(
                "select idPessoa, nomePessoa, email from pessoa");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                listaPessoas.add(new Pessoa(
                        rs.getInt("idPessoa"),
                        rs.getString("nomePessoa"),
                        rs.getString("email")));
            }
        } finally {
            close();
        }
        return listaPessoas;
    }
}