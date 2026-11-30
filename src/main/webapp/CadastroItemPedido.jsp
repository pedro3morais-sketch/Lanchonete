<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo1.css"/>
    <title>Caixa / Itens do Pedido</title>
    <style>
        .logo-img {
            max-width:250px;
            height: auto;
            border-radius: 30%;
            box-shadow: 0 4px 20px rgba(212, 175, 55, 0.4);
            border: 3px solid #d4af37;
            float: right;
        }
        .caixa-container {
            display: flex;
            align-items: flex-start;
            gap: 15px;
            margin-top: 15px;
            margin-bottom: 20px;
        }
        .caixa-box {
            display: flex;
            flex-direction: column;
        }
        .caixa-box select {
            width: 250px;
            height: 180px;
            font-family: monospace;
            font-size: 14px;
        }
        .caixa-controles {
            display: flex;
            flex-direction: column;
            justify-content: center;
            gap: 8px;
            margin-top: 25px;
        }
        .caixa-controles input[type="number"] {
            width: 60px;
        }
        .msg-box {
            margin-top: 15px;
            padding: 10px;
            border: 1px solid #777;
            width: 400px;
            background-color: #fff;
            color: #333;
        }
    </style>
</head>
<%@include file="menu.jsp" %>
<body>
    <div class="hero-section">
        <img src="${pageContext.request.contextPath}/imagens/logo_lanchonete.png" alt="Logo Lanchonete" class="logo-img"/>
    </div>

    <h1>PEDIDO Nº: ${not empty pedidoForm ? pedidoForm : ''}</h1>
    
    <!-- Seleção do Pedido (Adicionado opcao=carregarPedido) -->
    <form name="formPedido" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItemPedidoControlador">
        <input type="hidden" name="opcao" value="carregarPedido"/>
        <p><label>Cliente / Pedido:</label>
            <select name="pedidoForm" onchange="this.form.submit();">
                <option value="">-- Selecione um Pedido --</option>
                <c:forEach var="Ped" items="${listaPedido}">
                    <option value="${Ped.idPedido}" ${Ped.idPedido eq pedidoForm or Ped.idPedido eq param.pedidoForm ? 'selected' : ''}>
                        Nº ${Ped.idPedido} - ${Ped.dataPedido}
                    </option>
                </c:forEach>
            </select>
        </p>
    </form>

    <!-- Layout Estilo Caixa -->
    <div class="caixa-container">
        
        <!-- Lista de Produtos Disponíveis -->
        <div class="caixa-box">
            <label><strong>Lista de Produtos:</strong></label>
            <select id="selectProdutos" size="8">
                <c:forEach var="Prod" items="${listaProduto}">
                    <option value="${Prod.idProduto}" data-preco="${Prod.precoVenda}">
                        ${Prod.nome} R$: ${Prod.precoVenda}
                    </option>
                </c:forEach>
            </select>
        </div>

        <!-- Controles para Adicionar -->
        <div class="caixa-controles">
            <label>Quant.</label>
            <input type="number" id="inputQuant" value="1" min="1"/>
            <button type="button" onclick="adicionarItem()">Vender</button>
        </div>

        <!-- Lista de Produtos Adicionados/Vendidos -->
        <div class="caixa-box">
            <label><strong>Produtos Vendidos:</strong></label>
            <select id="selectVendidos" size="8">
                <c:forEach var="Itp" items="${listaItemPedido}">
                    <option value="${Itp.idItem}">
                        ${Itp.produto.nome} Qde: ${Itp.quantidade} R$: ${Itp.precoUnitario}
                    </option>
                </c:forEach>
            </select>
        </div>

        <!-- Botão para Remover Item -->
        <div class="caixa-controles">
            <button type="button" onclick="removerItem()">Remover</button>
        </div>
    </div>

    <!-- Ações de Rodapé (Finalizar / Cancelar) -->
    <div style="display: flex; gap: 10px;">
        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItemPedidoControlador">
            <input type="hidden" name="opcao" value="cancelar"/>
            <input type="submit" value="Finalizar"/>
        </form>
        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItemPedidoControlador">
            <input type="hidden" name="opcao" value="cancelar"/>
            <input type="submit" value="Cancelar"/>
        </form>
    </div>

    <!-- Caixa de Mensagem -->
    <c:if test="${not empty mensagem}">
        <div class="msg-box">
            ${mensagem}
        </div>
    </c:if>

    <!-- Scripts de Ação -->
    <script>
        function adicionarItem() {
            var selectPedido = document.querySelector("select[name='pedidoForm']");
            var pedido = selectPedido ? selectPedido.value : "";
            var prodSelect = document.getElementById("selectProdutos");
            var quant = document.getElementById("inputQuant").value;

            if (!pedido || pedido === "" || pedido === "null") {
                alert("Selecione um pedido no campo Cliente / Pedido!");
                return;
            }
            if (prodSelect.selectedIndex === -1) {
                alert("Selecione um produto da lista!");
                return;
            }

            var prodOption = prodSelect.options[prodSelect.selectedIndex];
            var idProduto = prodOption.value;

            var url = "${pageContext.request.contextPath}${URL_BASE}/ItemPedidoControlador?" +
                "opcao=cadastrar" +
                "&pedidoForm=" + encodeURIComponent(pedido) +
                "&produtoForm=" + encodeURIComponent(idProduto) +
                "&quantidadeForm=" + encodeURIComponent(quant);

            window.location.href = url;
        }

        function removerItem() {
            var selectPedido = document.querySelector("select[name='pedidoForm']");
            var pedido = selectPedido ? selectPedido.value : "";
            var vendSelect = document.getElementById("selectVendidos");

            if (vendSelect.selectedIndex === -1) {
                alert("Selecione um item dos Produtos Vendidos para remover!");
                return;
            }

            var idItem = vendSelect.value;

            var url = "${pageContext.request.contextPath}${URL_BASE}/ItemPedidoControlador?" +
                "opcao=executarExcluir" +
                "&idItem=" + encodeURIComponent(idItem) +
                "&pedidoForm=" + encodeURIComponent(pedido);

            window.location.href = url;
        }
    </script>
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