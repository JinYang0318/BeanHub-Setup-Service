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
                git branch: 'master', url: 'https://github.com/JinYang0318/BeanHub-Setup-Service.git', credentialsId: 'github-pat'
            }
        }

        stage('Debug Workspace') {
            steps {
                echo "Listing workspace contents"
                bat 'dir'
                bat 'dir setup-service'
            }
        }

        stage('Build with Maven') {
            steps {
                dir('setup-service') {      // Go to folder containing pom.xml
                    bat 'mvn clean package -DskipTests'
                }
            }
        }

        stage('Build Docker Image') {
            steps {
                script {
                    // Build image with unique tag and also tag as 'latest'
                    bat "docker build -t %IMAGE_NAME%:%IMAGE_TAG% -t %IMAGE_NAME%:latest .\\setup-service"
                }
            }
        }
        stage('Deploy with Docker Compose') {
            steps {
                script {
                    // Go to Docker Compose folder, rebuild service, and start container
                    bat """
                    cd BeanHub-Docker
                    docker-compose down
                    docker-compose build %SERVICE_NAME%
                    docker-compose up -d %SERVICE_NAME%
                    """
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