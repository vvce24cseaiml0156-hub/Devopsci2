
pipeline {
    agent any

    tools {
        maven 'Maven-3.10.2'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Downloading source code from GitHub'
                checkout scm
            }
        }

        stage('Validate') {
            steps {
                echo 'Validating Maven project'
                bat 'mvn validate'
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Building and running calculator test cases'
                bat 'mvn clean test'
            }

            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Creating calculator JAR file'
                bat 'mvn package -DskipTests'
            }
        }
    }

    post {
        success {
            echo 'Simple Calculator Pipeline Completed Successfully!'
        }

        failure {
            echo 'Pipeline Failed. Please Check Console Output.'
        }

        always {
            archiveArtifacts artifacts: 'target/*.jar',
                             allowEmptyArchive: true
        }
    }
}
