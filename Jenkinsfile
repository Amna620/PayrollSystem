pipeline {
    agent any

    environment {
        DEPLOY_DIR = 'C:\\Deploy\\PayrollSystem'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat '''
                @echo off
                if exist out rmdir /s /q out
                mkdir out\\classes
                javac -encoding UTF-8 -cp "libraries\\*" -d out\\classes src\\forms\\*.java src\\model\\*.java || exit /b 1
                xcopy /e /i /y src\\forms\\images out\\classes\\forms\\images || exit /b 1
                '''
            }
        }

        stage('Test') {
            steps {
                bat '''
                @echo off
                mkdir out\\test
                javac -cp "out\\classes;libraries\\*" -d out\\test ci\\SmokeTest.java || exit /b 1
                java -Djava.awt.headless=true -cp "out\\classes;out\\test;libraries\\*" SmokeTest
                '''
            }
        }

        stage('Package') {
            steps {
                bat '''
                @echo off
                mkdir out\\dist\\lib
                jar --create --file out\\dist\\PayrollSystem.jar --main-class forms.Login -C out\\classes . || exit /b 1
                copy /y libraries\\*.jar out\\dist\\lib || exit /b 1
                (echo @echo off& echo cd /d "%%~dp0"& echo java -cp "PayrollSystem.jar;lib/*" forms.Login) > out\\dist\\run.bat
                '''
                archiveArtifacts artifacts: 'out/dist/**', fingerprint: true
            }
        }

        stage('Deploy') {
            steps {
                bat '''
                @echo off
                xcopy /e /i /y out\\dist "%DEPLOY_DIR%" || exit /b 1
                echo Deployed to %DEPLOY_DIR%
                '''
            }
        }
    }

    post {
        success { echo 'Pipeline successful: build, test, package and deploy done.' }
        failure { echo 'Pipeline failed: check the console output of the red stage.' }
    }
}
