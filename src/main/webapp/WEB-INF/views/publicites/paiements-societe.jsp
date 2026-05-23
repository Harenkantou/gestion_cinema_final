<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Paiements - ${societe.nomSociete}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .container { max-width: 1000px; margin: 0 auto; padding: 20px; }
        .card { border: 1px solid #ddd; border-radius: 8px; padding: 20px; margin: 10px 0; background: #f9f9f9; }
        .summary-box { background-color: #e3f2fd; border-left: 4px solid #2196F3; padding: 15px; margin: 10px 0; }
        .remainder-box { background-color: #ffebee; border-left: 4px solid #d32f2f; padding: 15px; margin: 10px 0; }
        .paid-box { background-color: #e8f5e9; border-left: 4px solid #388e3c; padding: 15px; margin: 10px 0; }
        .table { width: 100%; border-collapse: collapse; margin: 20px 0; }
        .table th, .table td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        .table th { background-color: #4CAF50; color: white; }
        .amount { text-align: right; font-weight: bold; }
        .amount-positive { color: #388e3c; }
        .btn { display: inline-block; padding: 10px 20px; margin: 5px; border-radius: 5px; text-decoration: none; background-color: #007bff; color: white; }
        .btn:hover { background-color: #0056b3; }
        h1 { color: #333; margin-bottom: 20px; }
        h2 { color: #2196F3; margin-top: 20px; }
    </style>
</head>
<body>
    <div class="container">
        <h1>💰 Paiements - ${societe.nomSociete}</h1>

        <!-- Résumé financier -->
        <div style="display: flex; gap: 20px; margin-bottom: 20px; flex-wrap: wrap;">
            <div class="summary-box" style="flex: 1; min-width: 250px;">
                <strong>Coûts Total des Diffusions:</strong>
                <p style="font-size: 24px; margin: 10px 0; font-weight: bold;">
                    <fmt:formatNumber value="${totalCouts}" pattern="#,##0 Ar" />
                </p>
            </div>
            
            <div class="paid-box" style="flex: 1; min-width: 250px;">
                <strong>Montant Total Payé:</strong>
                <p style="font-size: 24px; margin: 10px 0; font-weight: bold;">
                    <fmt:formatNumber value="${totalPaiements}" pattern="#,##0 Ar" />
                </p>
            </div>
            
            <div class="remainder-box" style="flex: 1; min-width: 250px;">
                <strong>Reste à Payer:</strong>
                <p style="font-size: 24px; margin: 10px 0; font-weight: bold; color: #d32f2f;">
                    <fmt:formatNumber value="${resteAPayer}" pattern="#,##0 Ar" />
                </p>
            </div>
        </div>

        <!-- Historique des paiements -->
        <div class="card">
            <h2>Historique des Paiements</h2>
            <c:choose>
                <c:when test="${empty paiements}">
                    <p style="color: #888; font-size: 16px;">Aucun paiement enregistré pour ${societe.nomSociete}.</p>
                </c:when>
                <c:otherwise>
                    <table class="table">
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Date de Paiement</th>
                                <th>Montant Payé</th>
                                <th>Description</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="paiement" items="${paiements}" varStatus="loop">
                                <tr>
                                    <td>${loop.count}</td>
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
        </div>

        <!-- Calcul du solde -->
        <div class="card">
            <h2>Détail du Calcul</h2>
            <table class="table">
                <tr>
                    <td><strong>Coûts Total des Diffusions</strong></td>
                    <td class="amount"><fmt:formatNumber value="${totalCouts}" pattern="#,##0 Ar" /></td>
                </tr>
                <tr style="background-color: #f0f0f0;">
                    <td><strong>(-) Paiements Effectués</strong></td>
                    <td class="amount">- <fmt:formatNumber value="${totalPaiements}" pattern="#,##0 Ar" /></td>
                </tr>
                <tr style="background-color: #ffebee; font-weight: bold;">
                    <td><strong>(=) Reste à Payer</strong></td>
                    <td class="amount" style="color: #d32f2f;">
                        <fmt:formatNumber value="${resteAPayer}" pattern="#,##0 Ar" />
                    </td>
                </tr>
            </table>
        </div>

        <a href="${pageContext.request.contextPath}/publicites/paiements" class="btn">← Retour à la Liste des Paiements</a>
        <a href="${pageContext.request.contextPath}/publicites" class="btn" style="background-color: #666;">← Retour à l'Accueil</a>
    </div>
</body>
</html>
