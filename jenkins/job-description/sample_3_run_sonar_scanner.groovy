job('Sample - (3) Run a Sonar Scanner') {
    label('nodejs')
    scm {
        git {
            remote {
                github("CRP/adp-toolchain-sample-sonar", "https", "github.developer.allianz.io")
                credentials("git-token-credentials")
            }
            branch("master")
        }
    }
    steps {
        shell("echo 'Starting sonar-scanner in next step'")
    }
    steps {
        sonarRunnerBuilder {
            properties("sonar.projectKey=my:project\nsonar.sources=./")
            sonarScannerName("sonar-scanner-wrapper")
        }
    }
    wrappers {
        sonarBuildWrapper {
            installationName(null)
        }
    }
}
