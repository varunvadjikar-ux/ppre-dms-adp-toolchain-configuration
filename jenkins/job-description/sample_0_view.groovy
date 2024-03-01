listView('Sample Jobs') {
    description('ADP Toolchain Jenkins Sample Jobs')
    jobs {
        regex('Sample - .+')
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
