pipeline {
    agent any

    environment {
        SERVICE_NAME = "setup-service"
        IMAGE_NAME = "setup-service"
        IMAGE_TAG = "${env.BUILD_NUMBER}"  // unique Docker tag per Jenkins build
    }

    stages {
        // 1️⃣ Checkout the code
        stage('Checkout Code') {
            steps {
                git branch: 'main', url: 'https://github.com/JinYang0318/BeanHub-Setup-Service.git'
            }
        }

        // 2️⃣ Build the Spring Boot project with Maven
        stage('Build with Maven') {
            steps {
                script {
                    dir('setup-service') {
                        bat 'mvn clean package -DskipTests'
                    }
                }
            }
        }

        // 3️⃣ Build Docker image
        stage('Build Docker Image') {
            steps {
                script {
                    // Tag image with both Jenkins build number and 'latest'
                    bat "docker build -t %IMAGE_NAME%:%IMAGE_TAG% -t %IMAGE_NAME%:latest .\\setup-service"
                }
            }
        }

        // 4️⃣ Deploy with Docker Compose
        stage('Deploy with Docker Compose') {
            steps {
                script {
                    bat """
                        cd BeanHub-Docker
                        docker-compose build %SERVICE_NAME%
                        docker-compose up -d %SERVICE_NAME%
                    """
                }
            }
        }
    }

    // 5️⃣ Post actions
    post {
        success {
            echo "setup-service built with Maven and deployed successfully via BeanHub-Docker Compose!"
        }
        failure {
            echo "Pipeline failed. Check Jenkins logs."
        }
    }
}