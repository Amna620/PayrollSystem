pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/Amna620/PayrollSystem.git'
            }
        }

        stage('Build') {
            steps {
                sh 'ant clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'ant test || true'
            }
        }

        stage('Static Analysis') {
            steps {
                sh '''
                curl -L -o checkstyle.jar https://github.com/checkstyle/checkstyle/releases/download/checkstyle-10.17.0/checkstyle-10.17.0-all.jar
                curl -L -o sun_checks.xml https://raw.githubusercontent.com/checkstyle/checkstyle/master/src/main/resources/sun_checks.xml
                java -jar checkstyle.jar -c sun_checks.xml src/**/*.java || true
                '''
            }
        }
    }

    post {
        always {
            echo 'Build finished — console output me stages ka result dekho.'
        }
    }
}