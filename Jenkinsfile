pipeline {
    agent any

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
                git branch: 'main',
                    url: 'https://github.com/SwapneelAi/Amazon.git'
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
                bat 'mvn test "-Dtestng.suiteXmlFile=src/test/resources/testng.xml"'
            }
        }

        stage('Cross Browser Testing') {
            parallel {

                stage('Chrome Testing') {
                    environment {
                        BROWSER = 'Chrome'
                    }
                    steps {
                        echo "Executing tests on ${env.BROWSER}"
                        bat 'mvn test'
                    }
                }

                stage('Firefox Testing') {
                    environment {
                        BROWSER = 'Firefox'
                    }
                    steps {
                        echo "Executing tests on ${env.BROWSER}"
                        bat 'mvn test'
                    }
                }

                stage('Edge Testing') {
                    environment {
                        BROWSER = 'Edge'
                    }
                    steps {
                        echo "Executing tests on ${env.BROWSER}"
                        bat 'mvn test'
                    }
                }
            }
        }
    }

    post {

        always {
            echo 'Pipeline execution completed'

            testNG reportFilenamePattern:
                '**/target/surefire-reports/testng-results.xml'

            archiveArtifacts artifacts:
                'test-output/screenshots/*.png',
                allowEmptyArchive: true

            publishHTML([
                allowMissing: true,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'test-output',
                reportFiles: 'ExtentReport_*/ExtentReport.html',
                reportName: 'ExtentReports',
                reportTitles: 'ExtentReports',
                useWrapperFileDirectly: true
            ])
        }

        success {
            echo 'Amazon Automation Pipeline PASSED!'
        }

        failure {
            echo 'Amazon Automation Pipeline FAILED!'
        }

        unstable {
            echo 'Amazon Automation Pipeline is UNSTABLE!'
        }

        cleanup {
            echo 'Pipeline cleanup completed'
        }
    }
}
