job('Sample - (4) Node.js and npm Sample') {
    label('nodejs')
    steps {
        shell("node -v")
        shell("npm -v")
        shell(
                """
mkdir --parents adp-test-sample
cd adp-test-sample
npm init --yes
npm publish --registry ${NEXUS_URL}/repository/npm-hosted/
""")
    }
}
