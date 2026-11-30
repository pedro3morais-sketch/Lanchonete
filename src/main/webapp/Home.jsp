 <%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Lanchonete do Dev - Painel Principal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo1.css"/>
    <style>
        .hero-section {
            background: linear-gradient(135deg, #121214 0%, #1a1a24 100%);
            color: #ffffff;
            padding: 40px 20px;
            text-align: center;
            border-bottom: 5px solid #d4af37;
        }
        .logo-img {
            max-width: 160px;
            height: auto;
            border-radius: 50%;
            box-shadow: 0 4px 20px rgba(212, 175, 55, 0.4);
            border: 3px solid #d4af37;
        }
        .hero-title {
            font-size: 30pt;
            color: #d4af37;
            margin: 10px 0 5px 0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        
        .dashboard-container {
            max-width: 1200px;
            margin: 40px auto;
            padding: 0 20px;
            text-align: center;
        }
        .dashboard-title {
            font-size: 22pt;
            color: #1a1a24;
            margin-bottom: 30px;
        }
        .dashboard-title::after {
            content: '';
            display: block;
            width: 80px;
            height: 3px;
            background-color: #d4af37;
            margin: 10px auto 0 auto;
        }

        .grid-container {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            gap: 20px;
            margin-bottom: 40px;
        }
        .menu-card {
            flex: 1 1 calc(25% - 20px);
            min-width: 250px;
            max-width: 280px;
            padding: 20px;
            background: #ffffff;
            border-radius: 12px;
            box-shadow: 0 6px 15px rgba(0,0,0,0.06);
            border: 1px solid #eef0f2;
            text-align: center;
            box-sizing: border-box;
            transition: all 0.3s ease;
        }
        .menu-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 20px rgba(212, 175, 55, 0.2);
            border-color: #d4af37;
        }
        
        .card-icon {
            font-size: 30pt;
            margin-bottom: 10px;
        }
        .menu-card h3 {
            margin: 10px 0 5px 0;
            font-size: 14pt;
            color: #121214;
        }
        .menu-card p {
            margin: 0 0 15px 0;
            font-size: 10pt;
            color: #666666;
            min-height: 32px;
        }
        .card-btn {
            display: inline-block;
            background-color: #1a1a24;
            color: #ffffff;
            padding: 10px 15px;
            font-size: 10.5pt;
            font-weight: bold;
            text-decoration: none;
            border-radius: 6px;
            width: 85%;
            transition: background 0.2s, color 0.2s;
        }
        .card-btn:hover {
            background-color: #d4af37;
            color: #121214;
        }
        .welcome-box {
            background-color: #fdfbf7;
            border-left: 5px solid #d4af37;
            padding: 20px;
            margin: 0 auto 30px auto;
            max-width: 1100px;
            border-radius: 0 10px 10px 0;
            text-align: left;
        }
    </style>
</head>
<body>

    <%@include file="menu.jsp" %>

    <div class="hero-section">
        <img src="${pageContext.request.contextPath}/imagens/logo_lanchonete.png" alt="Logo Lanchonete" class="logo-img"/>
        <h1 class="hero-title">Lanchonete do Bom</h1>
    </div>

    <div class="dashboard-container">
        
        <div class="welcome-box">
            <p style="margin: 0; color: #444444;">Selecione abaixo uma opção para realizar consultas, alterações ou inclusões.</p>
        </div>

        <h2 class="dashboard-title">Opções</h2>
        
<div class="grid-container">
            
            <div class="menu-card">
                <div class="card-icon">👥</div>
                <h3>Clientes</h3>
                <p>Cadastro de consumidores do estabelecimento</p>
                <a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar" class="card-btn">Abrir Clientes</a>
            </div>
            
            <div class="menu-card">
                <div class="card-icon">👔</div>
                <h3>Funcionários</h3>
                <p>Gerenciamento da equipe interna</p>
                <a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar" class="card-btn">Abrir Equipe</a>
            </div>
            
            <div class="menu-card">
                <div class="card-icon">📦</div>
                <h3>Fornecedores</h3>
                <p>Gerenciamento de parceiros de suprimentos</p>
                <a href="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador?opcao=cancelar" class="card-btn">Abrir Fornecedores</a>
            </div>

            <div class="menu-card">
                <div class="card-icon">🗂️</div>
                <h3>Categorias</h3>
                <p>Classificação dos itens do cardápio</p>
                <a href="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador?opcao=cancelar" class="card-btn">Abrir Categorias</a>
            </div>

            <div class="menu-card">
                <div class="card-icon">🍔</div>
                <h3>Produtos</h3>
                <p>Cardápio, preços e estoque de produtos</p>
                <a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador?opcao=cancelar" class="card-btn">Abrir Produtos</a>
            </div>

            <div class="menu-card">
                <div class="card-icon">🪑</div>
                <h3>Mesas</h3>
                <p>Controle de mesas do salão</p>
                <a href="${pageContext.request.contextPath}${URL_BASE}/MesaControlador?opcao=cancelar" class="card-btn">Abrir Mesas</a>
            </div>

            <div class="menu-card">
                <div class="card-icon">📝</div>
                <h3>Pedidos</h3>
                <p>Abertura de comandas e vendas</p>
                <a href="${pageContext.request.contextPath}${URL_BASE}/PedidoControlador?opcao=cancelar" class="card-btn">Abrir Pedidos</a>
            </div>

            <div class="menu-card">
                <div class="card-icon">🍟</div>
                <h3>Itens do Pedido</h3>
                <p>Vínculo de produtos aos pedidos ativos</p>
                <a href="${pageContext.request.contextPath}${URL_BASE}/ItemPedidoControlador?opcao=cancelar" class="card-btn">Abrir ItensPedido</a>
            </div>

            <div class="menu-card">
                <div class="card-icon">🛒</div>
                <h3>Compras</h3>
                <p>Ordens de compra enviadas a fornecedores</p>
                <a href="${pageContext.request.contextPath}${URL_BASE}/CompraControlador?opcao=cancelar" class="card-btn">Abrir Compras</a>
            </div>

            <div class="menu-card">
                <div class="card-icon">📥</div>
                <h3>Itens da Compra</h3>
                <p>Produtos vinculados às notas de compra</p>
                <a href="${pageContext.request.contextPath}${URL_BASE}/ItensCompraControlador?opcao=cancelar" class="card-btn">Abrir ItensCompra</a>
            </div>
            
        </div>
    </div>

    <footer>
        <div class="footer-container">
            <div class="footer-col">
                <h3>Lanchonete do Bom</h3>
                <p>O melhor hambúrguer artesanal da região, feito com ingredientes selecionados e muito código!</p>
            </div>
            <div class="footer-col">
                <h3>📍 Onde Estamos</h3>
                <p>Rua das Batatas Fritas, 123</p>
                <p>Bairro Gourmet - São Paulo/SP</p>
                <p>📞 (11) 98765-4321</p>
            </div>
            <div class="footer-col">
                <h3>🕒 Horários</h3>
                <p>Segunda a Sexta: 18h às 23h</p>
                <p>Sábados e Domingos: 18h às 01h</p>
            </div>
        </div>
        <div class="footer-bottom">
            &copy; 2026 Lanchonete do Dev - Todos os direitos reservados.
        </div>
    </footer>

</body>
</html>