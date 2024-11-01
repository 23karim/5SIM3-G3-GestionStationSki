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

        stage('Run Unit Tests') {
            steps {
                // Exécuter les tests unitaires
                sh 'mvn test'
            }
        }

        stage('Run Mockito Tests') {
            steps {
                // Exécuter les tests Mockito spécifiquement
                sh 'mvn -Dtest=CourseServicesImplTestMockito test'
            }
        }
        
        stage('SonarQube Analysis') {
            steps {
                // Configuration de l'analyse SonarQube
                withSonarQubeEnv('SonarQubeToken') {
                    sh '''
                        $SCANNER_HOME/bin/sonar-scanner \
                        -Dsonar.projectKey=sonar-qube-analysi \
                        -Dsonar.projectName=sonar-qube-analysi \
                        -Dsonar.sources=src \
                        -Dsonar.java.binaries=target/classes
                    '''
                }
            }
        }

        stage('Package') {
            steps {
                // Commande pour créer le package
                sh 'mvn package'
            }
        }

        stage('Nexus') {
            steps {
                echo 'Deploy to Nexus'
                // Déployer le package sans exécuter les tests
                sh 'mvn deploy -DskipTests'
            }
        }

        stage('Docker Image Creation') {
            steps {
                echo 'Création de l’image Docker'
                // Création de l'image Docker
                sh 'sudo docker build -t karimkekli/karimkekligestionStation:1.0.0 .'
            }
        }

        stage('Docker Hub Push') {
            steps {
                echo 'Envoi de l’image vers Docker Hub'
                // Utiliser les informations d'identification du registre Docker
                docker.withRegistry('https://index.docker.io/v1/', 'dockerhebb') {
                    // Pousser l'image vers Docker Hub
                    sh 'sudo docker push karimkekli/karimkekligestionStation:1.0.0'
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
            mail to: 'karim.kekli2000@gmail.com',
                 subject: "Build Success: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                 body: "Le build a été exécuté avec succès !\n\nConsultez le [job ici](${env.JOB_URL})"
        }
        failure {
            echo 'Échec du pipeline.'
            mail to: 'karim.kekli2000@gmail.com',
                 subject: "Build Failed: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                 body: "Le build a échoué.\n\nConsultez le [job ici](${env.JOB_URL})"
        }
    }
}

