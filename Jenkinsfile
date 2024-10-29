pipeline {
    agent any

    environment {
        SCANNER_HOME = tool 'SonarQube'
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
        }
        stage('SonarQube Analysis') {
            steps {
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

