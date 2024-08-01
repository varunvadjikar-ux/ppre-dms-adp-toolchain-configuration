#!groovy

folder('PPRE-Automation') {
    displayName('PPRE-Automation')
    description('PPRE Automation Jobs to deploy, maintain and initialize PPRE Jobs')
}

listView('PPRE Automation') {
    description('PPRE Automation Jobs to deploy, maintain and initialize PPRE')
    recurse()
    jobs {
        name('ppre-restart')
        name('ppre-cleanup-dossier')
    }
    columns {
        status()
        weather()
        name()
        lastSuccess()
        lastFailure()
        lastDuration()
        buildButton()
    }
}
listView("PPRE Testing") {
    description('PPRE Testing Jobs')
    recurse()
    jobs {
        name('ppre-test-selenium-automation')
        regex("(ppre-test-.*)")
    }
    columns {
        status()
        weather()
        name()
        lastSuccess()
        lastFailure()
        lastDuration()
        buildButton()
    }
}
