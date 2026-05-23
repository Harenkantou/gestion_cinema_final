<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Gestion des Publicités - Cinéma</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .container { max-width: 1200px; margin: 0 auto; padding: 20px; }
        .card { border: 1px solid #ddd; border-radius: 8px; padding: 20px; margin: 10px 0; background: #f9f9f9; }
        .btn { display: inline-block; padding: 10px 20px; margin: 5px; border-radius: 5px; text-decoration: none; }
        .btn-primary { background-color: #007bff; color: white; }
        .btn-primary:hover { background-color: #0056b3; }
        .menu { display: flex; gap: 10px; flex-wrap: wrap; }
    </style>
</head>
<body>
    <div class="container">
        <h1>Gestion des Publicités</h1>
        
        <div class="menu">
            <a href="${pageContext.request.contextPath}/publicites/ca-mensuel" class="btn btn-primary">
                📊 CA Mensuel (Toutes sociétés)
            </a>
            <a href="${pageContext.request.contextPath}/publicites/diffusions" class="btn btn-primary">
                📺 Toutes les Diffusions
            </a>
            <a href="${pageContext.request.contextPath}/publicites/paiements" class="btn btn-primary">
                💰 Paiements et Reste à Payer
            </a>
            <a href="${pageContext.request.contextPath}/" class="btn btn-primary">
                ← Retour Accueil
            </a>
        </div>

        <h2>Sociétés Publicitaires</h2>
        <c:choose>
            <c:when test="${empty societes}">
                <p>Aucune société enregistrée.</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="societe" items="${societes}">
                    <div class="card">
                        <h3>${societe.nomSociete}</h3>
                        <p>
                            <strong>Email:</strong> ${societe.contactEmail}<br>
                            <strong>ID:</strong> ${societe.idSocietePub}
                        </p>
                        <div>
                            <a href="${pageContext.request.contextPath}/publicites/ca-mensuel/societe/${societe.idSocietePub}" 
                               class="btn btn-primary">
                                📈 Voir CA Mensuel
                            </a>
                            <a href="${pageContext.request.contextPath}/publicites/diffusions/societe/${societe.idSocietePub}" 
                               class="btn btn-primary">
                                📺 Voir Diffusions
                            </a>
                            <a href="${pageContext.request.contextPath}/publicites/paiements/societe/${societe.idSocietePub}" 
                               class="btn btn-primary">
                                💰 Voir Paiements
                            </a>
                        </div>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
