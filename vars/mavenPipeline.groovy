def call(Map config) {
  pipeline {
    agent any
    stages {
      stage('Checkout') {
        steps {
          git branch: config.branch, url: config.repo
        }
      }
      stage('Build') {
        steps {
          dir(config.dir) {
            sh 'mvn -B clean compile'
          }
        }
      }
      stage('Test') {
        steps {
          dir(config.dir) {
            sh 'mvn -B test'
          }
        }
      }
      stage('Package') {
        steps {
          dir(config.dir) {
            sh 'mvn -B package -DskipTests'
          }
        }
      }
    }
  }
}
