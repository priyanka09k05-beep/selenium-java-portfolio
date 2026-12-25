pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    stages {
        stage('Run Selenium tests') {
            steps {
                sh 'mvn clean test -Dheadless=true'
                            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'

            archiveArtifacts artifacts: 'target/screenshots/*.png', allowEmptyArchive: true
        }
    }
}
