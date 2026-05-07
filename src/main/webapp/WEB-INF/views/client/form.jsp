<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title><c:choose><c:when test="${isEdit}">Modifier</c:when><c:otherwise>Nouveau</c:otherwise></c:choose> client</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .field { margin-bottom: 14px; }
        label { display: block; font-weight: bold; margin-bottom: 6px; }
        input { width: 360px; padding: 8px; }
        .actions { margin-top: 16px; display: flex; gap: 10px; }
        .btn { padding: 10px 16px; background: #2d6cdf; color: #fff; border: none; border-radius: 6px; cursor: pointer; }
        .btn.secondary { background: #6c757d; text-decoration: none; display: inline-block; }
    </style>
</head>
<body>
    <h1>
        <c:choose>
            <c:when test="${isEdit}">Modifier un client</c:when>
            <c:otherwise>Ajouter un client</c:otherwise>
        </c:choose>
    </h1>

    <form method="post" action="${actionUrl}">
        <div class="field">
            <label for="nom">Nom</label>
            <input type="text" id="nom" name="nom" value="${client.nom}" required />
        </div>

        <div class="field">
            <label for="adresse">Adresse</label>
            <input type="text" id="adresse" name="adresse" value="${client.adresse}" />
        </div>

        <div class="field">
            <label for="telephone">Téléphone</label>
            <input type="text" id="telephone" name="telephone" value="${client.telephone}" />
        </div>

        <div class="actions">
            <button class="btn" type="submit">
                <c:choose>
                    <c:when test="${isEdit}">Mettre à jour</c:when>
                    <c:otherwise>Créer</c:otherwise>
                </c:choose>
            </button>
            <a class="btn secondary" href="/clients">Annuler</a>
        </div>
    </form>
</body>
</html>

