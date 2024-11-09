pipeline {
    agent any

    environment {
        SCANNER_HOME = tool 'SonarQube'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'karimkekli', credentialsId: 'gitjenkinss', url: 'https://github.com/5SIM3-G3-GestionStationSki/5SIM3-G3-GestionStationSki.git'
            }
        }
        
        stage('Build and Package') {
            steps {
                sh 'mvn clean package'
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
        
        stage('SonarQube Analysis + Jacoco') {
            steps {
             sh 'mvn clean org.jacoco:jacoco-maven-plugin:prepare-agent install'
                withSonarQubeEnv('SonarQubeToken') {
                    sh '''
                        $SCANNER_HOME/bin/sonar-scanner \
                        -Dsonar.projectKey=sonar-qube-analysi-kk \
                        -Dsonar.projectName=sonar-qube-analysi-kk \
                        -Dsonar.sources=src \
                        -Dsonar.java.binaries=target/classes
                    '''
                }
            }
        }
        
        stage('Nexus') {
            steps {
                echo 'Deploy to Nexus'
                sh 'mvn deploy -DaltDeploymentRepository=deploymentRepo::default::http://localhost:8081/repository/Station/'
            }
        }
        
        stage('Check Docker') {
            steps {
                sh 'docker --version'
            }
        }
        
        stage('Build Docker Image') {
            steps {
                script {
                    docker.withRegistry('https://index.docker.io/v1/', 'dockerhuub') {
                        sh 'docker rmi -f karimkekli/gestion-station-ski || true' // Supprime l'image existante si elle est présente
                        sh 'docker build -t karimkekli/gestion-station-ski -f Dockerfile .' // Recrée l'image Docker
                        sh 'docker push karimkekli/gestion-station-ski' // Pousse l'image vers Docker Hub
                    }
                }
            }
        }
        
        stage('Run Docker Compose') {
            steps {
                echo 'Starting Docker Compose services...'
                sh 'docker compose up -d' // lance les services en arrière-plan
            }
        }
        stage('Prometheus') {

            steps {



                sh 'docker start  prometheus'

            }

        }

        stage('Grafana') {

            steps {



                sh 'docker start  grafana'

            }

        }
    }

    post {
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
