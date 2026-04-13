#!groovy

def proxy = System.getenv('http_proxy')
def no_proxy = System.getenv('no_proxy')

pipelineJob ('ppre-test-selenium-automation') {
    displayName('PPRE -  Test')

    parameters {

        stringParam('GIT_BRANCH', 'master', 'GitHub Branch name - for the Jenkins File - for Postman repository only')
        
           //parameter for cisl version
        activeChoiceParam('EXECUTION_ENVIRONMENT')
        {
            description('select application stage to be tested')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['SIT','UAT','PROD']""")
            }
        }

        //test suite selection
        activeChoiceParam('TEST_SUITE_NAME')
        {
            description('select Test Suite Name')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['ParallelTestExecution','Smoke_Indirect','Smoke_PropertyJV','PROD_TestExecution','Regression_PropertyJV_PROD','Regression_Indirect_PROD','Indirect_Regression_1','Indirect_Regression_2','Indirect_Regression_3','Indirect_Regression_4','Indirect_Regression_5','Indirect_Regression_6','Indirect_Regression_7','Indirect_Regression_8','PropertyJV_Regression_1','PropertyJV_Regression_2','PropertyJV_Regression_3','PropertyJV_Regression_4','PropertyJV_Regression_5','PropertyJV_Regression_6','PropertyJV_Regression_7','PropertyJV_Regression_8','PropertyJV_Regression_9','Regression_Indirect','Regression_PropertyJV']""")
            }
        }

         //test suite selection
        activeChoiceParam('BROWSER_TYPE')
        {
            description('select The browser for execution - Chrome / Edge')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['Chrome','Edge']""")
            }
        }
        
        //test suite selection
        /*activeChoiceParam('jiraTestCycleCreationFolderName')
        {
            description('select the JIRA Test Cycle Folder Name where to create the Test Cycle.')
            choiceType('SINGLE_SELECT')
            groovyScript {
                script("""return ['practice','inSprint']""")
            }
        }

        booleanParam("UPDATE_JIRA", true, "Check this box if JIRA Test cycle result needs to be updated")
        */
        
    }

definition {
		cpsScm {
			scm {
				git {
					remote {
						name("PPRE_SeleniumTestAutomation")
						github('realestate/PPRE_SeleniumTestAutomation', 'https', 'github.developer.allianz.io')
                        credentials("git-token-credentials")
					}
					branch("PPRE_SeleniumTestAutomation/\${GIT_BRANCH}")
				}
			}
			scriptPath("Jenkinsfile-PPRETestAutomation")
		}
	}
}
