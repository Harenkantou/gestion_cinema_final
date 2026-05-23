<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Debug - Publicités</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .section { margin: 20px 0; padding: 20px; border: 1px solid #ccc; }
        h2 { color: #333; }
        table { width: 100%; border-collapse: collapse; }
        table th, table td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        table th { background-color: #4CAF50; color: white; }
        .error { color: red; }
        .success { color: green; }
    </style>
</head>
<body>
    <h1>🔧 Debug - Vérification des Données Publicités</h1>
    
    <div class="section">
        <h2>Sociétés Publicitaires</h2>
        <c:choose>
            <c:when test="${empty societes}">
                <p class="error">❌ Aucune société trouvée!</p>
            </c:when>
            <c:otherwise>
                <p class="success">✅ ${fn:length(societes)} société(s) trouvée(s)</p>
                <table>
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Email</th>
                    </tr>
                    <c:forEach var="s" items="${societes}">
                        <tr>
                            <td>${s.idSocietePub}</td>
                            <td>${s.nomSociete}</td>
                            <td>${s.contactEmail}</td>
                        </tr>
                    </c:forEach>
                </table>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="section">
        <h2>Publicités</h2>
        <c:choose>
            <c:when test="${empty publicites}">
                <p class="error">❌ Aucune publicité trouvée!</p>
            </c:when>
            <c:otherwise>
                <p class="success">✅ ${fn:length(publicites)} publicité(s) trouvée(s)</p>
                <table>
                    <tr>
                        <th>ID</th>
                        <th>Titre</th>
                        <th>Société</th>
                        <th>Statut</th>
                    </tr>
                    <c:forEach var="p" items="${publicites}">
                        <tr>
                            <td>${p.idPublicite}</td>
                            <td>${p.titre}</td>
                            <td>${p.societePub.nomSociete}</td>
                            <td>${p.statut}</td>
                        </tr>
                    </c:forEach>
                </table>
            </c:otherwise>
        </c:choose>
    </div>

    <a href="${pageContext.request.contextPath}/publicites">← Retour aux Publicités</a>
</body>
</html>
