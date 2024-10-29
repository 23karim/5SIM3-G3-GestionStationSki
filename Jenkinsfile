pipeline {
    agent any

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
        stage('SonarQube Analysis') {
            steps {
                script {
                    // Configuration de l'analyse SonarQube
                    def scannerHome = tool 'SonarQube Scanner' // Assurez-vous que SonarQube Scanner est configuré
                    withSonarQubeEnv('SonarQube Server') { // Utilisez l'ID que vous avez configuré pour SonarQube
                        sh "${scannerHome}/bin/sonar-scanner \
                            -Dsonar.projectKey=my_project_key \
                            -Dsonar.projectName='My Project' \
                            -Dsonar.projectVersion='1.0' \
                            -Dsonar.sources=src"
                    }
                }
            }
        }
        stage('Compile') {
            steps {
                // Commande pour compiler le projet
                sh 'mvn compile'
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

