pipeline {
  agent any
  environment {
    MAVEN_OPTS = '-Xmx1024m'
    ARTIFACTORY = credentials('artifactory-credentials-id')
    SONAR_TOKEN = credentials('sonar-token')
    TOMCAT_USER = credentials('tomcat-credentials') // must store as username/password in Jenkins
    TOMCAT_URL = 'http://tomcat-host:8080/manager/text'
  }

  stages {
    stage('Checkout') { steps { checkout scm } }

    stage('Build & Unit Test') {
      steps {
        sh 'mvn clean verify -DskipITs=false'
      }
      post {
        always {
          junit '**/target/surefire-reports/*.xml'
          jacoco(execPattern: '**/target/jacoco.exec', classPattern: '**/target/classes', sourcePattern: 'src/main/java')
        }
      }
    }

    stage('Sonar') {
      steps {
        echo 'Run sonar (placeholder)'
        // sh "mvn sonar:sonar -Dsonar.login=${env.SONAR_TOKEN}"
      }
    }

    stage('Package') { steps { sh 'mvn -DskipTests package' } }

    stage('Publish to Artifactory') {
      steps {
        echo 'Deploying artifact to Artifactory (requires settings.xml configured)'
        sh 'mvn -DskipTests deploy'
      }
    }

    stage('Deploy to Tomcat') {
      steps {
        script {
          // Uses Tomcat Manager text API to deploy (requires manager-script user)
          sh """curl -u ${TOMCAT_USER_USR}:${TOMCAT_USER_PSW} -T target/persona-web-ci.war "${TOMCAT_URL}/deploy?path=/&update=true"""
        }
      }
    }
  }

  post {
    success { echo 'Pipeline succeeded' }
    failure { echo 'Pipeline failed' }
  }
}
