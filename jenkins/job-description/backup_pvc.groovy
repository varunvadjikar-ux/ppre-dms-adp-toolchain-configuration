env = System.getenv()

job('backup_storage_new') {
    displayName('Backup-Restore Storage of FCP Toolchain Services new')
    // 1. Move off 'master' (controller) onto a restricted worker agent
    label('linux-agent')

    scm {
        git {
            remote {
                github('AgileDeliveryPlatform/pvc-utils', 'https', 'github.developer.allianz.io')
                branch('master')
                credentials('git-token-credentials')
            }
        }
    }

    parameters {
        stringParam('data_center', '', '(optional) data center where the pvc is located; only used to construct restic repository name if `repo_name` is not specified')
        stringParam('project_name', env['NAMESPACE'] ?: '', 'namespace where the pvc is defined')
        stringParam('pvc_name', '', 'name of the pvc to back up')
        stringParam('backup_url', '', 'URL to backup repository storage\nAWS S3: \'s3:s3.amazonaws.com/YOUR_BACKUP_NAME\'\nAzure Blob Storage: \'azure:YOUR_STORAGE_CONTAINER:\' (mind the trailing \':\')')
        stringParam('repo_name', '', '(optional) if not specified, ${data_center}-${project_name} will be used as restic repository name')
        // 2. Enforce enumerated choices for command instead of free-form text
        choiceParam('command', ['backup', 'restore latest'], 'either "backup" or "restore latest" (case sensitive!)')
        stringParam('memory_limit', '2Gi', 'memory limit for the auxiliary pod (limit must be > 1Gi)')
        stringParam('aws_default_region', '', 'optional parameter to handle "301 response missing Location header"; e.g eu-central-1')
    }

    steps {
        // 3. Use a single-quoted string (no Groovy interpolation) + strict regex validation
        shell('''#!/bin/bash
set -euo pipefail

validate() {
    local name="$1"
    local val="$2"
    local pattern="$3"
    if [[ ! "$val" =~ $pattern ]]; then
        echo "ERROR: Invalid value for parameter '$name'" >&2
        exit 1
    fi
}

# Required parameters
validate "project_name" "${project_name:-}" '^[a-z0-9-]+$'
validate "pvc_name"     "${pvc_name:-}"     '^[a-z0-9-]+$'
validate "command"      "${command:-}"      '^(backup|restore latest)$'
validate "memory_limit" "${memory_limit:-}" '^[0-9]+(Mi|Gi)$'
# Supports restic s3: and azure: schemes without allowing shell metacharacters
validate "backup_url"   "${backup_url:-}"   '^(s3|azure):[a-zA-Z0-9._:/-]+$'

# Optional parameters (allow empty string or valid characters)
validate "data_center"        "${data_center:-}"        '^[a-zA-Z0-9._-]*$'
validate "repo_name"          "${repo_name:-}"          '^[a-zA-Z0-9._-]*$'
validate "aws_default_region" "${aws_default_region:-}" '^[a-z0-9-]*$'

exec ./run.sh --backup \\
    --data-center "${data_center:-}" \\
    --project "${project_name}" \\
    --pvc-name "${pvc_name}" \\
    --backup-url "${backup_url}" \\
    --repo-name "${repo_name:-}" \\
    --command "${command}" \\
    --memory-limit "${memory_limit}"
''')
    }

    wrappers {
        colorizeOutput()
        credentialsBinding {
            usernamePassword('git_user', 'git_password', 'git-token-credentials')
        }
        environmentVariables {
            env('HOME', '${WORKSPACE}')
            env('AWS_DEFAULT_REGION', '${aws_default_region}')
        }
    }
}
