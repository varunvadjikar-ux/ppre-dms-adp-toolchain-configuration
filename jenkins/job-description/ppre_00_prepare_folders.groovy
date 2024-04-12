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
