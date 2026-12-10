# Agent notes

## Upstream automation

| Upstream | Kind | Intake | Release |
|---|---|---|---|
| thedjchi/Shizuku (`master`) | Fork source | `.github/workflows/upstream-watch.yml`, Mondays 05:17 UTC, compares the head with `.github/upstream-reviewed` | Manual |
| RikkaApps/Shizuku (`master`) | Fork source | Same workflow and file | Manual |

- Protected features: starting over wireless debugging, TCP and root; start on boot; watchdog recovery; pairing. CI cannot run these, so every change that touches them is checked on an emulator or device before merging, and releases stay manual.
- Agent run: none. A red Upstream watch run means new upstream commits. Review them, adopt single commits by pull request (never merge or rebase upstream wholesale), then update the hash in `.github/upstream-reviewed`.
- Recovery: run Upstream watch by hand (`workflow_dispatch`) after updating `.github/upstream-reviewed`.
- Pause: repository variable `UPSTREAM_WATCH_PAUSED` set to `true`.
- Releases go through `.github/workflows/app.yml` and need confirmation.
