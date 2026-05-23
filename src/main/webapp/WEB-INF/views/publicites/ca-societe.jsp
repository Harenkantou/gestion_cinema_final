<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>CA Mensuel - ${societe.nomSociete}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .container { max-width: 1000px; margin: 0 auto; padding: 20px; }
        .card { border: 1px solid #ddd; border-radius: 8px; padding: 20px; margin: 10px 0; background: #f9f9f9; }
        .stats-card { background-color: #e7f3ff; border-left: 4px solid #2196F3; padding: 20px; margin: 20px 0; }
        .btn { display: inline-block; padding: 10px 20px; margin: 5px; border-radius: 5px; text-decoration: none; }
        .btn-primary { background-color: #007bff; color: white; }
        .btn-primary:hover { background-color: #0056b3; }
        .amount { font-weight: bold; color: #2196F3; }
    </style>
</head>
<body>
    <div class="container">
        <h1>📈 Société: ${societe.nomSociete}</h1>
        <p>Mois: <strong>${mois}/${annee}</strong></p>

        <div class="stats-card">
            <h2>CA: <span class="amount"><fmt:formatNumber value="${ca}" pattern="#,##0 Ar" /></span></h2>
            <p>Nombre de diffusions: <strong>${nbDiffusions}</strong></p>
            <p>Coût par diffusion: <strong>200 000 Ar</strong></p>
        </div>

        <div class="card">
            <h3>Calcul</h3>
            <p>${nbDiffusions} diffusions × 200 000 Ar = <fmt:formatNumber value="${ca}" pattern="#,##0 Ar" /></p>
        </div>

        <div>
            <a href="${pageContext.request.contextPath}/publicites/diffusions/societe/${societe.idSocietePub}" 
               class="btn btn-primary">
                📺 Voir les Diffusions
            </a>
            <a href="${pageContext.request.contextPath}/publicites/ca-mensuel" class="btn btn-primary">
                ← Retour
            </a>
        </div>
    </div>
</body>
</html>
