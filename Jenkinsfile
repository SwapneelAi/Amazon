pipeline {
    agent any

    parameters {
        choice(name: 'TEST_TYPE',
               choices: ['smoke', 'sanity', 'regression'],
               description: 'Select the type of automation testing')
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean test-compile'
            }
        }

        stage('Test') {
            steps {
                echo "Running ${params.TEST_TYPE} tests"
                catchError(buildResult: 'UNSTABLE', stageResult: 'FAILURE') {
                    bat "mvn surefire:test -Dtestng.suiteXmlFile=src/test/resources/testng-${params.TEST_TYPE}.xml"
                }
            }
        }
    }

    post {
        always {
            testNG reportFilenamePattern: '**/target/surefire-reports/testng-results.xml'

            archiveArtifacts artifacts: 'test-output/screenshots/*.png',
                             allowEmptyArchive: true

            publishHTML([
                allowMissing: true,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'test-output',
                reportFiles: 'ExtentReport_*/ExtentReport.html',
                reportName: 'ExtentReports',
                useWrapperFileDirectly: true
            ])
        }
    }
}