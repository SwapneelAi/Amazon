pipeline {
    agent any
    
    environment {
    BROWSER = 'Chrome'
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
		stage('Display Configuration') {
			steps {
				echo "Browser: ${env.BROWSER}"
				echo "Environment: ${env.ENVIRONMENT}"
				echo "Application URL: ${env.APP_URL}"
    			}
		}

        stage('Checkout') {
			steps {
				git branch: 'main',
				url: 'https://github.com/SwapneelAi/Amazon'
				}
			}

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Parallel Test Execution') {
            parallel {

            stage('Smoke Testing') {
            steps {
                echo 'Executing Smoke Tests'
                bat 'mvn test -Dtestng.suiteXmlFile=src/test/resources/testng-smoke.xml'
            }
        }

        stage('Sanity Testing') {
            steps {
                echo 'Executing Sanity Tests'
                bat 'mvn test -Dtestng.suiteXmlFile=src/test/resources/testng-sanity.xml'
            }
        }

        stage('Regression Testing') {
            steps {
	                echo 'Executing Regression Tests'
	                bat 'mvn test -Dtestng.suiteXmlFile=src/test/resources/testng-regression.xml'
            			}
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