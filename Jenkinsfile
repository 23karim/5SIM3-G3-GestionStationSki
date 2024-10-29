pipeline {
    agent any
 
    environment {
        SCANNER_HOME = tool 'SonarQube'  // Déclarer l'outil SonarQube Scanner
    }
 
    stages {
        stage('Checkout') {
            steps {
                // Récupérer le code du dépôt Git en spécifiant la branche
                git branch: 'karimkekli', credentialsId: 'GitHub-Credentials', url: 'https://github.com/5SIM3-G3-GestionStationSki/5SIM3-G3-GestionStationSki.git'
            }
        }
        stage('Build') {
            steps {
                // Commande pour nettoyer le projet
                sh 'mvn clean'
            }
        }
        stage('Compile') {
            steps {
                // Commande pour compiler le projet
                sh 'mvn compile'
            }
        }
        stage('Unit Tests and JaCoCo Coverage') {
            steps {
                echo 'Exécution des tests unitaires et génération du rapport JaCoCo...'
                // Exécution des tests unitaires avec JaCoCo
                sh 'mvn test'
                // Génération du rapport de couverture JaCoCo (si besoin)
                // Note: La génération du rapport JaCoCo peut être intégrée directement dans le `mvn test` si le plugin est configuré dans pom.xml
            }
        }
        stage('SonarQube Analysis') {
            steps {
                // Configuration de l'analyse SonarQube
                withSonarQubeEnv('SonarQubeToken') {
                    sh '''
                        $SCANNER_HOME/bin/sonar-scanner \
                        -Dsonar.projectKey=sonar-qube-analysis \
                        -Dsonar.projectName=sonar-qube-analysis \
                        -Dsonar.sources=src \
                        -Dsonar.java.binaries=target/classes \
                        -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                    '''
                }
            }
        }
    }
 
    post {
        always {
            echo 'Pipeline terminé, nettoyage...'
        }
        success {
            echo 'Pipeline exécuté avec succès !'
        }
        failure {
            echo 'Échec du pipeline.'
        }
    }
}

