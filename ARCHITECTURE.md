# Architecture

## Gradle modules

The SDK is [modularised](https://developer.android.com/topic/modularization) by feature to enable 
the project to grow in a way that is sustainable and scalable, both in terms of maintenance cost and
build performance.

Gradle modules are separated into several categories:
- Main sdk modules
  - `sdk:public-api` - the public API visible to the host app.
  - `sdk:shared-api` - public API shared between the host app and SDK modules.
  - `sdk:internal` - depends on every module in the SDK to build the dependency graph.
- Feature modules
  - `features:<feature-name>:public-api` - public API (interfaces) for features of the sdk, visible to the host app.
  - `features:<feature-name>:internal-api` - shared contract within the SDK, for example the navigation graph that a feature hosts.
  - `features:<feature-name>:internal` - implementations for features.
- Library modules
  - `libraries:<library-name>` - low level utilities that do not have many dependencies.

### Separating API from implementation
- Separate feature modules into two modules: an abstract API module and an internal implementation module. Use dependency injection to supply implementations.
- Be mindful that not all feature APIs may be relevant to the consumer of the SDK. Split API modules into public and internal APIs.
- For library modules and low-level utilities, splitting the API and implementation may not always be necessary. However, make sure to use the internal visibility modifier whenever possible.

### Dependencies between modules

This diagram shows key dependencies between modules.

Note that not all modules and dependencies are displayed.

```mermaid
flowchart TD

    subgraph One Login app
      :app[one-login-app]
    end

    subgraph CRI Orchestrator
        subgraph sdk
            :sdk:public-api
            :sdk:internal
            :sdk:shared-api
        end

        subgraph features
            subgraph feature-a
                :features:feature-a:public-api
                :features:feature-a:internal-api
                :features:feature-a:internal
            end
            subgraph feature-b
                :features:feature-b:internal
            end
        end
        :app --> :sdk:public-api
        :sdk:public-api -- exposes --> :features:feature-a:public-api
        :sdk:public-api -- exposes --> :sdk:shared-api
        :sdk:public-api --> :sdk:internal
        
        :sdk:internal --> :features:feature-a:internal
        :sdk:internal --> :features:feature-b:internal

        :features:feature-a:internal --> :features:feature-a:internal-api
        :features:feature-a:internal --> :features:feature-a:public-api
        :features:feature-a:internal --> :sdk:shared-api

        :features:feature-b:internal --> :features:feature-a:internal-api
        :features:feature-b:internal --> :sdk:shared-api
    end
```