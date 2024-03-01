job('Sample - (2a) Run the logger for a "Hello World" - with build agent') {
    label('maven')
    scm {
        git {
            remote {
                github("CRP/adp-toolchain-sample-java-hello-world", "https", "github.developer.allianz.io")
                credentials("git-token-credentials")
            }
            branch("master")
        }
    }
    steps {
        shell("mvn clean install")
        shell("mvn exec:java -Dexec.mainClass=\"com.allianz.toolchain.Hello\"")
    }
}

pipelineJob('Sample - (2b) Run the logger for a "Hello World" - with build agent from declarative Jenkinsfile') {
    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        github("CRP/adp-toolchain-sample-java-hello-world", "https", "github.developer.allianz.io")
                        credentials("git-token-credentials")
                    }
                    branch("refs/heads/master")
                }
                // Default configuration seems to be 'JenkinsFile' or 'pipeline'
                scriptPath("Jenkinsfile-Declarative")
            }
        }
    }
}
