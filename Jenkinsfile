pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'karimkekli', credentialsId: 'GitHub-Credentials', url: 'https://github.com/5SIM3-G3-GestionStationSki/5SIM3-G3-GestionStationSki.git'
            }
        }
        stage('Build') {
            steps {
                sh 'mvn clean'
            }
        }
        stage('SonarQube Analysis') {
            steps {
                script {
                    // Configuration de l'analyse SonarQube
                    def scannerHome = tool 'sonar-scanner' // Assurez-vous que le nom correspond à votre installation de Sonar Scanner
                    withSonarQubeEnv('SonarQubeToken') { // Utilisez l'ID configuré pour SonarQube
                        sh "${scannerHome}/bin/sonar-scanner \
                            -Dsonar.projectKey=GestionStationSki \
                            -Dsonar.projectName='Gestion de la Station de Ski' \
                            -Dsonar.projectVersion='1.0' \
                            -Dsonar.sources=src"
                    }
                }
            }
        }
        stage('Compile') {
            steps {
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

