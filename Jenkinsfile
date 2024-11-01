pipeline {
    agent any
 
    environment {
        SCANNER_HOME = tool 'SonarQube'  // Déclarer l'outil SonarQube Scanner
        DOCKERHUB_CREDENTIALS = credentials('dockerhebb') // Ajouter les identifiants Docker Hub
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
                sh 'mvn clean'
            }
        }
        stage('Compile') {
            steps {
                sh 'mvn compile'
            }
        }
        stage('Run Unit Tests') {
            steps {
                sh 'mvn test'
            }
        }
        stage('Run Mockito Tests') {
            steps {
                sh 'mvn -Dtest=CourseServicesImplTestMockito test'
            }
        }
        stage('SonarQube Analysis') {
            steps {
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
                sh 'mvn package'
            }
        }
        stage('Nexus') {
            steps {
                echo 'Deploy to Nexus'
                sh 'mvn deploy -DaltDeploymentRepository=deploymentRepo::default::http://localhost:8081/repository/Station/'
            }
        }
        stage('Docker Build and Push') {
            steps {
                script {
                    def dockerImage = "karimkekli/karimkekli-gestion-station-ski:latest" // Nom de l'image Docker
                    echo 'Building Docker image...'
                    
                    // Construire l'image Docker
                    sh "docker build -t ${dockerImage} ."
                    
                    echo 'Pushing Docker image to Docker Hub...'
                    docker.withRegistry('https://index.docker.io/v1/', 'DOCKERHUB_CREDENTIALS') {
                        sh "docker push ${dockerImage}"
                    }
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
                 body: "Le build a ete execute avec succes !\n\nConsultez le [job ici](${env.JOB_URL})"
        }
        failure {
            echo 'Échec du pipeline.'
            mail to: 'karim.kekli2000@gmail.com',
                 subject: "Build Failed: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                 body: "Le build a echoue.\n\nConsultez le [job ici](${env.JOB_URL})"
        }
    }
}

