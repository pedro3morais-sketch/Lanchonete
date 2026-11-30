<%-- 
    Document   : CadastroProduto
    Created on : 1 de jul. de 2026, 14:26:36
    Author     : lucia
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo1.css"/>
        <title>Cadastro de Produtos</title>
            <style>
        .logo-img {
            max-width:300px;
            height: auto;
            border-radius: 30%;
            box-shadow: 0 4px 20px rgba(212, 175, 55, 0.4);
            border: 3px solid #d4af37;
            float: right;
            width: 300px;
        }
        .hero-section {
            padding-top: 10px;
            padding-right: 10px;
        }
    </style>
    </head>
    <%@include file="menu.jsp" %>
    <body>
            <div class="hero-section">
        <img src="${pageContext.request.contextPath}/imagens/logo_lanchonete.png" alt="Logo Lanchonete" class="logo-img"/>
    </div>
        <h1>Produto</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="idProduto" value="${idProduto}"/>
            
            <p><label>Nome:</label> <input type="text" name="nomeProduto" value="${nomeProduto}" size="40" required/></p>
            <p><label>Preço de Venda:</label> <input type="text" name="precoVendaProduto" value="${precoVendaProduto}" size="40" required/></p>
            <p><label>Quantidade Estoque:</label> <input type="text" name="quantidadeEstoqueProduto" value="${quantidadeEstoqueProduto}" size="40" required/></p>
            
            <p><label>Categoria</label>
                <select name="categoriaProduto">
                    <c:forEach var="Categoria" items="${listaCategoria}">
                        <c:choose>
                            <c:when test="${Categoria.idCategoria eq categoriaProduto}">
                                <option selected value="${Categoria.idCategoria}">${Categoria.nome}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Categoria.idCategoria}">${Categoria.nome}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
        
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>
        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaProduto}">
                <tr>
                    <th>Código</th><th>Nome</th><th>Preço Venda</th><th>Qtd Estoque</th><th>Categoria</th><th>Alterar</th><th>Excluir</th>
                </tr>
            </c:if>

            <c:forEach var="Produto" items="${listaProduto}">
                <tr>
                    <td>${Produto.idProduto}</td>
                    <td>${Produto.nome}</td>
                    <td>${Produto.precoVenda}</td>
                    <td>${Produto.quantidadeEstoque}</td>
                    <td>${Produto.categoria.idCategoria}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="idProduto" value="${Produto.idProduto}"/>
                            <input type="hidden" name="nomeProduto" value="${Produto.nome}"/>
                            <input type="hidden" name="precoVendaProduto" value="${Produto.precoVenda}"/>
                            <input type="hidden" name="quantidadeEstoqueProduto" value="${Produto.quantidadeEstoque}"/>
                            <input type="hidden" name="categoriaProduto" value="${Produto.categoria.idCategoria}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="idProduto" value="${Produto.idProduto}"/>
                            <input type="hidden" name="nomeProduto" value="${Produto.nome}"/>
                            <input type="hidden" name="precoVendaProduto" value="${Produto.precoVenda}"/>
                            <input type="hidden" name="quantidadeEstoqueProduto" value="${Produto.quantidadeEstoque}"/>
                            <input type="hidden" name="categoriaProduto" value="${Produto.categoria.idCategoria}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>

    </body>
        <footer>
    <div class="footer-container">
        <div class="footer-col">
            <h3>🍔 Lanchonete do Bom</h3>
            <p>O melhor hambúrguer artesanal da região, feito com ingredientes selecionados e muito código!</p>
        </div>

        <div class="footer-col">
            <h3>📍 Onde Estamos</h3>
            <p>Rua das Batatas Fritas, 123</p>
            <p>Bairro Gourmet - São Paulo/SP</p>
            <p>📞 (11) 98765-4321</p>
        </div>

        <div class="footer-col">
            <h3>⏰ Horários</h3>
            <p>Segunda a Sexta: 18h às 23h</p>
            <p>Sábados e Domingos: 18h às 01h</p>
        </div>
    </div>

    <div class="footer-bottom">
        &copy; 2026 Lanchonete do Dev - Todos os direitos reservados.
    </div>
</footer>
</html>