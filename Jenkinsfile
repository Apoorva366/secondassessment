pipeline {
    agent any

    tools {
        jdk 'JDK 17'
        maven 'Maven-3.10'
    }

    stages {
        stage('SCM Synchronization') {
            steps {
                checkout scm
            }
        }

        stage('Static Verification') {
            steps {
                bat 'mvn -B validate'
            }
        }

        stage('Compilation and Testing') {
            steps {
                bat 'mvn -B clean package'
                junit '**/target/surefire-reports/*.xml'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn -B sonar:sonar'
                }
            }
        }
    }
}