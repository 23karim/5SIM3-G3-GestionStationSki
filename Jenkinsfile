pipeline {
    agent any // Utilise n’importe quel agent disponible

    stages {
        stage('Checkout') {
            steps {
                // Récupérer le code du dépôt Git
                git branch: 'karimkekli', url: 'https://github.com/5SIM3-G3-GestionStationSki/5SIM3-G3-GestionStationSki.git'
            }
        }
        stage('Build') {
            steps {
                // Nettoyer les anciennes compilations
                sh 'mvn clean'
            }
        }
        stage('Compile') {
            steps {
                // Compiler le code source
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

