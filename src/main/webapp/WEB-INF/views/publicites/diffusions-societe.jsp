<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Diffusions - ${societe.nomSociete}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .container { max-width: 1200px; margin: 0 auto; padding: 20px; }
        .card { border: 1px solid #ddd; border-radius: 8px; padding: 20px; margin: 10px 0; background: #f9f9f9; }
        .stats-card { background-color: #fff3e0; border-left: 4px solid #ff9800; padding: 20px; margin: 20px 0; }
        .table { width: 100%; border-collapse: collapse; margin: 20px 0; }
        .table th, .table td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        .table th { background-color: #4CAF50; color: white; }
        .btn { display: inline-block; padding: 10px 20px; margin: 5px; border-radius: 5px; text-decoration: none; }
        .btn-primary { background-color: #007bff; color: white; }
        .btn-primary:hover { background-color: #0056b3; }
        .amount { text-align: right; font-weight: bold; }
    </style>
</head>
<body>
    <div class="container">
        <h1>📺 Diffusions - ${societe.nomSociete}</h1>

        <div class="stats-card">
            <h3>Résumé</h3>
            <p>Nombre de diffusions: <strong>${nbDiffusions}</strong></p>
            <p>CA Total: <strong><fmt:formatNumber value="${caTotal}" pattern="#,##0 Ar" /></strong></p>
        </div>

        <c:choose>
            <c:when test="${empty diffusions}">
                <p>Aucune diffusion pour cette société.</p>
            </c:when>
            <c:otherwise>
                <table class="table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Titre Pub</th>
                            <th>Date Diffusion</th>
                            <th>Coût</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="diffusion" items="${diffusions}">
                            <tr>
                                <td>${diffusion.idDiffusionPub}</td>
                                <td>${diffusion.publicite.titre}</td>
                                <td>${diffusion.dateDiffusion}</td>
                                <td class="amount"><fmt:formatNumber value="${diffusion.coutApplique}" pattern="#,##0 Ar" /></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>

        <div>
            <a href="${pageContext.request.contextPath}/publicites/ca-mensuel/societe/${societe.idSocietePub}" 
               class="btn btn-primary">
                📈 Voir CA Mensuel
            </a>
            <a href="${pageContext.request.contextPath}/publicites" class="btn btn-primary">
                ← Retour
            </a>
        </div>
    </div>
</body>
</html>
