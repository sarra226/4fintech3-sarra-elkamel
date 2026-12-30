pipeline {
    agent any
    environment {
        KUBECONFIG = '/etc/rancher/k3s/k3s.yaml'
        BACK_IMAGE = 'sarraelkamel-4fintech3-gestionprojets:1.0.0'
        FRONT_IMAGE = 'sarraelkamel-4fintech3-frontend:1.0.0'
    }
    stages {
        stage('Build') {
            steps {
                dir('backend') { sh 'mvn -B clean install -DskipTests' }
            }
        }
        stage('Test') {
            steps {
                sh 'docker start mysql-dev'
                timeout(time: 3, unit: 'MINUTES') {
                    sh 'until docker exec mysql-dev mysqladmin ping -h 127.0.0.1 --silent; do sleep 3; done'
                }
                dir('backend') { sh 'mvn -B test' }
            }
            post { always { sh 'docker stop mysql-dev' } }
        }
        stage('SonarQube') {
            environment { SONAR_TOKEN = credentials('sousou') }
            steps {
                sh 'docker start sonarqube'
                timeout(time: 8, unit: 'MINUTES') {
                    sh 'until curl -s http://localhost:9000/api/system/status | grep -q UP; do sleep 5; done'
                }
                dir('backend') {
                    sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar -Dsonar.host.url=http://localhost:9000'
                }
                sh 'sleep 60'
            }
            post { always { sh 'docker stop sonarqube' } }
        }
        stage('Archive') {
            steps { archiveArtifacts artifacts: 'backend/target/*.jar', fingerprint: true }
        }
        stage('Docker Build') {
            steps {
                sh 'docker build -t $BACK_IMAGE backend'
                sh 'docker build -t $FRONT_IMAGE frontend'
            }
        }
        stage('Deploy Kubernetes') {
            steps {
                sh 'kubectl apply -f k8s/'
                sh 'kubectl rollout restart deployment/backend deployment/frontend'
                sh 'kubectl rollout status deployment/mysql --timeout=300s'
                sh 'kubectl rollout status deployment/backend --timeout=400s'
                sh 'kubectl rollout status deployment/frontend --timeout=120s'
            }
        }
        stage('Monitoring') {
            steps {
                sh 'docker compose -p 4fintech3-sarra-elkamel up -d prometheus grafana'
                sh 'docker compose -p 4fintech3-sarra-elkamel restart prometheus'
            }
        }
        stage('Check App') {
            steps {
                sh 'curl --fail --retry 20 --retry-delay 5 --retry-all-errors http://192.168.33.10:30081/entreprise/all'
                sh 'curl --fail --retry 20 --retry-delay 5 --retry-all-errors http://192.168.33.10:30080/api/entreprise/all'
            }
        }
    }
}
