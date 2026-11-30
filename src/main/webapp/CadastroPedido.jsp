<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo1.css"/>
    <title>Gerenciamento de Pedidos e Itens</title>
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
            width: 250px;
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

        /* BANNER DE BOTÕES DE AÇÃO COM CSS */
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

        .btn-edit {
            background-color: #ffc107;
            color: #212529;
            margin-right: 4px;
        }
        .btn-delete {
            background-color: #dc3545;
            color: #ffffff;
        }
        .btn-salvar {
            background-color: #198754;
            color: #ffffff;
        }
        .btn-cancel {
            background-color: #6c757d;
            color: #ffffff;
        }
        .btn-add {
            background-color: #0d6efd;
            color: #ffffff;
        }

        /* Estilização da Tabela */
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
        th {
            background-color: #f2f2f2;
        }
        .col-acoes {
            width: 160px;
            text-align: center;
        }
    </style>
</head>
<%@include file="menu.jsp" %>
<body>
    <div class="container">
        <h1>Gestão de Pedidos</h1>

        <c:if test="${not empty mensagem}">
            <div class="msg-box">${mensagem}</div>
        </c:if>

        <!-- SEÇÃO 1: DADOS DO PEDIDO (MESTRE) -->
        <div class="section-box">
            <h2>1. Dados do Pedido <c:if test="${not empty idPedido}">[ Nº ${idPedido} ]</c:if></h2>
            <form name="formPedido" method="post" action="${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/PedidoControlador">
                <input type="hidden" name="idPedido" value="${idPedido}"/>
                <input type="hidden" name="opcao" value="${not empty idPedido && opcao ne 'executarExcluir' ? 'executarAlterar' : (not empty opcao ? opcao : 'cadastrar')}"/>

                <p>
                    <label>Data:</label>
                    <input type="date" name="dataPedidoForm" value="${dataPedidoForm}" ${opcao eq 'executarExcluir' ? '' : 'required'}/>
                    
                    <label>Cliente:</label>
                    <select name="clienteForm" ${opcao eq 'executarExcluir' ? '' : 'required'}>
                        <option value="">-- Selecione --</option>
                        <c:forEach var="cli" items="${listaCliente}">
                            <option value="${cli.idCliente}" ${cli.idCliente eq clienteForm ? 'selected' : ''}>
                                ${cli.nome}
                            </option>
                        </c:forEach>
                    </select>

                    <label>Funcionário:</label>
                    <select name="funcionarioForm" ${opcao eq 'executarExcluir' ? '' : 'required'}>
                        <option value="">-- Selecione --</option>
                        <c:forEach var="fun" items="${listaFuncionario}">
                            <option value="${fun.idFuncionario}" ${fun.idFuncionario eq funcionarioForm ? 'selected' : ''}>
                                ${fun.nome}
                            </option>
                        </c:forEach>
                    </select>

                    <label>Pagamento:</label>
                    <input type="text" name="formaPagamentoForm" value="${formaPagamentoForm}" placeholder="Ex: Pix"/>

                    <c:choose>
                        <c:when test="${opcao eq 'executarExcluir'}">
                            <input type="submit" class="btn-action btn-delete" value="Confirmar Exclusão"/>
                        </c:when>
                        <c:when test="${not empty idPedido}">
                            <input type="submit" class="btn-action btn-salvar" value="Finalizar Pedido"/>
                        </c:when>
                        <c:otherwise>
                            <input type="submit" class="btn-action btn-salvar" value="Salvar Pedido"/>
                        </c:otherwise>
                    </c:choose>

                    <a href="${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/PedidoControlador?opcao=cancelar" class="btn-action btn-cancel">
                        Novo / Cancelar
                    </a>
                </p>
            </form>
        </div>

        <!-- SEÇÃO 2: ITENS DO PEDIDO (DETALHES) -->
        <c:if test="${not empty idPedido && opcao ne 'executarExcluir'}">
            <div class="section-box">
                <h2>2. Itens do Pedido Nº ${idPedido}</h2>
                <div class="caixa-container">
                    
                    <!-- Lista de Produtos Disponíveis -->
                    <div class="caixa-box">
                        <label><strong>Produtos Disponíveis:</strong></label><br/>
                        <select id="selectProdutos" size="8">
                            <c:forEach var="prod" items="${listaProduto}">
                                <option value="${prod.idProduto}">
                                    ${prod.nome} - R$ ${prod.precoVenda}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- Controles de Adição -->
                    <div class="caixa-controles">
                        <label>Quant.</label>
                        <input type="number" id="inputQuant" value="1" min="1"/>
                        <button type="button" class="btn-action btn-add" onclick="adicionarItem()">Vender &gt;&gt;</button>
                    </div>

                    <!-- Produtos Inseridos no Pedido -->
                    <div class="caixa-box">
                        <label><strong>Itens no Pedido:</strong></label><br/>
                        <select id="selectVendidos" size="8">
                            <c:forEach var="itp" items="${listaItemPedido}">
                                <option value="${itp.idItem}">
                                    ${itp.produto.nome} | Qtd: ${itp.quantidade} | R$ ${itp.precoUnitario}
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

        <!-- SEÇÃO 3: LISTA DE PEDIDOS CADASTRADOS -->
        <div class="section-box">
            <h2>Pedidos Registrados</h2>
            <table>
                <thead>
                    <tr>
                        <th>Nº</th>
                        <th>Data</th>
                        <th>Cliente</th>
                        <th>Funcionário</th>
                        <th>Forma Pagamento</th>
                        <th class="col-acoes">Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${listaPedido}">
                        <tr>
                            <td>${p.idPedido}</td>
                            <td>${p.dataPedido}</td>
                            <td>${p.cliente.nome}</td>
                            <td>${p.funcionario.nome}</td>
                            <td>${p.formaPagamento}</td>
                            <td class="col-acoes">
                                <a href="${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/PedidoControlador?opcao=enviarAlterar&idPedido=${p.idPedido}&dataPedidoForm=${fn:substring(p.dataPedido, 0, 10)}&formaPagamentoForm=${p.formaPagamento}&clienteForm=${p.cliente.idCliente}&funcionarioForm=${p.funcionario.idFuncionario}" 
                                   class="btn-action btn-edit">
                                   Editar
                                </a>
                                <a href="${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/PedidoControlador?opcao=enviarExcluir&idPedido=${p.idPedido}&dataPedidoForm=${fn:substring(p.dataPedido, 0, 10)}&formaPagamentoForm=${p.formaPagamento}&clienteForm=${p.cliente.idCliente}&funcionarioForm=${p.funcionario.idFuncionario}" 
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
            var url = "${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/PedidoControlador?" +
                "opcao=adicionarItem" +
                "&idPedido=${idPedido}" +
                "&produtoForm=" + encodeURIComponent(idProduto) +
                "&quantidadeForm=" + encodeURIComponent(quant);

            window.location.href = url;
        }

        function removerItem() {
            var vendSelect = document.getElementById("selectVendidos");

            if (vendSelect.selectedIndex === -1) {
                alert("Selecione um item inserido para remover!");
                return;
            }

            var idItem = vendSelect.value;
            var url = "${pageContext.request.contextPath}/br/edu/ifsuldeminas/pedro/controlador/PedidoControlador?" +
                "opcao=removerItem" +
                "&idItem=" + encodeURIComponent(idItem) +
                "&idPedido=${idPedido}";

            window.location.href = url;
        }
    </script>
</body>
</html>