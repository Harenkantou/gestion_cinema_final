<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>CA Mensuel - Publicités</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .container { max-width: 1200px; margin: 0 auto; padding: 20px; }
        .card { border: 1px solid #ddd; border-radius: 8px; padding: 20px; margin: 10px 0; background: #f9f9f9; }
        .total-card { background-color: #e7f3ff; border-left: 4px solid #2196F3; padding: 20px; margin: 20px 0; }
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
        <h1>💰 Chiffre d'Affaires des Publicités</h1>
        
        <!-- FILTRE -->
        <div class="card" style="background-color: #fff3cd; border-left: 4px solid #ffc107;">
            <h3>Filtre</h3>
            <form method="get" action="${pageContext.request.contextPath}/publicites/ca-mensuel" style="display: flex; gap: 15px; align-items: flex-end;">
                <div>
                    <label for="annee">Année:</label>
                    <input type="number" id="annee" name="annee" value="${annee}" min="2020" max="2030" style="padding: 8px; border: 1px solid #ccc; border-radius: 4px; width: 100px;">
                </div>
                <div>
                    <label for="mois">Mois:</label>
                    <select id="mois" name="mois" style="padding: 8px; border: 1px solid #ccc; border-radius: 4px; width: 150px;">
                        <option value="1" <c:if test="${mois == 1}">selected</c:if>>Janvier</option>
                        <option value="2" <c:if test="${mois == 2}">selected</c:if>>Février</option>
                        <option value="3" <c:if test="${mois == 3}">selected</c:if>>Mars</option>
                        <option value="4" <c:if test="${mois == 4}">selected</c:if>>Avril</option>
                        <option value="5" <c:if test="${mois == 5}">selected</c:if>>Mai</option>
                        <option value="6" <c:if test="${mois == 6}">selected</c:if>>Juin</option>
                        <option value="7" <c:if test="${mois == 7}">selected</c:if>>Juillet</option>
                        <option value="8" <c:if test="${mois == 8}">selected</c:if>>Août</option>
                        <option value="9" <c:if test="${mois == 9}">selected</c:if>>Septembre</option>
                        <option value="10" <c:if test="${mois == 10}">selected</c:if>>Octobre</option>
                        <option value="11" <c:if test="${mois == 11}">selected</c:if>>Novembre</option>
                        <option value="12" <c:if test="${mois == 12}">selected</c:if>>Décembre</option>
                    </select>
                </div>
                <button type="submit" class="btn btn-primary" style="margin-bottom: 0;">Appliquer</button>
            </form>
        </div>

        <p>Mois sélectionné: <strong>${mois}/${annee}</strong></p>

        <div class="total-card">
            <h2>CA Total: <fmt:formatNumber value="${caTotal}" pattern="#,##0 Ar" /></h2>
            <p>Toutes sociétés confondues</p>
        </div>

        <h2>Détail par Société</h2>
        <c:choose>
            <c:when test="${empty details}">
                <p>Aucune diffusion pour cette période.</p>
            </c:when>
            <c:otherwise>
                <table class="table">
                    <thead>
                        <tr>
                            <th>Société</th>
                            <th>Nombre de Diffusions</th>
                            <th>CA</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="detail" items="${details}">
                            <tr>
                                <td><strong>${detail.societe.nomSociete}</strong></td>
                                <td style="text-align: center;">${detail.nbDiffusions}</td>
                                <td class="amount"><fmt:formatNumber value="${detail.ca}" pattern="#,##0 Ar" /></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>

        <a href="${pageContext.request.contextPath}/publicites" class="btn btn-primary">← Retour</a>
    </div>
</body>
</html>
