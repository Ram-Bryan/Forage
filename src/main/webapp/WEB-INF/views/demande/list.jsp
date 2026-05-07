<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Liste des demandes</title>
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
    <h1>Liste des demandes</h1>

    <div class="top-actions">
        <a class="btn" href="/demandes/new">Créer une demande</a>
        <a class="btn secondary" href="/">Accueil</a>
    </div>

    <table>
        <thead>
            <tr>
                <th>Référence</th>
                <th>Client</th>
                <th>Commune</th>
                <th>Lieu</th>
                <th>Statut actuel</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${demandes}" var="d">
                <tr>
                    <td>${d.reference}</td>
                    <td><c:out value="${d.client != null ? d.client.nom : '-'}"/></td>
                    <td><c:out value="${d.commune != null ? d.commune.label : '-'}"/></td>
                    <td><c:out value="${d.lieu}"/></td>
                    <td><c:out value="${d.currentStatut != null ? d.currentStatut.label : '-'}"/></td>
                    <td>
                        <div class="actions">
                            <a class="btn secondary" href="/demandes/${d.id}/edit">Modifier</a>
                            <form method="post" action="/demandes/${d.id}/delete" onsubmit="return confirm('Supprimer cette demande ?');">
                                <button class="btn danger" type="submit">Supprimer</button>
                            </form>
                        </div>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty demandes}">
                <tr>
                    <td colspan="6">Aucune demande trouvée.</td>
                </tr>
            </c:if>
        </tbody>
    </table>
</body>
</html>
