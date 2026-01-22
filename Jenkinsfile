pipeline {
    agent any

    parameters {
        choice(
            name: 'RUN_MODE',
            choices: ['local', 'remote'],
            description: 'Execution mode'
        )
    }

    tools {
        jdk 'JDK 17 file Path'
        maven 'Maven'
    }

    stages {

        stage('Checkout Code') {
            steps {
                echo 'Code already checked out by Jenkins SCM'
            }
        }

        stage('Start Selenium Grid') {
            when {
                expression { params.RUN_MODE == 'remote' }
            }
            steps {
                bat 'docker-compose down'
                bat 'docker-compose up -d'
            }
        }

        stage('Run Tests') {
            steps {
                bat """
                    mvn clean test ^
                    -DrunMode=${params.RUN_MODE}
                """
            }
        }
    }

    post {
        always {
            script {
                if (params.RUN_MODE == 'remote') {
                    bat 'docker-compose down'
                }
            }
            archiveArtifacts artifacts: 'target/**', fingerprint: true
        }
    }
}
