<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Paiements et Reste à Payer - Publicités</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .container { max-width: 1200px; margin: 0 auto; padding: 20px; }
        .card { border: 1px solid #ddd; border-radius: 8px; padding: 20px; margin: 10px 0; background: #f9f9f9; }
        .card-header { background-color: #4CAF50; color: white; padding: 15px; border-radius: 8px 8px 0 0; margin: -20px -20px 20px -20px; }
        .societe-card { border-left: 5px solid #2196F3; }
        .table { width: 100%; border-collapse: collapse; margin: 15px 0; }
        .table th, .table td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        .table th { background-color: #4CAF50; color: white; }
        .amount { text-align: right; font-weight: bold; color: #d32f2f; }
        .amount-positive { color: #388e3c; }
        .btn { display: inline-block; padding: 10px 20px; margin: 5px; border-radius: 5px; text-decoration: none; background-color: #007bff; color: white; }
        .btn:hover { background-color: #0056b3; }
        .summary-box { background-color: #e3f2fd; border-left: 4px solid #2196F3; padding: 15px; margin: 10px 0; }
        .remainder-box { background-color: #ffebee; border-left: 4px solid #d32f2f; padding: 15px; margin: 10px 0; }
        .paid-box { background-color: #e8f5e9; border-left: 4px solid #388e3c; padding: 15px; margin: 10px 0; }
    </style>
</head>
<body>
    <div class="container">
        <h1>💰 Paiements et Reste à Payer - Publicités</h1>

        <div class="summary-box">
            <h3>Résumé Global</h3>
            <p>Consultez les paiements, coûts totaux et reste à payer pour chaque société publicitaire.</p>
        </div>

        <c:forEach var="detail" items="${paiementsDetail}">
            <div class="card societe-card">
                <div class="card-header">
                    <h2>${detail.societe.nomSociete}</h2>
                </div>

                <!-- Résumé financier -->
                <div style="display: flex; gap: 20px; margin-bottom: 20px; flex-wrap: wrap;">
                    <div class="summary-box" style="flex: 1; min-width: 250px;">
                        <strong>Coûts Total des Diffusions:</strong>
                        <p style="font-size: 20px; margin: 10px 0;">
                            <fmt:formatNumber value="${detail.totalCouts}" pattern="#,##0 Ar" />
                        </p>
                    </div>
                    
                    <div class="paid-box" style="flex: 1; min-width: 250px;">
                        <strong>Montant Payé:</strong>
                        <p style="font-size: 20px; margin: 10px 0;">
                            <fmt:formatNumber value="${detail.totalPaiements}" pattern="#,##0 Ar" />
                        </p>
                    </div>
                    
                    <div class="remainder-box" style="flex: 1; min-width: 250px;">
                        <strong>Reste à Payer:</strong>
                        <p style="font-size: 20px; margin: 10px 0; color: #d32f2f; font-weight: bold;">
                            <fmt:formatNumber value="${detail.resteAPayer}" pattern="#,##0 Ar" />
                        </p>
                    </div>
                </div>

                <!-- Historique des paiements -->
                <h3>Historique des Paiements</h3>
                <c:choose>
                    <c:when test="${empty detail.paiements}">
                        <p style="color: #888;">Aucun paiement enregistré pour cette société.</p>
                    </c:when>
                    <c:otherwise>
                        <table class="table">
                            <thead>
                                <tr>
                                    <th>Date de Paiement</th>
                                    <th>Montant Payé</th>
                                    <th>Description</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="paiement" items="${detail.paiements}">
                                    <tr>
                                        <td>${paiement.datePaiement}</td>
                                        <td class="amount amount-positive">
                                            <c:if test="${paiement.montantPaye != null}">
                                                <fmt:formatNumber value="${paiement.montantPaye}" pattern="#,##0 Ar" />
                                            </c:if>
                                            <c:if test="${paiement.montantPaye == null}">
                                                0 Ar
                                            </c:if>
                                        </td>
                                        <td>${paiement.description != null ? paiement.description : '-'}</td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:otherwise>
                </c:choose>

                <a href="${pageContext.request.contextPath}/publicites/paiements/societe/${detail.societe.idSocietePub}" class="btn">Voir Détails Complets</a>
            </div>
        </c:forEach>

        <a href="${pageContext.request.contextPath}/publicites" class="btn" style="background-color: #666;">← Retour</a>
    </div>
</body>
</html>
