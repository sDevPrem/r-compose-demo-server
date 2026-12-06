# remote_componse

Server side for the Remote Compose built with Ktor. It builds and serializes Remote Compose UI documents on the server and 
serves them to the [Android client](https://github.com/sDevPrem/r-compose-demo) over HTTP.

# Demo
https://github.com/user-attachments/assets/6ebacc9e-1f21-44c1-bae7-e7df2508750c

## Features
* **Server-Side Remote Compose Generation**: Constructs UI layouts and components dynamically on the backend and serializes them into Remote Compose payloads.
* **Action & State Support:** Supports server-defined interactions and dynamic data binding for interactive client screens.
* **State Holding**: Some components manage their internal States like adding Items or Timer

## 🛠️ Tech Stack
- **Server Framework:** [Ktor Server](https://ktor.io/)
- **Server-Driven UI:** [AndroidX Remote Compose](https://developer.android.com/jetpack/androidx/releases/compose-remote) (`androidx.compose.remote`)

## Building & Running
To build or run the project, use one of the following tasks:

* Run the [main](src/main/kotlin/main.kt) function.

If the server starts successfully, you'll see the following output:
```
2024-12-04 14:32:45.584 [main] INFO  Application - Application started in 0.303 seconds.
2024-12-04 14:32:45.682 [main] INFO  Application - Responding at http://0.0.0.0:8080
```

## Resources:
* https://github.com/deanalvero/remotecomposeplayer-cmp
* https://github.com/armcha/remotecompose