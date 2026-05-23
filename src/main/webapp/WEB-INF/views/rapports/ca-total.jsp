<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Rapport CA Total - Diffusions par Film</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .rapport-container {
            max-width: 1400px;
            margin: 20px auto;
            padding: 20px;
            background: #f5f5f5;
            border-radius: 8px;
        }
        
        .rapport-header {
            background: #2c3e50;
            color: white;
            padding: 20px;
            border-radius: 8px;
            margin-bottom: 20px;
        }
        
        .rapport-header h1 {
            margin: 0;
            font-size: 28px;
        }
        
        .rapport-table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            border-radius: 8px;
            overflow: hidden;
        }
        
        .rapport-table thead {
            background: #34495e;
            color: white;
            font-weight: bold;
        }
        
        .rapport-table th {
            padding: 15px;
            text-align: left;
            border: 1px solid #ddd;
        }
        
        .rapport-table td {
            padding: 12px 15px;
            border: 1px solid #ddd;
        }
        
        .rapport-table tbody tr:nth-child(odd) {
            background: #f9f9f9;
        }
        
        .rapport-table tbody tr:hover {
            background: #ecf0f1;
        }
        
        .montant {
            text-align: right;
            font-weight: 600;
            color: #27ae60;
        }
        
        .montant.total {
            background: #e8f8f5;
            font-size: 16px;
            color: #16a085;
        }
        
        .montant.tickets {
            color: #2980b9;
        }
        
        .montant.publicites {
            color: #e74c3c;
        }
        
        .date {
            font-weight: 500;
            color: #2c3e50;
        }
        
        .heure {
            background: #ecf0f1;
            padding: 4px 8px;
            border-radius: 4px;
            display: inline-block;
        }
        
        .film-name {
            font-weight: 600;
            color: #2c3e50;
        }
        
        .resume-section {
            background: white;
            padding: 20px;
            margin-top: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        
        .resume-stats {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 15px;
            margin-top: 15px;
        }
        
        .stat-card {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px;
            border-radius: 8px;
            text-align: center;
        }
        
        .stat-label {
            font-size: 14px;
            opacity: 0.9;
            margin-bottom: 10px;
        }
        
        .stat-value {
            font-size: 24px;
            font-weight: bold;
        }
        
        .stat-card.green {
            background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
        }
        
        .stat-card.blue {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        
        .stat-card.orange {
            background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
        }
        
        .btn-back {
            display: inline-block;
            padding: 10px 20px;
            background: #3498db;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            margin-bottom: 20px;
            transition: background 0.3s;
        }
        
        .btn-back:hover {
            background: #2980b9;
        }

        .film-section {
            margin-bottom: 40px;
            background: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }

        .film-section-header {
            background: #34495e;
            color: white;
            padding: 15px;
            border-radius: 4px;
            margin-bottom: 15px;
        }

        .film-section-header h3 {
            margin: 0;
            font-size: 18px;
        }

        .film-summary {
            display: flex;
            justify-content: space-around;
            padding: 15px;
            background: #ecf0f1;
            border-radius: 4px;
            margin-bottom: 15px;
            flex-wrap: wrap;
            gap: 10px;
        }

        .summary-item {
            text-align: center;
        }

        .summary-label {
            font-size: 12px;
            color: #7f8c8d;
            font-weight: 500;
        }

        .summary-value {
            font-size: 18px;
            font-weight: bold;
            color: #2c3e50;
        }
    </style>
</head>
<body>
    <%@ include file="../fragments/header.jspf" %>
    
    <div class="rapport-container">
        <a href="${pageContext.request.contextPath}/" class="btn-back">← Retour à l'accueil</a>
        
        <div class="rapport-header">
            <h1>Rapport CA Total - Chiffre d'Affaires par Diffusion</h1>
            <p style="margin: 10px 0 0 0; font-size: 16px;">Détail des revenus (billets + publicités) pour chaque diffusion de film</p>
        </div>

        <c:if test="${empty revenuParDiffusion}">
            <div style="text-align: center; padding: 40px; color: #7f8c8d; background: white; border-radius: 8px;">
                <p>Aucune diffusion trouvée pour afficher les données.</p>
            </div>
        </c:if>

        <c:if test="${not empty revenuParDiffusion}">
            <c:forEach var="entry" items="${revenuParDiffusion}">
                <div class="film-section">
                    <div class="film-section-header">
                        <h3>${entry.key}</h3>
                    </div>

                    <div class="film-summary">
                        <div class="summary-item">
                            <div class="summary-label">Total Billets</div>
                            <div class="summary-value" style="color: #2980b9;">
                                <fmt:formatNumber value="${sommesParFilm[entry.key]['billets']}" pattern="#,##0" /> Ar
                            </div>
                        </div>
                        <div class="summary-item">
                            <div class="summary-label">Total Publicités</div>
                            <div class="summary-value" style="color: #e74c3c;">
                                <fmt:formatNumber value="${sommesParFilm[entry.key]['publicites']}" pattern="#,##0" /> Ar
                            </div>
                        </div>
                        <div class="summary-item">
                            <div class="summary-label">CA Total Film</div>
                            <div class="summary-value" style="color: #27ae60;">
                                <fmt:formatNumber value="${sommesParFilm[entry.key]['total']}" pattern="#,##0" /> Ar
                            </div>
                        </div>
                        <div class="summary-item">
                            <div class="summary-label">Nombre Diffusions</div>
                            <div class="summary-value" style="color: #8e44ad;">
                                ${sommesParFilm[entry.key]['nombreDiffusions']}
                            </div>
                        </div>
                    </div>

                    <table class="rapport-table">
                        <thead>
                            <tr>
                                <th>Film</th>
                                <th>Date diffusion</th>
                                <th>Heure diffusion</th>
                                <th>Montant Billets</th>
                                <th>Montant Publicités</th>
                                <th>CA Total</th>
                                <th>Montant Payé Total</th>
                                <th>Reste à payer </th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="ca" items="${entry.value}">
                                <tr>
                                    <td class="film-name">${ca.nomFilm}</td>
                                    <td class="date">${ca.dateDiffusion}</td>
                                    <td><span class="heure">${ca.heureDiffusion}</span></td>
                                    <td class="montant tickets"><fmt:formatNumber value="${ca.montantTickets}" pattern="#,##0" /> Ar</td>
                                    <td class="montant publicites"><fmt:formatNumber value="${ca.montantPublicites}" pattern="#,##0" /> Ar</td>
                                    <td class="montant total"><fmt:formatNumber value="${ca.montantTotal}" pattern="#,##0" /> Ar</td>
                                    <td class="montant tickets"><fmt:formatNumber value="${ca.montantPayeTotal}" pattern="#,##0" /> Ar</td>
                                    <td class="montant" style="color: #e74c3c; font-weight: bold;"><fmt:formatNumber value="${ca.resteAPayer}" pattern="#,##0" /> Ar</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:forEach>

            <div class="resume-section">
                <h2>Résumé Financier Global</h2>
                <div class="resume-stats">
                    <div class="stat-card blue">
                        <div class="stat-label">Total CA Billets</div>
                        <div class="stat-value">
                            <fmt:formatNumber value="${totalBilletsGlobal}" pattern="#,##0" />
                        </div>
                        <div style="font-size: 12px; margin-top: 5px;">Ar</div>
                    </div>
                    <div class="stat-card orange">
                        <div class="stat-label">Total CA Publicités</div>
                        <div class="stat-value">
                            <fmt:formatNumber value="${totalPublicitesGlobal}" pattern="#,##0" />
                        </div>
                        <div style="font-size: 12px; margin-top: 5px;">Ar</div>
                    </div>
                    <div class="stat-card green">
                        <div class="stat-label">CA Total Global</div>
                        <div class="stat-value">
                            <fmt:formatNumber value="${totalCAGlobal}" pattern="#,##0" />
                        </div>
                        <div style="font-size: 12px; margin-top: 5px;">Ar</div>
                    </div>
                    <div class="stat-card" style="background: linear-gradient(135deg, #fa709a 0%, #fee140 100%);">
                        <div class="stat-label">Total Montant Payé (Ensemble)</div>
                        <div class="stat-value">
                            <fmt:formatNumber value="${montantPayeGlobal}" pattern="#,##0" />
                        </div>
                        <div style="font-size: 12px; margin-top: 5px;">Ar</div>
                    </div>
                    <div class="stat-card" style="background: linear-gradient(135deg, #ffa400 0%, #ff6b6b 100%);">
                        <div class="stat-label">Reste à Payer (Ensemble)</div>
                        <div class="stat-value">
                            <fmt:formatNumber value="${resteAPaerGlobal}" pattern="#,##0" />
                        </div>
                        <div style="font-size: 12px; margin-top: 5px;">Ar</div>
                    </div>
                </div>
            </div>

            <div class="resume-section">
                <h2>Paiements et Reste à Payer par Société</h2>
                <table class="rapport-table">
                    <thead>
                        <tr>
                            <th>Société</th>
                            <th>Total Diffusions</th>
                            <th>Montant Payé</th>
                            <th>Reste à Payer</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="entry" items="${paiementsParSociete}">
                            <tr>
                                <td class="film-name">${entry.key}</td>
                                <td class="montant publicites"><fmt:formatNumber value="${entry.value['montantTotal']}" pattern="#,##0" /> Ar</td>
                                <td class="montant tickets"><fmt:formatNumber value="${entry.value['montantPaye']}" pattern="#,##0" /> Ar</td>
                                <td class="montant" style="color: #e74c3c; font-weight: bold;">
                                    <fmt:formatNumber value="${entry.value['resteAPayer']}" pattern="#,##0" /> Ar
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>
    </div>
</body>
</html>
