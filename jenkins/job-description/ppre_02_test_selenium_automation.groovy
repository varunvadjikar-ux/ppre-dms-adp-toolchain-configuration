#!groovy

def proxy = System.getenv('http_proxy')
def no_proxy = System.getenv('no_proxy')

pipelineJob ('ppre-test-selenium-automation') {
    displayName('PPRE -  Test')

    parameters {

        stringParam('GIT_BRANCH_JENKINSFILE', 'master', 'GitHub Branch name - for the Jenkins File - for Postman repository only')
        gitParameter {
            name('GIT_BRANCH')
            description('GitHub Branch name - Automation scripts to be executed.')
            defaultValue('master')
            branchFilter('.*')
            tagFilter('.*')
            selectedValue('DEFAULT')
            sortMode('ASCENDING_SMART')
            type('PT_BRANCH')
            branch('')
            useRepository('https://github.developer.allianz.io/realestate/PPRE_TestAutomation.git')
            quickFilterEnabled(false)
            
        }
        
           //parameter for cisl version
        activeChoiceParam('EXECUTION_ENVIRONMENT')
        {
            description('select application stage to be tested')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['SIT','TEST']""")
            }
        }

        //test suite selection
        activeChoiceParam('TEST_SUITE_NAME')
        {
            description('select Test Suite Name')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['Regression','Smoke']""")
            }
        }
        
        //test suite selection
        activeChoiceParam('jiraTestCycleCreationFolderName')
        {
            description('select the JIRA Test Cycle Folder Name where to create the Test Cycle.')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['practice','inSprint']""")
            }
        }

        booleanParam("UPDATE_JIRA", true, "Check this box if JIRA Test cycle result needs to be updated")

        
    }

definition {
		cpsScm {
			scm {
				git {
					remote {
						name("PPRE_TestAutomation")
						github('realestate/PPRE_TestAutomation', 'https', 'github.developer.allianz.io')
                        credentials("git-token-credentials")
					}
					branch("PPRE_TestAutomation/\${GIT_BRANCH}")
				}
			}
			scriptPath("Jenkinsfile-ADSRTestAutomation")
		}
	}
    disabled(false)
    configure {
    it / 'properties' / 'com.coravy.hudson.plugins.github.GithubProjectProperty' {
        'projectUrl'('https://github.developer.allianz.io/realestate/PPRE_TestAutomation.git')
        displayName()
        }   
    }
}