pipeline {
    agent any

    tools {
        maven 'Maven3'
    }
    triggers {
        cron('0 10 * * 1-5')
        pollSCM('H/5 * * * *')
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
