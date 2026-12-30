pipeline {
    agent any
    stages {
        stage('Build') {
            steps {
                dir('backend') { sh 'mvn -B clean install -DskipTests' }
            }
        }
        stage('Test') {
            steps {
                dir('backend') { sh 'mvn -B test' }
            }
        }
        stage('SonarQube') {
            environment { SONAR_TOKEN = credentials('sonar-token') }
            steps {
                dir('backend') {
                    sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar -Dsonar.host.url=http://localhost:9000'
                }
            }
        }
        stage('Archive') {
            steps { archiveArtifacts artifacts: 'backend/target/*.jar', fingerprint: true }
        }
        stage('Docker Deploy') {
            steps { sh 'docker compose -p 4fintech3-sarra-elkamel up -d --build' }
        }
        stage('Check App') {
            steps {
                sh 'curl --fail --retry 20 --retry-delay 5 --retry-all-errors http://localhost:8081/entreprise/all'
            }
        }
    }
}
