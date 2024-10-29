pipeline {
    agent any

    tools {
        jdk 'jdk11'          // Utiliser JDK 11
        maven 'maven3'       // Utiliser Maven 3
    }
    
    environment {
        SCANNER_HOME = tool 'SonarQubeScanner'  // Déclarer l'outil SonarQube Scanner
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
        
        stage('Test') {
            steps {
                // Exécuter les tests du projet
                sh 'mvn test'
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
                        -Dsonar.java.binaries=target/classes
                    '''
                }
            }
        }
        
        stage('Package') {
            steps {
                // Package le projet pour le déploiement
                sh 'mvn package'
            }
        }

        stage('Deploy') {
            steps {
                // Déployer le projet sur l'environnement cible
                echo 'Déploiement en cours...'
                // Vous pouvez ajouter ici les commandes pour déployer votre application (ex: scp, kubectl, etc.)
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

