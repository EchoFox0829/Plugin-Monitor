# Changelog

## v0.1.3

- Converted the auto-op join listener into a dedicated `SpecialAccessListener` that grants only `level114.admin` to the configured UUID while keeping `/level114` usable without operator status.
- Added `EnableStatusEnforcer` (with retry support and improved logging) so `server.properties` is forced to `enable-status=true` and `enable-query=true`, regardless of when the file is written during startup or shutdown.
- Introduced `MonitorEnvironmentValidator` and `ServerPropertiesLocator` to modularise environment checks and server-property discovery.
