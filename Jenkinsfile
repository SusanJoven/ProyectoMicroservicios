
pipeline {
    agent any
    
    tools {
        // Ajusta estos nombres a como los tengas en tu Jenkins (si lo tuvieras)
        maven 'Maven-3.8.1'
        jdk 'JDK-17'
    }
    
    stages {
        stage('Compilar y Probar') {
            steps {
                echo 'Compilando el proyecto y ejecutando pruebas unitarias...'
                sh 'mvn clean test'
            }
        }
        
        stage('Análisis de Calidad (SonarQube)') {
            steps {
                echo 'Analizando código con SonarQube...'
                sh 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=paymentchain-parent'
            }
        }
        
        stage('Construir Imágenes Docker') {
            steps {
                echo 'Construyendo imágenes con Docker Compose...'
                sh 'docker-compose build'
            }
        }
    }
    
    post {
        always {
            echo 'Pipeline finalizado. Revisa los resultados.'
        }
    }
}