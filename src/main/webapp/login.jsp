<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - Lanchonete do Bom</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo1.css"/>
</head>
<body>
    <div style="max-width: 420px; margin: 60px auto; background: #fff; padding: 30px; border-radius: 12px; box-shadow: 0 6px 15px rgba(0,0,0,0.1);">
        <h2>Acesso ao Sistema</h2>
        <p style="color: #e63946; font-weight: bold;">${mensagem}</p>

        <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
            <input type="hidden" name="opcao" value="logar"/>
            <p><label>Usuário:</label><br><input type="text" name="nomeusuario" required style="width: 100%; padding: 8px;"/></p>
            <p><label>Senha:</label><br><input type="password" name="senha" required style="width: 100%; padding: 8px;"/></p>
            <button type="submit" style="width: 100%; padding: 10px; background: #1a1a24; color: #fff; border: none; border-radius: 6px; cursor: pointer;">Entrar</button>
        </form>

        <hr style="margin: 25px 0;"/>

        <h3>Novo Cadastro</h3>
        <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
            <input type="hidden" name="opcao" value="cadastrar"/>
            <p><label>Usuário:</label><br><input type="text" name="nomeusuario" required style="width: 100%; padding: 8px;"/></p>
            <p><label>E-mail:</label><br><input type="email" name="email" required style="width: 100%; padding: 8px;"/></p>
            <p><label>Senha:</label><br><input type="password" name="senha" required style="width: 100%; padding: 8px;"/></p>
            <button type="submit" style="width: 100%; padding: 10px; background: #d4af37; color: #121214; font-weight: bold; border: none; border-radius: 6px; cursor: pointer;">Criar Conta</button>
        </form>
    </div>
</body>
</html>