# Conspectus - Conference Management App

A modern conference management application built with Kotlin Multiplatform (Compose) and Ktor backend, featuring registration, scheduling, and interactive practice labs.

## Features

- **Multi-platform Support**: Web (Kotlin/JS), Android, and iOS
- **Conference Registration**: Multi-step form with Stripe integration
- **Schedule Management**: Interactive schedule with ICS calendar downloads
- **Speaker Profiles**: Speaker information and session details
- **Venue & Travel**: Location details, accommodation, and directions
- **Practice Lab**: 12 interactive Compose exercises for learning
- **Real-time Updates**: Live content loading and state management

## Tech Stack

### Frontend
- **Kotlin Multiplatform** 2.1.21
- **Compose Multiplatform** 1.8.2
- **Kotlin/JS IR** target (no Wasm)
- **Material 3** design system
- **Hash Router** for navigation

### Backend
- **Ktor** 3.2.2
- **Kotlin** 2.1.21
- **Stripe** integration for payments
- **SQLite** database (development)
- **Biweekly** for ICS calendar generation

### Shared
- **kotlinx.serialization** for DTOs
- **Multiplatform** data models

## Project Structure

```
Conspectus/
├── composeApp/                 # Frontend application
│   ├── src/
│   │   ├── commonMain/         # Shared Compose code
│   │   ├── jsMain/            # Web-specific code
│   │   │   ├── kotlin/
│   │   │   │   ├── router/    # Hash router implementation
│   │   │   │   ├── data/      # API client and content loader
│   │   │   │   ├── ui/        # UI components
│   │   │   │   │   ├── screens/   # Main screens
│   │   │   │   │   └── practice/  # Practice lab exercises
│   │   │   │   └── main.kt    # Entry point
│   │   │   └── resources/
│   │   │       ├── content/   # YAML configuration
│   │   │       ├── images/    # Static assets
│   │   │       └── assets.json
│   │   ├── androidMain/       # Android-specific code
│   │   └── iosMain/           # iOS-specific code
├── server/                    # Ktor backend
│   ├── src/main/kotlin/
│   │   └── Application.kt     # Main server application
│   └── src/main/resources/
│       └── application.yaml   # Server configuration
├── shared/                    # Shared DTOs and models
│   └── src/commonMain/kotlin/
│       └── dto/              # Data transfer objects
└── gradle/                   # Build configuration
    └── libs.versions.toml    # Dependency versions
```

## Setup Instructions

### Prerequisites

- **JDK 17** or later
- **Node.js** 18+ (for Kotlin/JS toolchain)
- **Gradle** 8.0+ (included in project)

### 1. Clone and Setup

```bash
git clone <repository-url>
cd Conspectus
```

### 2. Configure Environment Variables

Create a `.env` file in the project root (optional for development):

```bash
# Stripe Configuration
STRIPE_SECRET_KEY=sk_test_your_stripe_secret_key
STRIPE_PRICE_GENERAL=price_general_id
STRIPE_PRICE_STUDENT=price_student_id
STRIPE_PRICE_VOLUNTEER=price_volunteer_id
STRIPE_PRICE_VIP=price_vip_id
STRIPE_WEBHOOK_SECRET=whsec_your_webhook_secret

# URLs
SUCCESS_URL=http://localhost:8080/#/ticket
CANCEL_URL=http://localhost:8080/#/register

# Database (optional for development)
DATABASE_URL=jdbc:sqlite:conspectus.db
```

### 3. Add Conference Assets

1. **Images**: Place conference photos in `composeApp/src/jsMain/resources/images/conspectus/`
   - `hero/` - Hero images for homepage
   - `speakers/` - Speaker photos
   - `gallery/` - Event photos
   - `icons/` - App icons

2. **Content**: Edit `composeApp/src/jsMain/resources/content/conspectus.yaml` to customize:
   - Conference details (title, dates, location)
   - Registration form fields and options
   - Schedule sessions
   - Speaker information
   - Venue details
   - Navigation items

### 4. Run the Application

#### Start the Backend Server

```bash
./gradlew :server:run
```

The server will start on `http://localhost:9090`

#### Start the Frontend

```bash
./gradlew :composeApp:jsBrowserDevelopmentRun
```

The web app will be available at `http://localhost:8080`

### 5. Verify Installation

1. **Backend Health Check**: Visit `http://localhost:9090/health`
2. **Frontend**: Navigate to `http://localhost:8080`
3. **API Endpoints**: Test registration flow and ICS downloads

## Development

### Content Management

All user-facing content is configurable via YAML files:

- **Main Content**: `composeApp/src/jsMain/resources/content/conspectus.yaml`
- **Assets**: `composeApp/src/jsMain/resources/assets.json`

### Adding New Screens

1. Create screen component in `composeApp/src/jsMain/kotlin/ui/screens/`
2. Add route to `Router.kt`
3. Update navigation in `App.kt`
4. Add content configuration if needed

### Practice Lab Exercises

The Practice Lab includes 12 interactive exercises demonstrating:

1. **State & Saveable** - State hoisting and persistence
2. **Lists & Keys** - LazyColumn with stable keys
3. **Effects & Debounce** - LaunchedEffect and debouncing
4. **Custom Layout** - FlowRow implementation
5. **Animation** - Animated components
6. **Navigation & Restoration** - State preservation
7. **Theming/Slots** - Reusable components
8. **Interop (Web)** - iframe/video embedding
9. **Performance** - DerivedStateOf optimization
10. **Accessibility** - Semantics and keyboard navigation
11. **SnapshotFlow Bridge** - UI state to Flow conversion
12. **UI Test Hooks** - Data-test-id attributes

### API Development

The backend provides these endpoints:

- `POST /api/checkout` - Create Stripe checkout session
- `GET /api/registration/{sessionId}` - Get registration status
- `GET /api/sessions` - Get conference sessions
- `GET /api/speakers` - Get speaker information
- `GET /api/groups` - Get auxiliary groups
- `POST /stripe/webhook` - Handle Stripe webhooks
- `GET /ics/{sessionId}` - Generate ICS calendar files

## Stripe Integration

### Setup

1. Create a Stripe account and get API keys
2. Create products and price IDs in Stripe dashboard
3. Configure webhook endpoint: `http://your-domain.com/stripe/webhook`
4. Update environment variables with your keys

### Testing

Use Stripe test keys for development:
- Test card: `4242 4242 4242 4242`
- Expiry: Any future date
- CVC: Any 3 digits

## Deployment

### Frontend (Web)

```bash
./gradlew :composeApp:jsBrowserProductionRun
```

### Backend

```bash
./gradlew :server:build
java -jar server/build/libs/server-1.0.0.jar
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For questions or issues:
1. Check the documentation
2. Review the Practice Lab exercises
3. Open an issue on GitHub

## TODO(OWNER) Items

The following items need to be completed with actual content from the reference video:

1. **Registration Flow**: Update exact field labels and options from video
2. **Schedule Details**: Add specific session times and descriptions
3. **Speaker Information**: Include actual speaker photos and bios
4. **Venue Details**: Add real venue information and rates
5. **Content Localization**: Translate strings for international audiences

Replace `TODO(OWNER)` placeholders in the YAML configuration with actual content from your conference materials.