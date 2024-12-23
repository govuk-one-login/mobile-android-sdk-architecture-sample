# Android SDK architecture sample

This project is a proof-of-concept and sample project demonstrating one way to architect an Android 
SDK.

The project has two features 'prove your identity' and 'developer settings'.

## Features and considerations

### Dependency injection

- Automatic dependency injection
- Self contained dependency graph
- No requirement to use Hilt in the host app
- Ability to inject objects from the host app

### Public API

- Compose based UI APIs
- Ability to call SDK functions outside of Compose
- Encapsulation of implementation details

### Navigation
- Self contained navigation
- Feature modules contribute themselves to navigation graph

## Architecture

For details about the architecture, see [ARCHITECTURE.md].

## Usage

### To initialise the SDK

```kotlin
// The SDK needs an HTTP client
val authenticatedHttpClient = CustomAuthenticatedHttpClient()

// The application must first initialise an instance of the SDK
val sdkSingleton = Sdk.createInstance().apply {
    // This instance can be used to access some useful functions
    clearData()
}

@Composable
fun MyComposable() {
    // Initialise the local SDK state
    val sdkComponent = rememberSdkComponent(
        sdkSingleton = sdkSingleton,
        authenticatedHttpClient = authenticatedHttpClient,
    )
}
```

### To include the 'prove your identity' card

```kotlin
@Composable
fun MyComposable() {
    ProveIdentityCard(
        sdkComponent = sdkComponent,
    )
}
```


## Sample

Start at the `:app` module to see an example of how to use the SDK.


[ARCHITECTURE.md]: ARCHITECTURE.md


