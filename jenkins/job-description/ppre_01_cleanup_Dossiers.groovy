#!groovy

def proxy = System.getenv('http_proxy')
def no_proxy = System.getenv('no_proxy')

pipelineJob('PPRE Automation/ppre-cleanup-dossier') {
    displayName('PPRE DOSSIER CLEANUP - TOOL')
    parameters {
        stringParam('GIT_BRANCH', 'master', 'Branch Name')
        stringParam('Username', '', 'provide release name e.g. 1.0.0-beta1')
        stringParam('Password', '', 'provide release name e.g. 1.0.0-beta1')

    }

    // definition {
    //     cpsScm {
    //         scm {
    //             git {
    //                 remote {
    //                     github('realestate/DOCSatARE', 'https', 'github.developer.allianz.io')
    //                     credentials('git-token-credentials')
    //                 }
    //                 branch('master')
    //             }
    //         }
    //         scriptPath('adsr-bpl/Jenkinsfile-build')
    //     }
    // }
}
