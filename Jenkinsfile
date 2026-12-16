pipeline {
    agent any

    tools {
        // These names must match Manage Jenkins > Tools
        jdk 'JDK17'
        maven 'Maven3'
    }

    triggers {
        pollSCM('H/5 * * * *')   // check GitHub for new commits every 5 minutes
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Compile') {
            steps { run 'mvn -B clean test-compile' }
        }
        stage('Run Login Tests') {
            steps { run 'mvn -B test -Dheadless=true' }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/junitreports/*.xml'
            archiveArtifacts allowEmptyArchive: true,
                artifacts: 'target/surefire-reports/**, target/screenshots/**'
        }
        success { echo 'All login tests passed' }
        failure { echo 'Build failed - check the report and screenshots' }
    }
}

def run(String cmd) {
    if (isUnix()) { sh cmd } else { bat cmd }
}
