job('Sample - (1) create and publish a custom logger to your own Nexus') {
    label('maven')
    scm {
        git {
            remote {
                github("CRP/adp-toolchain-sample-java-logger", "https", "github.developer.allianz.io")
                credentials("git-token-credentials")
            }
            branch("master")
        }
    }
    steps {
        shell("mvn clean deploy")
    }
}
