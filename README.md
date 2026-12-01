# TP2 – JDBC et déploiement Web (Bonus EL/JSTL)

Programmation Web Avancée · MP2-GL · ISIMM · 2026-2027
Réalisé par **Ahmed Jaziri**

## Contenu du dépôt

```
TP2-JDBC-Web/
├── sql/
│   ├── 01_create_database.sql   # utilisateur isimm + base isimm_lab2
│   └── 02_students.sql          # table students + 4 étudiants
├── jdbc/
│   ├── src/TestJDBC.java        # partie 2 : SELECT, PreparedStatement, INSERT/UPDATE/DELETE
│   └── lib/postgresql-42.7.4.jar
├── StudentWeb/                  # partie 3 + bonus, à déployer dans Tomcat
│   ├── index.jsp
│   ├── students.jsp
│   ├── error404.jsp
│   └── WEB-INF/
│       ├── web.xml
│       └── lib/jstl-1.2.jar
└── rapport/
    ├── Rapport_TP2_Ahmed_Jaziri.pdf
    └── captures/
```

## Environnement

- Java 17 (Temurin)
- PostgreSQL 16 (le TP autorise PostgreSQL à la place de MySQL)
- Pilote JDBC PostgreSQL 42.7.4
- Apache Tomcat 9.0.96
- JSTL 1.2

## Lancer le projet

**1. Base de données**

```bash
psql -d postgres -f sql/01_create_database.sql
psql -h localhost -U isimm -d isimm_lab2 -f sql/02_students.sql
```

**2. JDBC**

```bash
cd jdbc
javac -cp lib/postgresql-42.7.4.jar -d out src/TestJDBC.java
java -cp out:lib/postgresql-42.7.4.jar TestJDBC
```

Avec MySQL, il suffit de remplacer le .jar par MySQL Connector/J et l'URL par
`jdbc:mysql://localhost:3306/isimm_lab2`.

**3. Application Web**

```bash
cp -R StudentWeb $CATALINA_HOME/webapps/
$CATALINA_HOME/bin/startup.sh
```

Puis tester :

- http://localhost:8080/StudentWeb/ (page d'accueil)
- http://localhost:8080/StudentWeb/students (mapping web.xml)
- http://localhost:8080/StudentWeb/students?name=Ali (bonus EL/JSTL)
- http://localhost:8080/StudentWeb/page-inconnue (erreur 404)
