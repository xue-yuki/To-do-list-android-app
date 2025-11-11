# 📱 To-Do List App - Rencana Pengembangan

Aplikasi To-Do List yang interaktif dengan fitur-fitur lengkap untuk meningkatkan produktivitas pengguna.

## 🎯 Fitur Utama

### 1. Splash Screen
- **Tujuan**: Tampilan awal aplikasi saat pertama kali dibuka
- **Fitur**:
  - Logo/animasi aplikasi
  - Loading indicator
  - Auto-redirect ke halaman login/register atau home (jika sudah login)
  - Durasi: 2-3 detik

### 2. Authentication (Login & Register)
- **Halaman Login**:
  - Input email/username
  - Input password
  - Tombol "Login"
  - Link ke halaman Register
  - Opsi "Remember Me"
  - Validasi input form
  
- **Halaman Register**:
  - Input nama lengkap
  - Input email
  - Input username
  - Input password
  - Konfirmasi password
  - Tombol "Register"
  - Link kembali ke Login
  - Validasi input form

### 3. Home Screen (Tampilan Utama)

**Layout Structure:**
Home screen dibagi menjadi 2 bagian utama:
1. **Top Section** (Dark Blue Background `#000E32`)
2. **Bottom Sheet** (White Background dengan rounded corners)

#### Top Section (Dark Blue Background `#000E32`)

- **Header Bar**:
  - **Kiri**: Profile section
    - Foto profil pengguna (circular)
    - Nama pengguna ("User")
    - Greeting berdasarkan waktu ("Good Morning!", "Good Afternoon!", "Good Evening!")
  - **Kanan**: Weather widget & Notification
    - Icon cuaca (sun, clouds, rain, dll)
    - Kondisi cuaca dalam bahasa Indonesia (contoh: "Cerah Jakarta 35°")
    - Bell icon untuk notifications (di pojok kanan atas)

- **Main Title**:
  - "Overview of your Productivity" (teks putih, besar dan prominent)

- **Productivity Cards** (3 cards dengan gradient `#000E32` ke `#003ACC`):
  - **Card 1 - Date Card** (kiri):
    - Nama hari (contoh: "Wednesday")
    - Tanggal besar (contoh: "20")
    - Bulan (contoh: "december")
    - Garis pemisah horizontal
    - Motivational quote (contoh: "Ayo Semangat Kamu Pasti bisa!!")
  - **Card 2 - Streak Card** (kanan atas):
    - Label "Your Streak"
    - Angka streak besar (contoh: "02")
  - **Card 3 - Tasks Card** (kanan bawah):
    - Angka total tasks besar (contoh: "30")
    - Label "All Tasks"

#### Bottom Sheet (White Background)

- **Header Section**:
  - **Kiri**: Filter dropdown
    - Label "Today's" dengan underline
    - Dropdown arrow icon
    - Dapat di-tap untuk filter (Today, Tomorrow, This Week, All)
  - **Kanan**: Add Task Button
    - Button dengan warna `#003ACC`
    - Icon "+"
    - Text "New Task"

- **Task List**:
  - Scrollable list of task cards
  - Setiap task card berisi:
    - **Icon** (square dengan icon sesuai kategori: notes, running, home, dll)
    - **Title** (nama task, contoh: "Matematika", "Aktivitas Sore")
    - **Description** (detail task)
    - **Time** (format: "10:00 - 11:30")
    - **Category** (badge: Study, Sport, Work, dll)
    - **Checkbox** (circular, di kanan untuk mark complete)
    - **Priority Badge** (kecil, rounded):
      - "High" (warna merah)
      - "Medium" (warna kuning/orange)
      - "Low" (warna biru `#003ACC`)

- **Bottom Navigation Bar**:
  - Icon Home
  - Icon Timer/Clock
  - Icon Profile
  - Active state dengan warna `#003ACC`

## 📋 Struktur Proyek

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/erlangga/todolist/
│   │   │   ├── ui/
│   │   │   │   ├── splash/
│   │   │   │   │   └── SplashActivity.kt
│   │   │   │   ├── auth/
│   │   │   │   │   ├── LoginActivity.kt
│   │   │   │   │   └── RegisterActivity.kt
│   │   │   │   ├── home/
│   │   │   │   │   ├── HomeActivity.kt
│   │   │   │   │   └── fragments/
│   │   │   │   │       ├── ProfileFragment.kt
│   │   │   │   │       ├── WeatherFragment.kt
│   │   │   │   │       ├── StreakFragment.kt
│   │   │   │   │       └── CalendarFragment.kt
│   │   │   │   └── task/
│   │   │   │       ├── TaskListActivity.kt
│   │   │   │       ├── AddTaskActivity.kt
│   │   │   │       └── TaskDetailActivity.kt
│   │   │   ├── data/
│   │   │   │   ├── model/
│   │   │   │   │   ├── User.kt
│   │   │   │   │   ├── Task.kt
│   │   │   │   │   └── Weather.kt
│   │   │   │   ├── local/
│   │   │   │   │   ├── database/
│   │   │   │   │   │   └── AppDatabase.kt
│   │   │   │   │   └── dao/
│   │   │   │   │       ├── UserDao.kt
│   │   │   │   │       └── TaskDao.kt
│   │   │   │   └── remote/
│   │   │   │       ├── api/
│   │   │   │       │   └── WeatherApi.kt
│   │   │   │       └── repository/
│   │   │   │           └── WeatherRepository.kt
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.kt
│   │   │   │   ├── TaskRepository.kt
│   │   │   │   └── StreakRepository.kt
│   │   │   └── utils/
│   │   │       ├── SharedPreferencesHelper.kt
│   │   │       └── DateUtils.kt
│   │   └── res/
│   │       ├── layout/
│   │       │   ├── activity_splash.xml
│   │       │   ├── activity_login.xml
│   │       │   ├── activity_register.xml
│   │       │   ├── activity_home.xml
│   │       │   ├── fragment_profile.xml
│   │       │   ├── fragment_weather.xml
│   │       │   ├── fragment_streak.xml
│   │       │   ├── fragment_calendar.xml
│   │       │   ├── item_task.xml
│   │       │   └── ...
│   │       └── drawable/
│   │           └── ...
```

## 🛠️ Teknologi & Dependencies

### Core Dependencies
- **AndroidX**: Core, AppCompat, Activity, Fragment
- **Material Design**: Material Components
- **Navigation**: Navigation Component
- **Lifecycle**: ViewModel, LiveData
- **Room Database**: Local database untuk tasks dan user
- **Retrofit**: API calls untuk weather
- **Coroutines**: Async operations
- **Glide/Coil**: Image loading untuk profile pictures

### Dependencies yang Perlu Ditambahkan
```kotlin
// Room Database
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")
kapt("androidx.room:room-compiler:2.6.1")

// Navigation Component
implementation("androidx.navigation:navigation-fragment-ktx:2.7.6")
implementation("androidx.navigation:navigation-ui-ktx:2.7.6")

// ViewModel & LiveData
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")

// Retrofit untuk Weather API
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")

// Coroutines
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

// Glide untuk image loading
implementation("com.github.bumptech.glide:glide:4.16.0")

// Calendar View
implementation("com.github.prolificinteractive:material-calendarview:2.0.1")
// atau
implementation("com.applandeo:material-calendar-view:1.9.0")
```

## 📝 Rencana Implementasi (Roadmap)

### Phase 1: Setup & Authentication ✅
- [x] Setup project Android
- [x] Buat layout splash screen
- [ ] Implementasi SplashActivity dengan delay & navigation
- [ ] Buat layout LoginActivity
- [ ] Buat layout RegisterActivity
- [ ] Implementasi validasi form login & register
- [ ] Setup Room Database untuk user data
- [ ] Implementasi SharedPreferences untuk session management

### Phase 2: Home Screen Layout 🚧
- [ ] Buat HomeActivity dengan layout utama (2 sections: top dark blue & bottom white sheet)
- [ ] Implementasi Top Section dengan dark blue background (`#000E32`)
  - [ ] Header bar dengan profile (kiri) dan weather (kanan)
  - [ ] Profile section: circular image, nama, greeting berdasarkan waktu
  - [ ] Weather widget: icon, kondisi cuaca, suhu, lokasi
  - [ ] Notification bell icon
  - [ ] Main title "Overview of your Productivity"
  - [ ] 3 Productivity cards dengan gradient (`#000E32` → `#003ACC`):
    - [ ] Date card (kiri): hari, tanggal, bulan, quote motivasi
    - [ ] Streak card (kanan atas): label + angka streak
    - [ ] Tasks card (kanan bawah): angka total + label
- [ ] Implementasi Bottom Sheet (white background, rounded top corners)
  - [ ] Header dengan filter dropdown "Today's" (kiri) dan "New Task" button (kanan, warna `#003ACC`)
  - [ ] Task list dengan RecyclerView
  - [ ] Task card item: icon square, title, description, time, category badge, checkbox, priority badge
  - [ ] Bottom navigation bar dengan 3 icons (Home, Timer, Profile)
- [ ] Setup gradient drawable untuk productivity cards
- [ ] Implementasi greeting logic berdasarkan waktu (Morning/Afternoon/Evening)

### Phase 3: Task Management 📋
- [ ] Buat model Task dengan fields:
  - id, title, description
  - startTime, endTime (format: "10:00 - 11:30")
  - date (untuk filtering)
  - category (Study, Sport, Work, dll)
  - priority (High, Medium, Low)
  - status (Pending, Completed)
  - iconType (untuk menentukan icon yang ditampilkan)
- [ ] Setup Room Database untuk tasks dengan Entity & DAO
- [ ] Buat TaskRepository untuk CRUD operations
- [ ] Implementasi TaskAdapter dengan RecyclerView untuk task list
- [ ] Implementasi task card layout (item_task.xml):
  - Square icon dengan background sesuai kategori
  - Title & description
  - Time range display
  - Category badge
  - Circular checkbox (kanan)
  - Priority badge (High=red, Medium=orange, Low=blue)
- [ ] Implementasi AddTaskActivity dengan form:
  - Input title, description
  - Time picker untuk start & end time
  - Category selector
  - Priority selector
- [ ] Implementasi TaskDetailActivity untuk edit/delete
- [ ] Filter functionality ("Today's", "Tomorrow", "This Week", "All")
- [ ] Checkbox click handler untuk toggle complete status

### Phase 4: Weather Integration 🌤️
- [ ] Daftar API key untuk OpenWeatherMap/WeatherAPI
- [ ] Buat Weather model
- [ ] Setup Retrofit untuk Weather API
- [ ] Implementasi WeatherRepository
- [ ] Integrasi dengan WeatherFragment
- [ ] Handle error cases & offline mode

### Phase 5: Streak System 🔥
- [ ] Buat Streak model untuk tracking aktivitas
- [ ] Implementasi logic perhitungan streak harian
- [ ] Update streak setiap kali user complete task
- [ ] Visualisasi streak di StreakFragment
- [ ] Motivational messages berdasarkan streak level
- [ ] Reset streak logic jika user tidak aktif

### Phase 6: Profile Management 👤
- [ ] Implementasi edit profile functionality
- [ ] Upload & save profile picture
- [ ] Update user statistics (total tasks, completed, etc.)
- [ ] Settings screen (logout, about, etc.)

### Phase 7: Polish & Enhancement ✨
- [ ] Animasi & transitions
- [ ] Dark mode support
- [ ] Notifications untuk reminder tasks
- [ ] Search & filter functionality
- [ ] Swipe gestures untuk quick actions
- [ ] Unit tests untuk critical functions
- [ ] UI/UX improvements

## 🎨 Design Guidelines

### Color Scheme
- **Primary**: Dark Blue (`#000E32`) - Background utama top section
- **Secondary**: Vibrant Blue (`#003ACC`) - Accent color untuk buttons, icons, highlights
- **White**: (`#FFFFFF`) - Background bottom sheet, text di top section, task cards
- **Gradient**: `#000E32` → `#003ACC` - Untuk productivity cards di top section
- **Success**: Green (`#4CAF50`) - Untuk completed tasks
- **Error/High Priority**: Red (`#F44336`) - Untuk high priority badge
- **Medium Priority**: Orange/Yellow - Untuk medium priority badge
- **Low Priority**: Blue (`#003ACC`) - Untuk low priority badge

### Typography
- Headings: Roboto Bold
- Body: Roboto Regular
- Buttons: Roboto Medium

### UI Components
- Material Design 3 components
- **Top Section**: Dark blue background (`#000E32`) dengan white text
- **Bottom Sheet**: White background dengan rounded top corners (radius ~24dp)
- **Cards**: Rounded corners (radius ~12-16dp) dengan gradient untuk productivity cards
- **Task Cards**: White background dengan shadow/elevation
- **Buttons**: Rounded dengan warna `#003ACC`
- **Icons**: Material icons dengan warna sesuai context
- Elevation untuk depth (cards, bottom sheet)
- Smooth animations & transitions
- Bottom sheet slide-up animation

## 🔐 Security Considerations

- Password hashing (bcrypt atau SHA-256)
- Secure storage untuk sensitive data
- API key protection (tidak hardcode di code)
- Input validation & sanitization
- Session timeout

## 📱 Platform Requirements

- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 36 (Android 15)
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)

## 🚀 Getting Started

1. Clone repository
2. Buka project di Android Studio
3. Sync Gradle dependencies
4. Setup API key untuk Weather API di `local.properties`:
   ```
   WEATHER_API_KEY=your_api_key_here
   ```
5. Run aplikasi di emulator atau device

## 📄 License

[Pilih license sesuai kebutuhan]

## 👨‍💻 Developer Notes

- Gunakan Kotlin Coroutines untuk async operations
- Implementasi proper error handling
- Follow Android best practices & guidelines
- Keep code clean & maintainable
- Document complex logic dengan comments

---

**Status**: 🚧 In Development
**Last Updated**: [Tanggal terakhir update]

