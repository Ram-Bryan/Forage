<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Liste des clients</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        table { width: 100%; border-collapse: collapse; margin-top: 16px; }
        th, td { padding: 10px; border-bottom: 1px solid #ddd; text-align: left; }
        th { background: #f3f3f3; }
        .btn { padding: 8px 12px; background: #2d6cdf; color: #fff; border-radius: 6px; text-decoration: none; }
        .btn.secondary { background: #6c757d; }
        .btn.danger { background: #d64545; border: none; cursor: pointer; }
        .actions { display: flex; gap: 8px; }
        .top-actions { margin-bottom: 12px; }
        form { display: inline; }
    </style>
</head>
<body>
    <h1>Liste des clients</h1>

    <div class="top-actions">
        <a class="btn" href="/clients/new">Ajouter un client</a>
        <a class="btn secondary" href="/">Accueil</a>
    </div>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Adresse</th>
                <th>Téléphone</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${clients}" var="c">
                <tr>
                    <td>${c.id}</td>
                    <td><c:out value="${c.nom}"/></td>
                    <td><c:out value="${c.adresse}"/></td>
                    <td><c:out value="${c.telephone}"/></td>
                    <td>
                        <div class="actions">
                            <a class="btn secondary" href="/clients/${c.id}/edit">Modifier</a>
                            <form method="post" action="/clients/${c.id}/delete" onsubmit="return confirm('Supprimer ce client ?');">
                                <button class="btn danger" type="submit">Supprimer</button>
                            </form>
                        </div>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty clients}">
                <tr>
                    <td colspan="5">Aucun client trouvé.</td>
                </tr>
            </c:if>
        </tbody>
    </table>
</body>
</html>

