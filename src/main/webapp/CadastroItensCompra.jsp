<%-- 
    Document   : CadastroItensCompra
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
    <title>Itens de Compra</title>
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
        .painel-compras {
            margin-top: 15px;
        }
        .select-caixa {
            width: 250px;
            height: 150px;
        }
    </style>
</head>
<%@include file="menu.jsp" %>
<body>
    <div class="hero-section">
        <img src="${pageContext.request.contextPath}/imagens/logo_lanchonete.png" alt="Logo Lanchonete" class="logo-img"/>
    </div>

    <h1>COMPRA Nº: ${not empty compraForm ? compraForm : ''}</h1>

    <!-- SELEÇÃO DA COMPRA -->
    <form name="formCarregar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItensCompraControlador">
        <input type="hidden" name="opcao" value="carregarCompra"/>
        <p>
            <label><strong>Fornecedor / Compra:</strong></label>
            <select name="compraForm" onchange="this.form.submit()">
                <option value="">-- Selecione uma Compra --</option>
                <c:forEach var="c" items="${listaCompra}">
                    <option value="${c.idCompra}" ${c.idCompra eq compraForm ? 'selected' : ''}>
                        Compra #${c.idCompra} - ${c.dataCompra}
                    </option>
                </c:forEach>
            </select>
        </p>
    </form>

    <c:if test="${not empty compraForm}">
        <table class="painel-compras" border="0" cellspacing="10">
            <tr>
                <td><strong>Lista de Produtos:</strong></td>
                <td></td>
                <td><strong>Produtos Comprados:</strong></td>
                <td></td>
            </tr>
            <tr>
                <!-- TABELA/LISTA ESQUERDA: PRODUTOS PARA ADICIONAR -->
                <td valign="top">
                    <form name="formAdicionar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItensCompraControlador">
                        <input type="hidden" name="opcao" value="cadastrar"/>
                        <input type="hidden" name="compraForm" value="${compraForm}"/>
                        
                        <select name="produtoForm" size="8" class="select-caixa" required>
                            <c:forEach var="p" items="${listaProduto}">
                                <option value="${p.idProduto}">
                                    ${p.nome} R$: ${p.precoVenda}
                                </option>
                            </c:forEach>
                        </select>
                </td>

                <!-- COLUNA CENTRAL: QUANTIDADE E BOTAO ADICIONAR/COMPRAR -->
                <td valign="middle" align="center">
                        <label><strong>Quant.</strong></label><br/>
                        <input type="number" name="quantidadeForm" value="1" min="1" style="width: 50px;" required/><br/><br/>
                        <input type="submit" value="Comprar"/>
                    </form>
                </td>

                <!-- TABELA/LISTA DIREITA: ITENS JÁ COMPRADOS -->
                <td valign="top">
                    <form name="formRemover" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItensCompraControlador">
                        <input type="hidden" name="opcao" value="executarExcluir"/>
                        <input type="hidden" name="compraForm" value="${compraForm}"/>
                        
                        <select name="idItem" size="8" class="select-caixa" required>
                            <c:forEach var="item" items="${listaItemCompra}">
                                <option value="${item.idItensCompra}">
                                    ${item.produto.nome} (x${item.quantidade}) - R$: ${item.preco * item.quantidade}
                                </option>
                            </c:forEach>
                        </select>
                </td>

                <!-- COLUNA DIREITA: BOTÃO REMOVER -->
                <td valign="middle">
                        <input type="submit" value="Remover"/>
                    </form>
                </td>
            </tr>
        </table>

        <br/>
        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItensCompraControlador">
            <input type="hidden" name="opcao" value="cancelar"/>
            <input type="submit" value="Finalizar"/>
            <input type="submit" value="Cancelar"/>
        </form>
    </c:if>

    <h2>${mensagem}</h2>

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