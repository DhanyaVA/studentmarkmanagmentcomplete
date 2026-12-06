Student Mark Management System

studentmarkmanagmentcomplete.onrender.com




STUDENT MARK MANAGEMENT SYSTEM - H2 + DASHBOARD + DOCKER

CONTENTS
- Spring Boot 3.4.5, Java 17, Maven
- H2 file database (no MySQL server required)
- Responsive dashboard at http://localhost:8080
- REST API: /api/marks (GET, POST, GET/{id}, PUT/{id}, DELETE/{id})
- Add, view, search, update and delete student mark records
- Student name validation: English letters and single spaces only
- Dockerfile and render.yaml for Render deployment

RUN LOCALLY IN VS CODE
1. Extract this ZIP.
2. Open the inner studentmarkmanagement-h2-fixed folder in VS Code (the folder containing pom.xml).
3. Make sure JDK 17 and Maven support are installed. The Spring Boot application can also be run with the Spring Boot Dashboard or: mvn spring-boot:run
4. Open http://localhost:8080 in Chrome.
5. H2 file data is stored in ./data/studentmarkdb.

API DETAILS
GET    /api/marks       List records
POST   /api/marks       Create record (JSON body)
GET    /api/marks/{id}  Get one record
PUT    /api/marks/{id}  Update record
DELETE /api/marks/{id}  Delete record

DEPLOY TO RENDER
1. Push the contents of this project to your existing GitHub repository (only changed/new files need to be committed; do not create a new repository).
2. In Render, create or open the Web Service connected to that same repository. Choose Docker runtime if creating a new service.
3. Deploy the latest commit. The Dockerfile builds the app using Java 17.
4. For persistent H2 data on Render, attach a persistent disk mounted at /var/data and set DB_FILE=/var/data/studentmarkdb. Without a persistent disk, local file data can be lost when the container is replaced.
5. The app uses Render's PORT environment variable automatically.

NOTE
The H2 console is disabled by default for deployment. The dashboard and API are served by the same Spring Boot app.
