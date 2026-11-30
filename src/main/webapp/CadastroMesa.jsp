<%-- 
    Document   : CadastroCidade
    Created on : 12 de mar de 2026, 14:38:24
    Author     : 12986252621
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo1.css"/>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Mesas</title>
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
        <h1>Mesa</h1>
        
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MesaControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="idMesa" value="${idMesa}"/>
            
            <p><label>Numero:</label> <input type="number" name="numero" required="" value="${numero}" size="40"></p>
            <p><label>Capacidade:</label> <input type="number" name="capacidade" required="" value="${capacidade}" size="15"></p>
            
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right: 3px;"/> 
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MesaControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form> 

        <br>
        <h2>${mensagem}</h2>
        
        <table border="1">
            <c:if test="${not empty listaMesa}">
                <tr>
                    <th>ID</th><th>NUMERO</th><th>CAPACIDADE</th><th>ALTERAR</th><th>EXCLUIR</th>
                </tr>
            </c:if>
            
            <c:forEach var="mesa" items="${listaMesa}">
                <tr>
                    <td>${mesa.idMesa}</td>
                    <td>${mesa.numero}</td>
                    <td>${mesa.capacidade}</td>
                    
                    <td>  
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MesaControlador"> 
                            <input type="hidden" name="opcao" value="enviarAlterar"/>    
                            <input type="hidden" name="idMesa" value="${mesa.idMesa}"/>    
                            <input type="hidden" name="numero" value="${mesa.numero}"/>    
                            <input type="hidden" name="capacidade" value="${mesa.capacidade}"/>        
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    
                    <td>  
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MesaControlador"> 
                            <input type="hidden" name="opcao" value="enviarExcluir"/>    
                            <input type="hidden" name="idMesa" value="${mesa.idMesa}"/>    
                            <input type="hidden" name="numero" value="${mesa.numero}"/>   
                            <input type="hidden" name="capacidade" value="${mesa.capacidade}"/> 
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