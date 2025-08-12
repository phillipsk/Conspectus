# Video Parity Checklist

This document tracks the implementation of features and content from the reference video `cooljc2025registrationsample.mp4`.

## Registration Flow

### Step 1: Attendee Information
- [ ] **First Name** field
- [ ] **Last Name** field  
- [ ] **Email Address** field
- [ ] **Phone Number** field
- [ ] **Organization** field (optional)
- [ ] **Role/Title** field (optional)

### Step 2: Ticket Selection
- [ ] **General Admission** option
- [ ] **Student** option
- [ ] **Volunteer** option
- [ ] **VIP** option
- [ ] Price display for each option
- [ ] Ticket type description

### Step 3: Add-ons
- [ ] **Dietary Restrictions** dropdown
  - [ ] None
  - [ ] Vegetarian
  - [ ] Vegan
  - [ ] Gluten-Free
  - [ ] Dairy-Free
  - [ ] Other
- [ ] **T-Shirt Size** dropdown
  - [ ] XS, S, M, L, XL, XXL
- [ ] **Accessibility Needs** text field
- [ ] **Additional Notes** text area

### Step 4: Survey
- [ ] **"How did you hear about this event?"** question
- [ ] **Social Media** option
- [ ] **Email Newsletter** option
- [ ] **Word of Mouth** option
- [ ] **Website** option
- [ ] **Other** option with text field
- [ ] **Additional Comments** field

### Step 5: Review
- [ ] Summary of all entered information
- [ ] **Edit** buttons for each section
- [ ] **Total Cost** display
- [ ] **Terms and Conditions** checkbox
- [ ] **Privacy Policy** checkbox
- [ ] **Photo Consent** checkbox

### Step 6: Payment
- [ ] **Stripe Checkout** integration
- [ ] **Success URL** redirect to ticket page
- [ ] **Cancel URL** redirect back to registration

## Navigation

### Main Navigation Items
- [ ] **Home** - Hero section with registration CTA
- [ ] **Register** - Multi-step registration form
- [ ] **Schedule** - Conference agenda with ICS downloads
- [ ] **Speakers** - Speaker profiles and bios
- [ ] **Venue & Travel** - Location and accommodation info
- [ ] **Wi-Fi** - Network credentials and instructions
- [ ] **Groups** - Auxiliary group information
- [ ] **My Ticket** - Registration status and receipt
- [ ] **Feedback** - Post-event survey
- [ ] **Practice Lab** - Interactive Compose exercises

## Content Elements

### Conference Information
- [ ] **Conference Title**: "Region 1 2025"
- [ ] **Subtitle**: "Connecticut Conference"
- [ ] **Dates**: "November 14-15, 2025"
- [ ] **Location**: "Connecticut"

### Schedule Details
- [ ] **Friday Sessions**
  - [ ] Registration & Welcome (8:00-9:00)
  - [ ] Opening Keynote (9:00-10:30)
  - [ ] Morning Break (10:30-11:00)
  - [ ] Technical Session A (11:00-12:30)
  - [ ] Lunch (12:30-14:00)
  - [ ] Afternoon Worship (14:00-15:00)
  - [ ] Panel Discussion (15:30-17:00)
  - [ ] Evening Main Worship (19:00-20:30)

- [ ] **Saturday Sessions**
  - [ ] Morning Devotion (8:00-9:00)
  - [ ] Workshop Session (9:30-11:00)
  - [ ] Morning Break (11:00-11:30)
  - [ ] Technical Session B (11:30-13:00)
  - [ ] Lunch (13:00-14:30)
  - [ ] Afternoon Worship (14:30-15:30)
  - [ ] Closing Session (16:00-17:30)
  - [ ] Evening Main Worship (19:00-20:30)

### Speaker Information
- [ ] **Dr. Jane Smith** - Chief Technology Officer
- [ ] **Prof. John Doe** - Professor of Computer Science
- [ ] **Sarah Johnson** - Senior Software Engineer
- [ ] **Michael Brown** - Research Director

### Venue Details
- [ ] **Venue Name**: "Connecticut Conference Center"
- [ ] **Address**: "123 Main Street, Hartford, CT 06101"
- [ ] **Phone**: "(860) 555-0123"
- [ ] **Email**: "info@ctconferencecenter.com"
- [ ] **Website**: "https://ctconferencecenter.com"
- [ ] **Standard Rate**: "$199/night"
- [ ] **Group Rate**: "$179/night"
- [ ] **Parking**: "Free on-site parking"

### Wi-Fi Information
- [ ] **Network Name**: "Conspectus2025"
- [ ] **Password**: "Region1Conf2025!"
- [ ] **Note**: "Captive portal may appear - click 'Connect' to proceed"

### Auxiliary Groups
- [ ] **Youth Group** - Special sessions for young attendees
- [ ] **Music Ministry** - Worship music and performances
- [ ] **Outreach** - Community service projects
- [ ] **Women's Ministry** - Women's fellowship sessions
- [ ] **Men's Ministry** - Men's fellowship sessions
- [ ] **Ministers** - Special sessions for ministry leaders

## Technical Implementation

### Frontend Features
- [ ] **Hash Router** with deep linking
- [ ] **Content Loading** from YAML/JSON
- [ ] **Form Validation** per step
- [ ] **State Management** with rememberSaveable
- [ ] **API Integration** with typed fetch
- [ ] **ICS Calendar** generation and download
- [ ] **Responsive Design** for mobile/desktop

### Backend Features
- [ ] **Ktor Server** with CORS support
- [ ] **Stripe Integration** for payments
- [ ] **Webhook Handling** for payment confirmation
- [ ] **Database Storage** for registrations
- [ ] **ICS Generation** using Biweekly library

### Practice Lab Exercises
- [ ] **State & Saveable** - Counter with persistence
- [ ] **Lists & Keys** - Editable todo list
- [ ] **Effects & Debounce** - Search with debouncing
- [ ] **Custom Layout** - FlowRow implementation
- [ ] **Animation** - Progress indicators
- [ ] **Navigation & Restoration** - State preservation
- [ ] **Theming/Slots** - Reusable AppCard
- [ ] **Interop (Web)** - iframe embedding
- [ ] **Performance** - DerivedStateOf optimization
- [ ] **Accessibility** - Semantics and keyboard nav
- [ ] **SnapshotFlow Bridge** - UI state to Flow
- [ ] **UI Test Hooks** - Data-test-id attributes

## TODO(OWNER) Items

The following items require actual content from the video:

1. **Exact Field Labels**: Update registration form labels to match video exactly
2. **Specific Options**: Add exact dropdown options from video
3. **Pricing Information**: Include actual ticket prices
4. **Session Details**: Add specific session descriptions and speaker assignments
5. **Venue Photos**: Include actual venue images
6. **Speaker Photos**: Add real speaker headshots
7. **Branding Elements**: Include conference logo and colors
8. **Legal Text**: Add actual terms, privacy policy, and code of conduct
9. **Contact Information**: Include real contact details
10. **Social Media Links**: Add actual social media presence

## Status

- [x] **Basic Structure** - App framework and navigation
- [x] **Registration Flow** - Multi-step form implementation
- [x] **Content System** - YAML-based configuration
- [x] **API Integration** - Backend endpoints and Stripe
- [x] **Practice Lab** - Interactive exercises framework
- [ ] **Content Population** - Replace placeholders with real content
- [ ] **Testing** - End-to-end testing of registration flow
- [ ] **Deployment** - Production deployment setup

## Notes

- All `TODO(OWNER)` placeholders in the code should be replaced with actual content from the video
- The video reference should be used to ensure exact wording and flow
- Test the registration flow end-to-end to ensure parity with video
- Verify all navigation links work correctly
- Ensure mobile responsiveness matches video demonstration
