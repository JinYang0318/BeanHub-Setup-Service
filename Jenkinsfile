pipeline {
    agent any

    parameters {
        string(name: 'SERVICE_NAME', defaultValue: 'setup-service', description: 'Service name in Docker Compose')
        string(name: 'IMAGE_TAG', defaultValue: '', description: 'Docker image tag (default: BUILD_NUMBER)')
    }

    environment {
        SERVICE_NAME = "${params.SERVICE_NAME}"
        IMAGE_NAME   = "${params.SERVICE_NAME}"
        IMAGE_TAG    = "${params.IMAGE_TAG ?: env.BUILD_NUMBER}" // default to Jenkins build number
    }

    stages {

        stage('Checkout Code') {
            steps {
                git branch: 'master', url: 'https://github.com/JinYang0318/BeanHub-Setup-Service.git', credentialsId: 'github-pat'
            }
        }

        stage('Build with Maven') {
            steps {
                dir('setup-service') {   // relative to workspace
                    echo "Building Maven project..."
                    // Use Maven Wrapper if available, else fallback to system Maven
                    bat 'mvnw.cmd clean package -DskipTests || mvn clean package -DskipTests'
                }
            }
        }

        stage('Build & Deploy Docker Service') {
            steps {
                dir('BeanHub-Docker') {   // relative path in workspace
                    echo "Rebuilding and deploying ${SERVICE_NAME}..."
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