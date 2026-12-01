# Logistics Delivery Manager — Task 4 (Retrofit REST API)

A Kotlin Android application built with Jetpack Compose and Material 3. This version combines local delivery management with a remote customer directory loaded through Retrofit.

## Task 4 requirements
- Kotlin response models: `CustomerResponse`, `CustomerDto`, `CustomerAddressDto`.
- Retrofit API service: `CustomerApiService`.
- Retrofit configuration: `RetrofitProvider`.
- Kotlin Coroutines: Retrofit `suspend` request and `viewModelScope`.
- Loading, success and error states: `RemoteCustomersState`.
- `LazyColumn`: remote customer list and local delivery list.
- API is accessed through `DeliveryRepository` and `LogisticsViewModel`; UI never calls Retrofit directly.

## REST API
Base URL: `https://dummyjson.com/`
Endpoint: `GET /users?limit=30`
The endpoint returns sample customer records including name, email, phone and address.

## Application features
- Dashboard with total, pending, in-transit and delivered counts.
- Local delivery creation and persistent Room storage.
- Delivery list with search and status filters.
- Delivery details, status updates, cancellation and deletion.
- Remote customer directory loaded from REST API.
- Import a remote customer into a new local delivery record.

## Architecture
`Compose UI → LogisticsViewModel → DeliveryRepository → Room DAO / Retrofit API → Local DB / REST API`

## Build and run
1. Open the project root in Android Studio.
2. Use JDK 17 and Android SDK 35.
3. Allow Gradle to sync and download dependencies.
4. Run the `app` configuration on an emulator or Android phone with internet access.

## GitHub
```bash
git init
git add .
git commit -m "Task 4: integrate Retrofit REST API"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/LogisticsManager.git
git push -u origin main
```
If you already have a remote repository, use its URL instead of adding a new one.

## Notes
This is a complete standalone project reconstruction using the known Logistics Manager feature set and package namespace. It does not contain your original screenshots or original source history.
