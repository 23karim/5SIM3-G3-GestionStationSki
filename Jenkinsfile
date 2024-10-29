pipeline {
    agent any

    environment {
        SCANNER_HOME = tool 'SonarQube'  // Déclarer l'outil SonarQube Scanner
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Récupérer le code du dépôt...'
                git branch: 'karimkekli', credentialsId: 'GitHub-Credentials', url: 'https://github.com/5SIM3-G3-GestionStationSki/5SIM3-G3-GestionStationSki.git'
            }
        }

        stage('Build') {
            steps {
                echo 'Nettoyage du projet...'
                sh 'mvn clean'
            }
        }

        stage('Compile') {
            steps {
                echo 'Compilation du projet...'
                sh 'mvn compile'
            }
        }

        stage('Artifact Construction') {
            steps {
                echo 'Construction de l\'artefact...'
                sh 'mvn package -Dmaven.test.skip=true -P test-coverage'
            }
        }

        stage('Unit Tests') {
            steps {
                echo 'Exécution des tests unitaires...'
                // Exécution des tests avec JaCoCo pour la couverture de code
                sh 'mvn org.jacoco:jacoco-maven-plugin:prepare-agent test'
            }
        }

        stage('Preparing the Static Tests: JaCoCo') {
            steps {
                echo 'Préparation des tests statiques et de la couverture de code...'
                // Génération du rapport de couverture JaCoCo sans modifier le `pom.xml`
                sh 'mvn org.jacoco:jacoco-maven-plugin:report'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Lancement de l\'analyse SonarQube...'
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

