# The unnesting command substitutions workaround

Bash loses the error code of a nested command substitution (e.g. `exit 1` is ignored).  The workaround is to move the subshell out
and save the result in a variable.

See this example of a nested command substitution:

```bash
result=$(outer_command "$(inner_command)")
```

We can unnest it like so, and thus not lose exit codes:

```bash
__bp_var1=$(inner_command)
result=$(outer_command "$__bp_var1")
```

The engine does this by transforming the BAST tree before rendering.

```mermaid
graph TD;
    shellString0 --> shellString1
```

maps to

```mermaid
graph TD;
    internalNode --> variableDeclaration
    variableDeclaration --> id["i="]
    variableDeclaration --> shellString1
    internalNode --> shellString0
    shellString0 --> variableReference
    variableReference --> i["$i"]
```
