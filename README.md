# CampusConnect — Android Application Development Assignment 2

A beginner-friendly Android application built with **Java and XML**. It demonstrates common application screens and local simulated authentication.

## Features
- Welcome screen and navigation to login
- Login form with email and password validation
- Registration form with name, email, password, and confirm-password validation
- Simulated password recovery and password reset
- Dashboard with a `GridLayout` of campus module tiles
- Profile screen showing saved demo user information and logout
- Explicit Intents between Activities
- `LinearLayout`, `GridLayout`, and `ConstraintLayout`
- Default resources in `res/values` and alternative colors in `res/values-night`

## Navigation
Welcome → Login → Dashboard → Profile. From Login, users can open Register or Forgot Password. Password recovery leads to Reset Password and returns to Login.

## Demo authentication
This assignment intentionally uses local simulated authentication, not a real server. Enter any valid email address and a password with at least four characters to open the dashboard. Registration validates fields and stores the demo name/email locally. Password recovery only displays a confirmation; it does not send a real email.

## Run the project
1. Open this folder in Android Studio.
2. Allow Gradle sync to finish.
3. Create/start an Android emulator or connect a USB-debugging-enabled Android phone.
4. Press **Run ▶**.

## Project structure
- `app/src/main/java/com/example/campusconnect/` — Java Activity files
- `app/src/main/res/layout/` — XML layouts
- `app/src/main/res/values/strings.xml` — default strings
- `app/src/main/res/values/colors.xml` — default colors
- `app/src/main/res/values-night/colors.xml` — night-mode color alternatives

## Limitations
This is an educational prototype. Password reset is simulated and does not change a real account password. Do not use real passwords.
