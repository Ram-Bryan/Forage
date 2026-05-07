<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Accueil</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .actions { margin-top: 24px; }
        .btn {
            display: inline-block;
            padding: 10px 16px;
            margin-right: 12px;
            background: #2d6cdf;
            color: #fff;
            text-decoration: none;
            border-radius: 6px;
        }
        .btn.secondary { background: #2f9e44; }
    </style>
</head>
<body>
    <h1>Accueil</h1>
    <p>Choisissez une action :</p>
    <div class="actions">
        <a class="btn secondary" href="/demandes">Voir Liste des Demandes</a>
        <a class="btn secondary" href="/clients">Voir Liste des Clients</a>
    </div>
</body>
</html>
