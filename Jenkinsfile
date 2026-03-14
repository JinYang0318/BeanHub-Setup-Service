pipeline {
    agent any

    environment {
        SERVICE_NAME = "${params.SERVICE_NAME ?: 'setup-service'}"
        IMAGE_NAME   = "${params.SERVICE_NAME ?: 'setup-service'}"
        IMAGE_TAG    = "${params.IMAGE_TAG ?: env.BUILD_NUMBER}"  // default: Jenkins build number
    }

    parameters {
        string(name: 'SERVICE_NAME', defaultValue: 'setup-service', description: 'Service name in Docker Compose')
        string(name: 'IMAGE_TAG', defaultValue: '', description: 'Docker image tag (default: BUILD_NUMBER)')
    }

    stages {

        stage('Checkout Code') {
            steps {
                git branch: 'master',
                    url: 'https://github.com/JinYang0318/BeanHub-Setup-Service.git',
                    credentialsId: 'github-pat'
            }
        }

        stage('Build with Maven') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Build & Deploy Docker Service') {
            steps {
                dir('C:\\Users\\JY\\Desktop\\BeanHub\\BeanHub-Docker') {
                    echo "Rebuilding Docker image and deploying ${SERVICE_NAME}"
                    bat "docker-compose build %SERVICE_NAME%"
                    bat "docker-compose up -d --no-deps %SERVICE_NAME%"
                }
            }
        }

    }

    post {
        success {
            echo "${SERVICE_NAME} built and deployed successfully via Docker Compose!"
        }
        failure {
            echo "Pipeline failed. Check Jenkins console output for errors."
        }
    }
}