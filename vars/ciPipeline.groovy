def call(Map config = [:]) {
    pipeline {
        agent any
        options {
            timestamps()
        }
        environment {
            APP_NAME = "${config.appName ?: 'app'}"
        }
        stages {
            stage('Checkout') {
                steps {
                    checkout scm
                }
            }
            stage('Build') {
                steps {
                    script {
                        echoStep("Building ${env.APP_NAME}")
                        sh 'echo "Simulating build..."'
                    }
                }
            }
            stage('Test') {
                steps {
                    script {
                        echoStep("Running tests for ${env.APP_NAME}")
                    }
                    sh 'echo "Simulating tests..."'
                }
            }
            stage('Package') {
                steps {
                    sh 'mkdir -p build && echo "artifact" > build/artifact.txt'
                }
            }
        }
        post {
            success {
                echoStep("Pipeline succeeded for ${env.APP_NAME}")
            }
            failure {
                echoStep("Pipeline failed for ${env.APP_NAME}")
            }
            always {
                archiveArtifacts artifacts: 'build/**/*', allowEmptyArchive: true
            }
        }
    }
}



