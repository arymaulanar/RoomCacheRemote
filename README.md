# RoomCacheRemote

This is an educational Android project that demonstrates how to build a modern, scalable, and maintainable application using a combination of Jetpack Compose, Room, Retrofit, and a RemoteMediator. The app fetches a list of Pokémon from the PokeAPI, caches them locally for offline access, and displays them in a paginated list.

## Features

*   **Offline-First Architecture:** The app is designed to work seamlessly with or without an internet connection. Data is always served from the local Room database, and the RemoteMediator is responsible for fetching new data from the network and keeping the local cache up-to-date.
*   **Pagination:** The app uses the Paging 3 library to efficiently load and display large lists of data.
*   **Clean Architecture:** The project is divided into multiple modules (app, data, domain, remote, cache) to promote separation of concerns and maintainability.
*   **Modern Android Development:** The app is built using the latest Android technologies, including:
    *   **Jetpack Compose:** for building the UI
    *   **Kotlin Coroutines and Flow:** for asynchronous programming
    *   **Hilt:** for dependency injection
    *   **Room:** for local data persistence
    *   **Retrofit:** for networking

## TODO

*   Integrate with Pokémon detail screen

## Disclaimer

This project is for educational purposes only and is not affiliated with Nintendo or The Pokémon Company.
