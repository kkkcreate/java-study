#!/usr/bin/env bash
# 在仓库根目录执行 bash java-basic/run.sh 05-A 自测，另用 answer 05-A 单独查看解法。
set -euo pipefail
cd "$(dirname "$0")"
mode=${1:-practice}

# 看答案只读取源码。即使正在编辑的练习还不能编译，也可以单独查一道题。
if [[ "$mode" == answer ]]; then
    if [[ -z "${2:-}" ]]; then
        echo '请提供题号或标题，例如 05-A、Java31、"点菜 3" 或 19-B。' >&2
        exit 1
    fi
    awk -v key="$2" '
        FNR == 1 || /^}/ { show = 0 }
        /^[ ]*\/\/ (答案 |核对样例)/ {
            show = 0
            title = $0
            if (sub(/^[ ]*\/\/ 答案 /, "", title) && index(title " ", key " ") == 1) {
                path = FILENAME
                if (!sub(/^\.\.\//, "", path)) path = "java-basic/" path
                printf "\n%s:%d\n", path, FNR
                show = found = 1
            }
        }
        show { print }
        END { if (!found) exit 1 }
    ' src/*/*Answer.java ../java-labs/src/test/java/*/*AnswerTest.java || {
        echo "找不到答案 $2，请查阅 java-basic/README.md。" >&2
        exit 1
    }
    exit 0
fi

classes=$(mktemp -d)
trap 'rm -rf "$classes"' EXIT
# 参考实现和自己的练习分开编译，互不影响。
case "$mode" in
    answers|*Answer) exclude='*Practice.java' ;;
    *) exclude='*Answer.java' ;;
esac
find src -name '*.java' ! -name "$exclude" | sort > "$classes/sources"
javac --release 17 -encoding UTF-8 -d "$classes" @"$classes/sources"

run_class() {
    printf '\n[%s]\n' "$1"
    java -cp "$classes" "$1" "${@:2}"
}

case "$mode" in
    Java[0-9][0-9]|[0-9][0-9]-[A-Z])
        # 用练习标题开头的原题号或补充题号定位文件。
        while read -r source; do
            if grep -Fq "test(\"$mode " "$source"; then
                name=${source#src/}
                name=${name%.java}
                java "-Dstudy.exercise=$mode" -cp "$classes" "${name//\//.}"
                printf '查看本题参考答案  bash java-basic/run.sh answer %s\n' "$mode"
                exit 0
            fi
        done < "$classes/sources"
        printf '找不到题号 %s，请查阅 java-basic/README.md\n' "$mode" >&2
        exit 1
        ;;
    demos|practice|answers)
        while read -r source; do
            name=${source#src/}
            name=${name%.java}
            case "$mode:$name" in
                demos:*Demo|demos:BaseConversion|practice:*Practice|answers:*Answer)
                    run_class "${name//\//.}" </dev/null
                    ;;
            esac
        done < "$classes/sources"
        ;;
    *) run_class "$@" ;;
esac
