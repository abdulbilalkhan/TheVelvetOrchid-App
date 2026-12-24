# The Velvet Orchid Clinic — Customer App

Private Kotlin Multiplatform application for Android and iOS.

## Product scope
- Premium clinic dashboard with daily quote, approved patient testimonials/reviews, admin-managed promotional banners and featured services.
- Skin and hair assessment journeys with explicit consent and clear non-diagnostic language.
- Appointment requests (clinic confirms availability).
- Clinic Shop: product catalogue, wishlist, cart, order history, clinic collection and pay-at-clinic in Phase 1.
- AI assistant **Diva**, shown as a floating action button at the lower-left above bottom navigation.
- Patient profile, care-plan history, notifications, support and privacy controls.
- Product/offer/appointment deep links with website fallback.

## Architecture
- Kotlin Multiplatform + Compose Multiplatform shared UI.
- Shared domain/data/network layers; platform-specific camera, secure storage and permissions.
- Ktor Client, Koin and SQLDelight are planned integration choices.
- Backend is the authority for identity, authorisation, clinical records, catalogue, inventory and orders.

## Repositories
- [Admin](https://github.com/abdulbilalkhan/TheVelvetOrchid-Admin)
- [Backend](https://github.com/abdulbilalkhan/TheVelvetOrchid-Backend)
- [Database](https://github.com/abdulbilalkhan/TheVelvetOrchid-Database)

## Privacy principles
Patient data and media must never be committed to Git, embedded in the app, or served from public storage. Enforce server-side object-level authorisation on every patient resource. Never ship secrets in the app. AI observations are informational only, not a diagnosis or prescription.

## Development status
Initial repository foundation. Build verification, platform integration, automated tests and production security review are still required before release.
