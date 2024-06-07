#!groovy

def proxy = System.getenv('http_proxy')
def no_proxy = System.getenv('no_proxy')

pipelineJob('ppre-cleanup-dossier') {
    displayName('PPRE DOSSIER CLEANUP - TOOL')
    parameters {
        stringParam('GIT_BRANCH', 'master', 'Branch Name')
        stringParam('Username', '', 'provide user to access DMS')
        stringParam('Password', '', 'provide password to access DMS')
        stringParam('ID', '', 'provide ID of the dossier')
        //Application Helm Settings
        activeChoiceParam('LOB')
        {
            description('Line Of Business')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['Property JV','Debt','Indirect','Deal Direct Acquisition','Deal Direct Sales','Deal Indirect Acquisition','Deal Indirect Sales','Marcom','3P APAC']""")
            }
        }
        activeChoiceParam('STAGE')
        {
            description('Environment')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['DEV','SIT','UAT']""")
            }
        }
    }

    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        github('realestate/ppre-jenkins', 'https', 'github.developer.allianz.io')
                        credentials('git-token-credentials')
                    }
                    branch('main')
                }
            }
            scriptPath('ppre-opl/ARECleanUpToolMaven/Jenkinsfile-clean-up-dossier')
        }
    }
}
