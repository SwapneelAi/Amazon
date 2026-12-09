pipeline {
    agent any
    
    // Testing GitHub Webhook Trigger 
    // Added Webhook into git


	// Testing Jenkins Poll SCM trigger
	triggers {
        pollSCM('H/5 * * * *')
    }

    environment {
        ENVIRONMENT = 'QA'
        APP_URL = 'https://www.amazon.in/'
    }

    parameters {
        choice(
            name: 'TEST_TYPE',
            choices: ['Smoke', 'Regression', 'Sanity'],
            description: 'Select the type of automation testing'
        )
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Display Configuration') {
            steps {
                echo "Environment: ${env.ENVIRONMENT}"
                echo "Application URL: ${env.APP_URL}"
            }
        }

        stage('Build') {
            steps {
                bat 'mvn -B clean compile'
            }
        }

        stage('Cross Browser Testing') {
            parallel {

                stage('Chrome Testing') {
                    environment { BROWSER = 'Chrome' }
                    steps { script { runTests() } }
                }

                stage('Firefox Testing') {
                    environment { BROWSER = 'Firefox' }
                    steps { script { runTests() } }
                }

                stage('Edge Testing') {
                    environment { BROWSER = 'Edge' }
                    steps { script { runTests() } }
                }
            }
        }
    }

    post {
        always   { echo 'Pipeline execution completed' }
        success  { echo 'Amazon Automation Pipeline PASSED!' }
        failure  { echo 'Amazon Automation Pipeline FAILED!' }
        unstable { echo 'Amazon Automation Pipeline is UNSTABLE!' }
        cleanup  { echo 'Pipeline cleanup completed' }
    }
}

def runTests() {
    def suite = "testng-${params.TEST_TYPE.toLowerCase()}.xml"

    ws("${env.WORKSPACE}_${env.BROWSER}") {
        checkout scm
        echo "Executing ${params.TEST_TYPE} tests on ${env.BROWSER}"

        catchError(buildResult: 'UNSTABLE', stageResult: 'FAILURE') {
            bat "mvn -B clean test -Dtestng.suiteXmlFile=src/test/resources/${suite} -Dheadless=true"
        }

        junit allowEmptyResults: true, testResults: 'target/surefire-reports/TEST-*.xml'

        archiveArtifacts artifacts: 'test-output/screenshots/*.png', allowEmptyArchive: true

        publishHTML([
            allowMissing: true,
            alwaysLinkToLastBuild: true,
            keepAll: true,
            reportDir: 'test-output',
            reportFiles: 'ExtentReport_*/ExtentReport.html',
            reportName: "ExtentReports-${env.BROWSER}",
            useWrapperFileDirectly: true
        ])
    }
}