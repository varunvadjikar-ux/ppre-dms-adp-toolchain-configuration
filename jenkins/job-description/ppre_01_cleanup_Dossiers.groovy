#!groovy

def proxy = System.getenv('http_proxy')
def no_proxy = System.getenv('no_proxy')

pipelineJob('ppre-cleanup-dossier') {
    displayName('PPRE DOSSIER CLEANUP - TOOL')
    parameters {
        stringParam('GIT_BRANCH', 'master', 'Branch Name')
        stringParam('Username', '', 'provide release name e.g. 1.0.0-beta1')
        stringParam('Password', '', 'provide release name e.g. 1.0.0-beta1')

        activeChoiceParam('LOB')
        {
            description('select LOB')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['Property JV','Marcom']""")
            }
        }
        activeChoiceParam('STAGE')
        {
            description('select Stage')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['DEV','SIT']""")
            }
        }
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
