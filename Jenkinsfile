pipeline{
    agent any;
    stages{
        stage("clean-up"){
            steps{
                sh "docker compose down || true"
            }
        }
        stage("Code"){
            steps{
                git url: "https://github.com/arpanelfranklin/Two-tier-Maven-app.git", branch: "main"
            }
        }
        stage("Docker build"){
            steps{
                sh "docker build -t two-tier-maven-app ."
            }
        }
        stage("Docker hub"){
            steps{
                withCredentials([usernamePassword(
                credentialsId: "dockerHubCreds",
                passwordVariable: "dockerHubPass",
                usernameVariable: "dockerHubUser"
                )]){
                    sh "docker login -u ${env.dockerHubUser} -p ${env.dockerHubPass}"
                    sh "docker image tag two-tier-maven-app ${env.dockerHubUser}/two-tier-maven-app"
                    sh "docker push ${env.dockerHubUser}/two-tier-maven-app"
                }
            }
        }
        stage("Deploy"){
            steps{
                sh "docker compose up -d --build"
            }
        }
    }
}
