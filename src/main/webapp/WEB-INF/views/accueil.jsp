<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Accueil - GestionClubs</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<header>
    <h1>GestionClubs</h1>
    <p>Plateforme de gestion des clubs et des événements étudiants</p>
</header>

<nav>
    <a href="${pageContext.request.contextPath}/accueil">Accueil</a>
    <a href="${pageContext.request.contextPath}/clubs">Clubs</a>
    <a href="${pageContext.request.contextPath}/membres">Membres</a>
    <a href="${pageContext.request.contextPath}/comites">Comités</a>
    <a href="${pageContext.request.contextPath}/evenements">Événements</a>
    <a href="${pageContext.request.contextPath}/inscriptions">Inscriptions</a>
</nav>

<main>
    <h2>Bienvenue dans GestionClubs</h2>
    <p>
        Cette application permet de gérer les clubs,
        les membres, les comités et les événements étudiants.
    </p>

    <section class="cards">

        <div class="card">
            <h3>Clubs</h3>
            <p>${nombreClubs}</p>
            <a href="${pageContext.request.contextPath}/clubs">
                Voir les clubs
            </a>
        </div>

        <div class="card">
            <h3>Membres</h3>
            <p>${nombreMembres}</p>
            <a href="${pageContext.request.contextPath}/membres">
                Voir les membres
            </a>
        </div>

        <div class="card">
            <h3>Comités</h3>
            <p>${nombreComites}</p>
            <a href="${pageContext.request.contextPath}/comites">
                Voir les comités
            </a>
        </div>

        <div class="card">
            <h3>Événements</h3>
            <p>${nombreEvenements}</p>
            <a href="${pageContext.request.contextPath}/evenements">
                Voir les événements
            </a>
        </div>

        <div class="card">
            <h3>Inscriptions</h3>
            <p>${nombreInscriptions}</p>
            <a href="${pageContext.request.contextPath}/inscriptions">
                Voir les inscriptions
            </a>
        </div>

    </section>
</main>

<footer>
    <p>GestionClubs - EST Khénifra - ILR S3</p>
</footer>

</body>
</html>