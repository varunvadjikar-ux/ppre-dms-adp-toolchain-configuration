#!groovy

def proxy = System.getenv('http_proxy')
def no_proxy = System.getenv('no_proxy')

pipelineJob('ppre-cleanup-dossier') {
    displayName('PPRE DOSSIER CLEANUP - TOOL')
    parameters {
        stringParam('GIT_BRANCH', 'master', 'Branch Name')
        stringParam('Username', '', 'provide release name e.g. 1.0.0-beta1')
        stringParam('Password', '', 'provide release name e.g. 1.0.0-beta1')
        //Application Helm Settings
        activeChoiceParam('LOB')
        {
            description('Line Of Business')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['Propery JV','Debt','Indirect','Deal Direct Acquisition','Deal Direct Sales','Deal Indirect Acquisition','Deal Indirect Sales','Marcom','3P APAC']""")
            }
        }
        activeChoiceParam('STAGE')
        {
            description('Environment')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['DEV','SIT']""")
            }
        }
    }

    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        github('realestate/DOCSatARE', 'https', 'github.developer.allianz.io')
                        credentials('git-token-credentials')
                    }
                    branch('master')
                }
            }
            scriptPath('adsr-bpl/Jenkinsfile-build')
        }
    }
}
