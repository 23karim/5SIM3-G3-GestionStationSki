pipeline {

    agent any
 
    environment {

        SONARQUBE_TOKEN = credentials('tokenSonarQube')

    }
 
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

        stage('Compile') {

            steps {

                sh 'mvn compile'

            }

        }

        stage('SonarQube Analysis') {

            steps {

                withSonarQubeEnv('SonarQube') {

                    sh 'mvn sonar:sonar -Dsonar.login=$SONARQUBE_TOKEN'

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

 
