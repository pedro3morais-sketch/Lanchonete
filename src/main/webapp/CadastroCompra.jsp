<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo1.css"/>
    <title>Gerenciamento de Compras e Itens</title>
    <style>
        .container {
            width: 90%;
            margin: 0 auto;
            font-family: Arial, sans-serif;
        }
        .section-box {
            border: 1px solid #ccc;
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 5px;
            background-color: #fdfdfd;
        }
        .caixa-container {
            display: flex;
            align-items: flex-start;
            gap: 15px;
            margin-top: 15px;
        }
        .caixa-box select {
            width: 280px;
            height: 160px;
            font-family: monospace;
            font-size: 13px;
        }
        .caixa-controles {
            display: flex;
            flex-direction: column;
            gap: 8px;
            margin-top: 25px;
        }
        .caixa-controles input[type="number"] {
            width: 60px;
            padding: 4px;
        }
        .msg-box {
            padding: 10px;
            border: 1px solid #d4af37;
            background-color: #fff8e7;
            margin-bottom: 15px;
            font-weight: bold;
            border-radius: 4px;
        }

        .btn-action {
            display: inline-block;
            padding: 6px 12px;
            font-size: 13px;
            font-weight: bold;
            text-decoration: none;
            border-radius: 4px;
            border: none;
            cursor: pointer;
            transition: background-color 0.2s, opacity 0.2s;
            text-align: center;
        }
        .btn-action:hover {
            opacity: 0.85;
        }

        .btn-edit { background-color: #ffc107; color: #212529; margin-right: 4px; }
        .btn-delete { background-color: #dc3545; color: #ffffff; }
        .btn-salvar { background-color: #198754; color: #ffffff; }
        .btn-cancel { background-color: #6c757d; color: #ffffff; }
        .btn-add { background-color: #0d6efd; color: #ffffff; }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
        }
        table, th, td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: left;
        }
        th { background-color: #f2f2f2; }
        .col-acoes { width: 160px; text-align: center; }
    </style>
</head>
<%@include file="menu.jsp" %>
<body>
    <div class="container">
        <h1>Gestão de Compras</h1>

        <c:if test="${not empty mensagem}">
            <div class="msg-box">${mensagem}</div>
        </c:if>

        <!-- SEÇÃO 1: DADOS DA COMPRA (MESTRE) -->
        <div class="section-box">
            <h2>1. Dados da Compra <c:if test="${not empty idCompra}">[ Nº ${idCompra} ]</c:if></h2>
            <form name="formCompra" method="post" action="${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/CompraControlador">
                <input type="hidden" name="idCompra" value="${idCompra}"/>
                <input type="hidden" name="opcao" value="${not empty idCompra && opcao ne 'executarExcluir' ? 'executarAlterar' : (not empty opcao ? opcao : 'cadastrar')}"/>

                <p>
                    <label>Data:</label>
                    <input type="date" name="dataCompraForm" value="${dataCompraForm}" ${opcao eq 'executarExcluir' ? '' : 'required'}/>
                    
                    <label>Fornecedor:</label>
                    <select name="fornecedorCompraForm" ${opcao eq 'executarExcluir' ? '' : 'required'}>
                        <option value="">-- Selecione --</option>
                        <c:forEach var="forn" items="${listaFornecedor}">
                            <option value="${forn.idFornecedor}" ${forn.idFornecedor eq fornecedorCompraForm ? 'selected' : ''}>
                                ${forn.nome}
                            </option>
                        </c:forEach>
                    </select>

                    <label>Funcionário:</label>
                    <select name="funcionarioCompraForm" ${opcao eq 'executarExcluir' ? '' : 'required'}>
                        <option value="">-- Selecione --</option>
                        <c:forEach var="fun" items="${listaFuncionario}">
                            <option value="${fun.idFuncionario}" ${fun.idFuncionario eq funcionarioCompraForm ? 'selected' : ''}>
                                ${fun.nome}
                            </option>
                        </c:forEach>
                    </select>

                    <c:choose>
                        <c:when test="${opcao eq 'executarExcluir'}">
                            <input type="submit" class="btn-action btn-delete" value="Confirmar Exclusão"/>
                        </c:when>
                        <c:when test="${not empty idCompra}">
                            <input type="submit" class="btn-action btn-salvar" value="Finalizar Compra"/>
                        </c:when>
                        <c:otherwise>
                            <input type="submit" class="btn-action btn-salvar" value="Salvar Compra"/>
                        </c:otherwise>
                    </c:choose>

                    <a href="${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/CompraControlador?opcao=cancelar" class="btn-action btn-cancel">
                        Nova / Cancelar
                    </a>
                </p>
            </form>
        </div>

        <!-- SEÇÃO 2: ITENS DA COMPRA (DETALHES DA ENTIDADE ItensCompra) -->
        <c:if test="${not empty idCompra && opcao ne 'executarExcluir'}">
            <div class="section-box">
                <h2>2. Itens da Compra Nº ${idCompra}</h2>
                <div class="caixa-container">
                    
                    <!-- Lista de Produtos Disponíveis -->
                    <div class="caixa-box">
                        <label><strong>Produtos Disponíveis:</strong></label><br/>
                        <select id="selectProdutos" size="8">
                            <c:forEach var="prod" items="${listaProduto}">
                                <option value="${prod.idProduto}">
                                    ${prod.nome}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- Controles de Adição de ItensCompra -->
                    <div class="caixa-controles">
                        <label>Quant.</label>
                        <input type="number" id="inputQuant" value="1" min="1"/>
                        <button type="button" class="btn-action btn-add" onclick="adicionarItem()">Comprar &gt;&gt;</button>
                    </div>

                    <!-- ItensCompra Já Inseridos no Banco -->
                    <div class="caixa-box">
                        <label><strong>Itens na Compra (ItensCompra):</strong></label><br/>
                        <select id="selectAdicionados" size="8">
                            <c:forEach var="itc" items="${listaItensCompra}">
                                <option value="${itc.idItensCompra}">
                                    ${itc.produto.nome} | Qtd: ${itc.quantidade} | R$ ${itc.preco}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="caixa-controles">
                        <button type="button" class="btn-action btn-delete" onclick="removerItem()">Remover Item</button>
                    </div>
                </div>
            </div>
        </c:if>

        <!-- SEÇÃO 3: LISTA DE COMPRAS CADASTRADAS -->
        <div class="section-box">
            <h2>Compras Registradas</h2>
            <table>
                <thead>
                    <tr>
                        <th>Nº</th>
                        <th>Data</th>
                        <th>Fornecedor</th>
                        <th>Funcionário</th>
                        <th class="col-acoes">Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="c" items="${listaCompra}">
                        <tr>
                            <td>${c.idCompra}</td>
                            <td>${c.dataCompra}</td>
                            <td>${c.fornecedor.nome}</td>
                            <td>${c.funcionario.nome}</td>
                            <td class="col-acoes">
                                <a href="${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/CompraControlador?opcao=enviarAlterar&idCompra=${c.idCompra}" 
                                   class="btn-action btn-edit">
                                   Editar
                                </a>
                                <a href="${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/CompraControlador?opcao=enviarExcluir&idCompra=${c.idCompra}" 
   class="btn-action btn-delete">
   Excluir
</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>

    <script>
        function adicionarItem() {
            var prodSelect = document.getElementById("selectProdutos");
            var quant = document.getElementById("inputQuant").value;

            if (prodSelect.selectedIndex === -1) {
                alert("Selecione um produto da lista!");
                return;
            }

            var idProduto = prodSelect.options[prodSelect.selectedIndex].value;
            var url = "${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/CompraControlador?" +
                "opcao=adicionarItem" +
                "&idCompra=${idCompra}" +
                "&produtoForm=" + encodeURIComponent(idProduto) +
                "&quantidadeForm=" + encodeURIComponent(quant);

            window.location.href = url;
        }

        function removerItem() {
            var adicSelect = document.getElementById("selectAdicionados");

            if (adicSelect.selectedIndex === -1) {
                alert("Selecione um item inserido para remover!");
                return;
            }

            var idItensCompra = adicSelect.value;
            var url = "${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/CompraControlador?" +
                "opcao=removerItem" +
                "&idItensCompra=" + encodeURIComponent(idItensCompra) +
                "&idCompra=${idCompra}";

            window.location.href = url;
        }
    </script>
</body>
</html>