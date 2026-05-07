<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title><c:choose><c:when test="${isEdit}">Modifier</c:when><c:otherwise>Nouvelle</c:otherwise></c:choose> demande</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .field { margin-bottom: 14px; }
        label { display: block; font-weight: bold; margin-bottom: 6px; }
        input, select { width: 360px; padding: 8px; }
        .row { display: flex; gap: 24px; flex-wrap: wrap; }
        .actions { margin-top: 16px; }
        .btn { padding: 10px 16px; background: #2d6cdf; color: #fff; border: none; border-radius: 6px; cursor: pointer; }
        .btn.secondary { background: #6c757d; text-decoration: none; display: inline-block; }
        .hint { color: #555; font-size: 12px; }
        .section-title { margin-top: 18px; font-size: 16px; font-weight: bold; }
    </style>
</head>
<body>
    <h1>
        <c:choose>
            <c:when test="${isEdit}">Modifier une demande</c:when>
            <c:otherwise>Créer une demande</c:otherwise>
        </c:choose>
    </h1>

    <form method="post" action="${actionUrl}">
        <div class="field">
            <label for="clientId">Client</label>
            <select name="clientId" id="clientId" required>
                <option value="">-- Sélectionner un client --</option>
                <c:forEach items="${clients}" var="c">
                    <option value="${c.id}" <c:if test="${demande.client != null && demande.client.id == c.id}">selected</c:if>>
                        ${c.nom}
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="section-title">Demande</div>
        <div class="row">
            <div class="field">
                <label for="lieu">Lieu</label>
                <input type="text" id="lieu" name="lieu" value="${demande.lieu}" required />
            </div>
            <div class="field">
                <label for="dateDemande">Date</label>
                <input type="datetime-local" id="dateDemande" name="dateDemande" value="${dateValue}" />
            </div>
        </div>

        <div class="field">
            <label for="communeId">Commune</label>
            <select name="communeId" id="communeId" required>
                <option value="">-- Sélectionner une commune --</option>
                <c:forEach items="${communes}" var="com">
                    <option value="${com.id}" <c:if test="${demande.commune != null && demande.commune.id == com.id}">selected</c:if>>
                        ${com.label}
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="actions">
            <button class="btn" type="submit">
                <c:choose>
                    <c:when test="${isEdit}">Mettre à jour</c:when>
                    <c:otherwise>Créer la demande</c:otherwise>
                </c:choose>
            </button>
            <a class="btn secondary" href="/demandes">Annuler</a>
        </div>
    </form>
</body>
</html>
