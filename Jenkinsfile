pipeline {
    agent any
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

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
				echo "Selected Test Type: ${params.TEST_TYPE}"
                bat 'mvn test'
            }
        }
    }
    
    post {
        always {
            // Publish TestNG Results
            testNG reportFilenamePattern: '**/target/surefire-reports/testng-results.xml'

            // Archive Selenium Failure Screenshots
            archiveArtifacts artifacts: 'test-output/screenshots/*.png',
                             allowEmptyArchive: true

            // Publish ExtentReports HTML
            publishHTML([
                allowMissing: false,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'test-output',
                reportFiles: 'ExtentReport_*/ExtentReport.html',
                reportName: 'ExtentReports',
                reportTitles: 'ExtentReports',
                useWrapperFileDirectly: true
            ])
        }
    }
}
