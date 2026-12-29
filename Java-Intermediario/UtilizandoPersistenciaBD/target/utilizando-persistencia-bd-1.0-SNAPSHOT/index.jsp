<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="Cadastros.Pessoa" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cadastro de Pessoas</title>
    <style>
        body { margin: 0; font-family: Arial, sans-serif; background: #f4f6f8; color: #1f2937; }
        nav { background: #0f172a; padding: 14px 24px; }
        nav strong { color: white; font-size: 20px; }
        nav a { color: #bfdbfe; margin-left: 20px; text-decoration: none; }
        main { max-width: 900px; margin: 30px auto; padding: 0 20px; }
        .card { background: white; border-radius: 8px; padding: 20px; margin-bottom: 20px; box-shadow: 0 2px 8px rgba(0,0,0,.08); }
        form { display: grid; grid-template-columns: repeat(3, 1fr) auto; gap: 10px; align-items: end; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input { width: 100%; padding: 9px; box-sizing: border-box; }
        button { padding: 10px 14px; border: 0; border-radius: 5px; cursor: pointer; background: #2563eb; color: white; }
        button.secondary { background: #64748b; }
        button.danger { background: #dc2626; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 10px; border-bottom: 1px solid #e5e7eb; text-align: left; }
        th { background: #e5e7eb; }
        .mensagem { padding: 10px; background: #dcfce7; border-left: 4px solid #16a34a; }
        @media (max-width: 700px) { form { grid-template-columns: 1fr; } }
    </style>
</head>
<body>
<nav>
    <strong>Cadastro</strong>
    <a href="pessoas">Pessoas</a>
</nav>
<main>
    <h1>Cadastro de Pessoas</h1>

    <% if (request.getAttribute("mensagem") != null) { %>
        <p class="mensagem"><%= request.getAttribute("mensagem") %></p>
    <% } %>

    <section class="card">
        <h2>Incluir ou alterar pessoa</h2>
        <form action="pessoas" method="post">
            <div>
                <label for="idPessoa">Código</label>
                <input id="idPessoa" name="idPessoa" type="number" required>
            </div>
            <div>
                <label for="nomePessoa">Nome</label>
                <input id="nomePessoa" name="nomePessoa" type="text" required>
            </div>
            <div>
                <label for="email">E-mail</label>
                <input id="email" name="email" type="email" required>
            </div>
            <div>
                <button type="submit" name="acao" value="incluir">Incluir</button>
                <button type="submit" name="acao" value="alterar" class="secondary">Alterar</button>
            </div>
        </form>
    </section>

    <section class="card">
        <h2>Pessoas cadastradas</h2>
        <table>
            <thead>
                <tr><th>Código</th><th>Nome</th><th>E-mail</th><th>Ações</th></tr>
            </thead>
            <tbody>
            <%
                List<Pessoa> pessoas = (List<Pessoa>) request.getAttribute("pessoas");
                if (pessoas != null) {
                    for (Pessoa pessoa : pessoas) {
            %>
                <tr>
                    <td><%= pessoa.getIdPessoa() %></td>
                    <td><%= pessoa.getNomePessoa() %></td>
                    <td><%= pessoa.getEmail() %></td>
                    <td>
                        <form action="pessoas" method="post" style="display:inline">
                            <input type="hidden" name="idPessoa" value="<%= pessoa.getIdPessoa() %>">
                            <button type="submit" name="acao" value="excluir" class="danger"
                                    onclick="return confirm('Excluir esta pessoa?')">Excluir</button>
                        </form>
                    </td>
                </tr>
            <%
                    }
                }
            %>
            </tbody>
        </table>
    </section>
</main>
</body>
</html>
