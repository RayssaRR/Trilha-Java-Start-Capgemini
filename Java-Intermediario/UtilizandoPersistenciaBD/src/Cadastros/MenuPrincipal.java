package Cadastros;

import java.sql.SQLException;

public class MenuPrincipal {

    public static void main(String[] args) {
        Dao dao = new Dao();
        try {
            dao.open();
            dao.criarTabelaPessoa();
            System.out.println("Conexao com o MySQL realizada com sucesso.");
            System.out.println("Banco 'cadastros' e tabela 'pessoa' prontos para uso.");
        } catch (SQLException e) {
            System.err.println("Falha ao preparar o banco de dados: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                dao.close();
            } catch (SQLException e) {
                System.err.println("Nao foi possivel fechar a conexao: " + e.getMessage());
            }
        }
    }
}