package Cadastros;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet("/pessoas")
public class PessoaServlet extends HttpServlet {

    private final PessoaDao pessoaDao = new PessoaDao();

    @Override
    public void init() throws ServletException {
        Dao dao = new Dao();
        try {
            dao.open();
            dao.criarTabelaPessoa();
        } catch (SQLException e) {
            System.err.println("Banco indisponivel na inicializacao: " + e.getMessage());
        } finally {
            try {
                dao.close();
            } catch (SQLException e) {
                System.err.println("Nao foi possivel fechar o banco de dados: " + e.getMessage());
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        listar(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            String acao = request.getParameter("acao");

            if ("incluir".equals(acao)) {
                int id = Integer.parseInt(request.getParameter("idPessoa"));
                pessoaDao.incluirPessoa(new Pessoa(
                        id,
                        request.getParameter("nomePessoa"),
                        request.getParameter("email")));
                request.setAttribute("mensagem", "Pessoa incluida com sucesso.");

            } else if ("alterar".equals(acao)) {
                int id = Integer.parseInt(request.getParameter("idPessoa"));
                Pessoa pessoa = pessoaDao.consultarPessoaIndividual(id);
                if (pessoa == null) {
                    request.setAttribute("mensagem", "Pessoa nao encontrada.");
                } else {
                    pessoa.setNomePessoa(request.getParameter("nomePessoa"));
                    pessoa.setEmail(request.getParameter("email"));
                    pessoaDao.alterarPessoa(pessoa);
                    request.setAttribute("mensagem", "Pessoa alterada com sucesso.");
                }

            } else if ("excluir".equals(acao)) {
                int id = Integer.parseInt(request.getParameter("idPessoa"));
                Pessoa pessoa = pessoaDao.consultarPessoaIndividual(id);
                if (pessoa == null) {
                    request.setAttribute("mensagem", "Pessoa nao encontrada.");
                } else {
                    pessoaDao.excluirPessoa(pessoa);
                    request.setAttribute("mensagem", "Pessoa excluida com sucesso.");
                }
            }

            listar(request, response);
        } catch (NumberFormatException e) {
            request.setAttribute("mensagem", "Informe um codigo numerico valido.");
            listar(request, response);
        } catch (SQLException e) {
            request.setAttribute("mensagem", "Erro ao acessar o banco de dados: " + e.getMessage());
            listar(request, response);
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("pessoas", pessoaDao.ListarPessoas());
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("pessoas", new ArrayList<Pessoa>());
            request.setAttribute("mensagem", "Banco de dados indisponivel: " + e.getMessage());
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }
}
