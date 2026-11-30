<%-- 
    Document   : CadastroFornecedor
    Created on : 2026
    Author     : 12986252621
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo1.css"/>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Fornecedores</title>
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
    </style>
    </head>
    <%@include file="menu.jsp" %>
    <body>
            <div class="hero-section">
        <img src="${pageContext.request.contextPath}/imagens/logo_lanchonete.png" alt="Logo Lanchonete" class="logo-img"/>
    </div>
        <h1>Fornecedor</h1>
        
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="idFornecedor" value="${idFornecedor}"/>
            
            <p><label>Nome:</label> <input type="text" required="" name="nome" value="${nome}" size="40"></p>
            <p><label>Contato:</label> <input type="number" required="" name="contato" value="${contato}" size="20"></p>
            <p><label>CNPJ:</label> <input type="number" required="" name="cnpj" value="${cnpj}" size="20"></p>
            <p><label>Endereço:</label> <input type="text" required="" name="endereco" value="${endereco}" size="50"></p>
            
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right: 3px;"/> 
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form> 

        <br>
        <h2>${mensagem}</h2>
        
        <table border="1">
            <c:if test="${not empty listaFornecedor}">
                <tr>
                    <th>ID</th>
                    <th>NOME</th>
                    <th>CONTATO</th>
                    <th>CNPJ</th>
                    <th>ENDEREÇO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
            
            <c:forEach var="fornecedor" items="${listaFornecedor}">
                <tr>
                    <td>${fornecedor.idFornecedor}</td>
                    <td>${fornecedor.nome}</td>
                    <td>${fornecedor.contato}</td>
                    <td>${fornecedor.cnpj}</td>
                    <td>${fornecedor.endereco}</td>
                    
                    <td>  
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador"> 
                            <input type="hidden" name="opcao" value="enviarAlterar"/>    
                            <input type="hidden" name="idFornecedor" value="${fornecedor.idFornecedor}"/>    
                            <input type="hidden" name="nome" value="${fornecedor.nome}"/>    
                            <input type="hidden" name="contato" value="${fornecedor.contato}"/>    
                            <input type="hidden" name="cnpj" value="${fornecedor.cnpj}"/>    
                            <input type="hidden" name="endereco" value="${fornecedor.endereco}"/>     
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    
                    <td>  
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador"> 
                            <input type="hidden" name="opcao" value="enviarExcluir"/>    
                            <input type="hidden" name="idFornecedor" value="${fornecedor.idFornecedor}"/>    
                            <input type="hidden" name="nome" value="${fornecedor.nome}"/>  
                            <input type="hidden" name="contato" value="${fornecedor.contato}"/>    
                            <input type="hidden" name="cnpj" value="${fornecedor.cnpj}"/>    
                            <input type="hidden" name="endereco" value="${fornecedor.endereco}"/> 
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