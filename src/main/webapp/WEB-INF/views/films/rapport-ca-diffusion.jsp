<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Rapport CA - Diffusions du film</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .rapport-container {
            max-width: 1200px;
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
        }
        
        .date {
            font-weight: 500;
            color: #2c3e50;
        }
        
        .heure {
            background: #ecf0f1;
            padding: 4px 8px;
            border-radius: 4px;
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
    </style>
</head>
<body>
    <%@ include file="../fragments/header.jspf" %>
    
    <div class="rapport-container">
        <a href="${pageContext.request.contextPath}/films" class="btn-back">← Retour aux films</a>
        
        <div class="rapport-header">
            <h1>Chiffre d'affaires par diffusion</h1>
            <p style="margin: 10px 0 0 0; font-size: 18px;">Film: <strong>${nomFilm}</strong></p>
        </div>
        
        <table class="rapport-table">
            <thead>
                <tr>
                    <th>Film</th>
                    <th>Date diffusion</th>
                    <th>Heure diffusion</th>
                    <th>Montant tickets</th>
                    <th>Montant publicités</th>
                    <th>CA Total</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="ca" items="${caDiffusions}">
                    <tr>
                        <td>${ca.nomFilm}</td>
                        <td class="date"><fmt:formatDate value="${ca.dateDiffusion}" pattern="dd/MM/yyyy" /></td>
                        <td><span class="heure"><fmt:formatDate value="${ca.heureDiffusion}" pattern="HH:mm" /></span></td>
                        <td class="montant"><fmt:formatNumber value="${ca.montantTickets}" pattern="#,##0" /> Ar</td>
                        <td class="montant"><fmt:formatNumber value="${ca.montantPublicites}" pattern="#,##0" /> Ar</td>
                        <td class="montant total"><fmt:formatNumber value="${ca.montantTotal}" pattern="#,##0" /> Ar</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        
        <c:if test="${empty caDiffusions}">
            <div style="text-align: center; padding: 40px; color: #7f8c8d;">
                <p>Aucune diffusion trouvée pour ce film.</p>
            </div>
        </c:if>
        
        <c:if test="${not empty caDiffusions}">
            <div class="resume-section">
                <h2>Résumé financier</h2>
                <div class="resume-stats">
                    <div class="stat-card green">
                        <div class="stat-label">Total Tickets</div>
                        <div class="stat-value">
                            <fmt:formatNumber value="${caDiffusions.stream().mapToLong(c -> c.montantTickets).sum()}" pattern="#,##0" />
                        </div>
                        <div style="font-size: 12px; margin-top: 5px;">Ar</div>
                    </div>
                    <div class="stat-card orange">
                        <div class="stat-label">Total Publicités</div>
                        <div class="stat-value">
                            <fmt:formatNumber value="${caDiffusions.stream().mapToLong(c -> c.montantPublicites).sum()}" pattern="#,##0" />
                        </div>
                        <div style="font-size: 12px; margin-top: 5px;">Ar</div>
                    </div>
                    <div class="stat-card blue">
                        <div class="stat-label">CA Total</div>
                        <div class="stat-value">
                            <fmt:formatNumber value="${caDiffusions.stream().mapToLong(c -> c.montantTotal).sum()}" pattern="#,##0" />
                        </div>
                        <div style="font-size: 12px; margin-top: 5px;">Ar</div>
                    </div>
                    <div class="stat-card" style="background: linear-gradient(135deg, #fa709a 0%, #fee140 100%);">
                        <div class="stat-label">Nombre Diffusions</div>
                        <div class="stat-value">${caDiffusions.size()}</div>
                        <div style="font-size: 12px; margin-top: 5px;">séances</div>
                    </div>
                </div>
            </div>
        </c:if>
    </div>
</body>
</html>
