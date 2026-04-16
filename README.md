# Calendar Management Application

A comprehensive desktop calendar application built with Java and JavaFX, designed to manage events, contacts, and categories with seamless database integration and offline database queries queue.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Technology Stack](#technology-stack)
- [Architecture](#architecture)
- [Features](#features)
- [Main Mechanics](#main-mechanics)
- [Directory Structure](#directory-structure)
- [Data Models](#data-models)
- [Installation & Setup](#installation--setup)
- [Building & Running](#building--running)
- [System Design](#system-design)
- [Database](#database)
- [Key Components](#key-components)
- [Contributing](#contributing)

---

## Project Overview

**Kalendarz** is a full-featured desktop calendar application that enables users to:
- Manage events with detailed information (date, time, location, notes)
- Maintain a contact list and link contacts to events
- Organize events using categories
- Synchronize data with a MySQL database
- Fall back to XML backup when database is unavailable
- Customize event display with color coding

The application features a modern GUI built with JavaFX and includes both graphical and terminal-based interfaces for maximum flexibility.

---

## Technology Stack

### Core Technologies
- **Language**: Java (Java SE 17)
- **GUI Framework**: JavaFX
- **UI Definition**: FXML (XML-based UI markup)
- **Database**: MySQL (with mysql-connector-j 8.2.0)
- **Build System**: Eclipse IDE Project

### Key Libraries & Dependencies
- `java.sql` - Database connectivity
- `java.xml` - XML processing
- `javafx.graphics` - Graphics rendering
- `javafx.fxml` - FXML support
- `javafx.controls` - UI controls
- `javafx.base` - JavaFX base classes

### Additional Configuration
- **Target Platform**: Java 17 Modules
- **UI Resources**: FXML scene files
- **Database Driver**: MySQL Connector/J 8.2.0

---

## Architecture

### Three-Tier Architecture

The application follows a typical three-tier architecture pattern:

```
┌─────────────────────────────────────────┐
│     Presentation Layer (Interfejs)      │
│  (GUI Controllers, FXML Scenes)         │
└─────────────────────┬───────────────────┘
                      │
┌─────────────────────▼───────────────────┐
│      Business Logic Layer (Logika)      │
│  (DataManager, SQLConn, BuforBazyDanych)│
└─────────────────────┬───────────────────┘
                      │
┌─────────────────────▼───────────────────┐
│        Data Access Layer (Dane)         │
│  (Models: Kontakt, Wydarzenie, Kategoria)
│  (Persistence: SQL, XML)                │
└─────────────────────────────────────────┘
```

### Package Organization

```
Kalendarz_package/
├── Dane/              # Data Models & Entities
├── Interfejs/         # GUI & Controllers
├── Logika/            # Business Logic & Data Management
└── Interfejs/scenes/  # FXML UI Definitions
```

---

## Features

### 1. **Event Management**
   - Create, read, update, and delete events
   - Event properties: date, time, location, name, color, notifications
   - Associate contacts with events
   - Assign categories to events
   - Color-coded event display for visual organization

### 2. **Contact Management**
   - Full contact information: first name, last name, phone number, email
   - Organize contacts in a centralized database
   - Link contacts to specific events
   - Search and filter contacts
   - Edit and delete contact records

### 3. **Category Management**
   - Create custom event categories
   - Organize events by category type
   - Easy category assignment during event creation

### 4. **Calendar View**
   - Monthly calendar grid display
   - Visual representation of events on specific dates
   - Month navigation (previous/next month)
   - Month selection via dropdown
   - Current date highlighting
   - Day view with detailed event information

### 5. **Data Persistence**
   - **Primary**: MySQL database with automatic synchronization
   - **Fallback**: XML backup files (`kalendarzBackup.xml`)
   - Query buffering system for optimized database writes
   - Automatic data recovery if database connection fails

### 6. **User Interface**
   - Modern JavaFX GUI with responsive layouts
   - Multiple scenes for different operations
   - Menu-driven navigation
   - Dialog boxes for confirmations and alerts
   - Settings panel for user preferences
   - About information display

### 7. **Notification System**
   - Event notifications (stored with event)
   - Reminders functionality
   - Customizable notification settings

---

## Main Mechanics

### 1. **Data Flow Architecture**

```
User Interaction (GUI)
         ↓
   GUIController processes input
         ↓
   SceneController manages scene changes
         ↓
   DataManager coordinates operations
         ↓
   SQLConn / BuforBazyDanych handle persistence
         ↓
   Database / XML file
```

### 2. **Events (Wydarzenia)**
An event represents a calendar entry with:
- **Date**: When the event occurs (YYYY-MM-DD format)
- **Time**: Start time of the event
- **Location**: Where the event takes place (address/place)
- **Name**: Event title/description
- **Contacts**: Associated contact list
- **Category**: Event categorization
- **Color**: HEX color for visual distinction
- **Notifications**: Alert settings for the event

### 3. **Contacts (Kontakty)**
Contacts store personal information:
- **Name**: First name
- **Last Name**: Surname
- **Phone**: Contact phone number
- **Email**: Email address
- **Associated Events**: Events linked to this contact

### 4. **Categories (Kategorie)**
Categories provide organizational structure:
- **ID**: Unique category identifier
- **Name**: Category label
- **Associated Events**: Events assigned to category

### 5. **Database Synchronization**

The application uses a **buffering mechanism** for optimal database performance:

1. **Query Buffer** (`BuforBazyDanych`):
   - Collects SQL queries from user operations
   - Batches queries together
   - Executes bulk queries every 10 operations

2. **Connection Management** (`SQLConn`):
   - Establishes MySQL connection
   - Tests connectivity before operations
   - Falls back to XML if connection fails
   - Manages query execution and result parsing

3. **Data Loading** (`DataManager`):
   - Attempts to load data from MySQL first
   - Falls back to XML backup if database unavailable
   - Loads three main lists:
     - `ArrayList<Kontakt>` - Contacts
     - `ArrayList<Wydarzenie>` - Events
     - `ArrayList<Kategoria>` - Categories

### 6. **GUI Initialization Flow**

```
Application.launch(GUI.class)
         ↓
GUI.start() - Load Main.fxml
         ↓
GUIController.initialize() - Initialize UI components
         ↓
DataManager.WczytajDane() - Load data from DB/XML
         ↓
GUIController - Render calendar view
         ↓
User can interact with calendar
```

### 7. **Event Comparators**

The application includes specialized comparators:
- **NazwiskoComparator**: Sort contacts by last name
- **MiejsceComparator**: Sort events by location

### 8. **Scene Management**

The application handles multiple views through `SceneController`:
- **Main.fxml**: Main calendar view
- **Dzien.fxml**: Day view details
- **addWydarzenie.fxml**: Create new event
- **editWydarzenie.fxml**: Modify existing event
- **addKontakt.fxml**: Create new contact
- **editKontakt.fxml**: Modify existing contact
- **addKategoria.fxml**: Create new category
- **settings.fxml**: Application settings
- **about.fxml**: About application

---

## Directory Structure

```
Kalendarz05_06/
├── src/                                    # Source code
│   ├── module-info.java                   # Java module configuration
│   └── Kalendarz_package/
│       ├── Dane/                          # Data Models
│       │   ├── Kategoria.java             # Category model
│       │   ├── Kontakt.java               # Contact model
│       │   ├── Wydarzenie.java            # Event model
│       │   └── package-info.java
│       ├── Interfejs/                     # GUI & Controllers
│       │   ├── GUI.java                   # Application entry point
│       │   ├── GUIController.java         # Main GUI controller
│       │   ├── controllerBase.java        # Base controller class
│       │   ├── dzienController.java       # Day view controller
│       │   ├── SceneController.java       # Scene management
│       │   ├── editKontaktController.java # Contact edit controller
│       │   ├── editWydarzenieController.java # Event edit controller
│       │   ├── kategoriaController.java   # Category controller
│       │   ├── kontaktController.java     # Contact list controller
│       │   ├── settingsController.java    # Settings controller
│       │   ├── TerminalUI.java            # Terminal interface (legacy)
│       │   ├── wydarzenieController.java  # Event controller
│       │   ├── package-info.java
│       │   └── scenes/                    # FXML UI files
│       │       ├── Main.fxml              # Main calendar view
│       │       ├── Dzien.fxml             # Day details view
│       │       ├── addWydarzenie.fxml     # Add event dialog
│       │       ├── editWydarzenie.fxml    # Edit event dialog
│       │       ├── addKontakt.fxml        # Add contact dialog
│       │       ├── editKontakt.fxml       # Edit contact dialog
│       │       ├── addKategoria.fxml      # Add category dialog
│       │       ├── settings.fxml          # Settings view
│       │       └── about.fxml             # About view
│       └── Logika/                        # Business Logic
│           ├── Glowna.java                # Entry point
│           ├── DataManager.java           # Data management orchestrator
│           ├── SQLConn.java               # Database connection
│           ├── BuforBazyDanych.java       # Query buffer
│           ├── XML.java                   # XML operations
│           ├── MiejsceComparator.java     # Location comparator
│           ├── NazwiskoComparator.java    # Name comparator
│           └── package-info.java
├── bin/                                    # Compiled bytecode
│   └── Kalendarz_package/
├── data/                                   # Data files
│   ├── Bufor.txt                          # Query buffer file
│   ├── config                             # Configuration file
│   ├── kalendarzBackup.xml                # XML backup
│   ├── kalendarzBackup2.xml               # Secondary backup
│   ├── kalendarzBackupOrig.xml            # Original backup
│   ├── kalendarzdb.sql                    # DB schema
│   └── mysql-connector-j-8.2.0.jar        # MySQL driver
├── doc/                                    # Generated JavaDoc
│   ├── index.html                         # Documentation home
│   ├── Kalendarz/                         # API documentation
│   └── [other javadoc files]
├── .classpath                             # Eclipse classpath config
├── .project                               # Eclipse project config
└── README.md                              # This file
```

---

## Data Models

### 1. **Kontakt (Contact)**

```java
public class Kontakt implements Comparable<Kontakt>
- String Name               // First name
- String lastName           // Last name
- int phone                 // Phone number
- String mail               // Email address
- ArrayList<Gebeurtenie> wydarzenia  // Associated events
- int Db_index              // Database identifier

Methods:
- setDbIndex(int)           // Set database index
- getDbIndex()              // Get database index
- compareTo(Kontakt)        // Compare with another contact
```

**Key Features:**
- Implements `Comparable` for sorting
- Implements `hashCode()` and `equals()` for collection operations
- Can be associated with multiple events

### 2. **Gebeurtenie (Event)**

```java
public class Gebeurtenie implements Comparable<Evenimente>
- String date               // Event date (YYYY-MM-DD)
- String address            // Location/place
- String time               // Start time
- String name               // Event name/title
- ArrayList<Kontakt> kontakty       // Associated contacts
- String hexString          // Color (HEX format)
- String powiadomienie      // Notification settings
- int DbIndex               // Database identifier
- int kategoria             // Category ID

Methods:
- setters/getters for all properties
- compareTo(Wydarzenia)     // Compare with another event
- addKontakt(Kontakt)       // Add contact to event
```

**Key Features:**
- Implements `Comparable` for sorting by name
- Links contacts to events
- Color-coded for visual organization
- Supports notifications

### 3. **Kategoria (Category)**

```java
public class Kategoria
- int id                    // Category identifier
- String name               // Category name
- int dbIndex               // Database index

Methods:
- getId()                   // Get category ID
- setId(int)                // Set category ID
- getName()                 // Get category name
- setName(String)           // Set category name
- setDbIndex(int)           // Set database index
- toString()                // Return category name
- toStringPrint()           // Return formatted "ID. Name"
```

---

## Installation & Setup

### Prerequisites
- **Java Development Kit (JDK)**: Version 17 or higher
- **MySQL Server**: Version 5.7 or higher
- **IDE**: Eclipse IDE (recommended) or any Java IDE
- **JavaFX SDK**: Version 21 or compatible

### Step 1: Clone/Download Project

```bash
cd /path/to/project
git clone [repository-url]
# or extract the project folder
```

### Step 2: Configure Database

1. **Install MySQL**:
   ```bash
   # Linux
   sudo apt-get install mysql-server
   
   # macOS
   brew install mysql
   
   # Windows
   # Download from https://dev.mysql.com/downloads/mysql/
   ```

2. **Create Database**:
   ```sql
   CREATE DATABASE kalendarzdb;
   USE kalendarzdb;
   
   -- Import schema
   SOURCE data/kalendarzdb.sql;
   ```

3. **Create User** (optional but recommended):
   ```sql
   CREATE USER 'kalendarz_user'@'localhost' IDENTIFIED BY 'password';
   GRANT ALL PRIVILEGES ON kalendarzdb.* TO 'kalendarz_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

### Step 3: Import Project into IDE

**Eclipse IDE:**
1. Open Eclipse
2. File → Import → Existing Projects into Workspace
3. Select the `Kalendarz05_06` folder
4. Check "Copy projects into workspace" if desired
5. Click Finish

### Step 4: Configure JavaFX

1. Download JavaFX SDK from [https://gluonhq.com/products/javafx/](https://gluonhq.com/products/javafx/)
2. In Eclipse: Window → Preferences → Java → Build Path → User Libraries
3. Click "New..." and name it "JavaFX"
4. Add the JavaFX SDK jar files to the library
5. In Project Properties → Java Build Path → Libraries → Add Library → User Library → JavaFX

### Step 5: Configure MySQL Connection

Edit the database connection parameters in `src/Kalendarz_package/Logika/SQLConn.java`:
```java
// Update connection parameters
String url = "jdbc:mysql://localhost:3306/kalendarzdb";
String user = "root";  // your username
String password = "";  // your password
```

---

## Building & Running

### Build the Project

**Using Eclipse:**
1. Right-click project → Project → Clean
2. Right-click project → Build Project

**Using Command Line:**
```bash
# Compile
javac -d bin --module-path /path/to/javafx-sdk/lib \
      --add-modules javafx.controls,javafx.fxml \
      -cp data/mysql-connector-j-8.2.0.jar \
      src/Kalendarz_package/**/*.java

# Run
java --module-path /path/to/javafx-sdk/lib \
     --add-modules javafx.controls,javafx.fxml \
     -cp bin:data/mysql-connector-j-8.2.0.jar \
     Kalendarz_package.Logika.Glowna
```

### Run the Application

**Using Eclipse:**
1. Right-click the project → Run As → Java Application
2. Select `Glowna` class as the entry point

**Using Command Line:**
```bash
java -cp "bin:data/mysql-connector-j-8.2.0.jar" \
     --module-path /path/to/javafx-sdk/lib \
     --add-modules javafx.controls,javafx.fxml \
     Kalendarz_package.Logika.Glowna
```

---

## System Design

### 1. **Data Persistence Strategy**

```
User Operation
       ↓
DataManager receives request
       ↓
SQLConn creates query
       ↓
BuforBazyDanych buffers query
       ↓
Buffer reaches threshold (10 queries)
       ↓
Execute bulk queries to MySQL
       ↓
Clear buffer file
       ↓
Refresh in-memory lists
```

### 2. **Connection Fallback Mechanism**

```
Application Start
       ↓
DataManager.WczytajDane()
       ↓
Try: SQLConn.isConnected()?
       ├─ YES: Load from MySQL
       │       Load events → Load contacts → Load categories
       │       → Load relationships → Load HEX colors
       │
       └─ NO: Load from XML backup
               Load from kalendarzBackup.xml
```

### 3. **Thread Safety & UI Updates**

- Uses `Platform.runLater()` for UI updates from background operations
- Event handlers process user input on JavaFX Application Thread
- Database operations can block if needed (synchronous design)

---

## Database

### Database Schema

**Tables:**
1. **kontakty** (Contacts)
   - id (Primary Key)
   - name (First Name)
   - lastName
   - phone
   - mail (Email)

2. **wydarzenia** (Events)
   - id (Primary Key)
   - data (Date)
   - czas (Time)
   - miejsce (Location)
   - nazwa (Name)
   - powiadomienie (Notification)
   - kategoria_id (Foreign Key)
   - color_hex (Color in HEX)

3. **kategorie** (Categories)
   - id (Primary Key)
   - name

4. **relacja_kontakty_wydarzenia** (Junction Table)
   - id (Primary Key)
   - kontakt_id (Foreign Key)
   - wydarzenie_id (Foreign Key)

### Connection Details

```java
// Default connection settings (configurable)
URL: jdbc:mysql://localhost:3306/kalendarzdb
Driver: com.mysql.cj.jdbc.Driver
Username: root
Password: [empty]
```

### Backup & Recovery

- **Automatic Backup**: `data/kalendarzBackup.xml`
- **Manual Backups**: `kalendarzBackup2.xml`, `kalendarzBackupOrig.xml`
- **Auto-recovery**: On database connection failure, loads from XML
- **Schema Backup**: `data/kalendarzdb.sql`

---

## Key Components

### 1. **GUI.java** - Application Entry Point
- Initializes JavaFX Stage
- Loads Main.fxml as root scene
- Handles window constraints (non-resizable)
- Implements graceful shutdown with confirmation dialog
- Sets application icon

### 2. **GUIController.java** - Main GUI Controller
- Manages main calendar view
- Renders calendar grid with events
- Handles month navigation
- Updates UI based on user selections
- Coordinates with other controllers

### 3. **DataManager.java** - Data Orchestration
- Coordinates all data operations
- Manages three main ArrayLists (Contacts, Events, Categories)
- Handles loading/saving data
- Interfaces between GUI and persistence layer
- Implements configuration management

### 4. **SQLConn.java** - Database Connection
- Establishes MySQL connections
- Executes CRUD queries
- Tests connection availability
- Loads data from database queries:
  - `queryWydarzenia()` - Load events
  - `queryKontakty()` - Load contacts
  - `queryKategorie()` - Load categories
  - `queryRelacja()` - Load event-contact relationships
  - `loadHexSql()` - Load event colors

### 5. **BuforBazyDanych.java** - Query Buffer
- Buffers SQL queries in memory/file
- Manages buffer file (`data/Bufor.txt`)
- Performs batch executions
- Optimizes database writes
- Manages buffer thresholds

### 6. **SceneController.java** - Scene Management
- Handles scene transitions
- Manages FXML loader
- Passes data between controllers
- Coordinates navigation

### 7. **XML.java** - XML Persistence
- Reads XML backup files
- Parses calendar data
- Handles XML to object conversion
- Implements data recovery

---

## Controllers & Functionality

| Controller | Responsibility |
|---|---|
| **GUIController** | Main calendar display and month navigation |
| **dzienController** | Day view and event details |
| **kontaktController** | Contact list display and management |
| **wydarzenieController** | Event list display and management |
| **editKontaktController** | Contact creation/editing form |
| **editWydarzenieController** | Event creation/editing form |
| **kategoriaController** | Category management |
| **settingsController** | Application settings |
| **controllerBase** | Base class for controller hierarchy |
| **TerminalUI** | Legacy terminal interface (deprecated) |

---

## FXML Scenes

| Scene File | Purpose |
|---|---|
| **Main.fxml** | Main calendar interface |
| **Dzien.fxml** | Day view with event details |
| **addWydarzenie.fxml** | Create new event dialog |
| **editWydarzenie.fxml** | Edit existing event dialog |
| **addKontakt.fxml** | Create new contact dialog |
| **editKontakt.fxml** | Edit existing contact dialog |
| **addKategoria.fxml** | Create new category dialog |
| **settings.fxml** | Application preferences |
| **about.fxml** | Application information |

---

## Features in Detail

### Event Management
- **Create Event**: Specify date, time, location, name, category, contacts, color
- **Edit Event**: Modify any event property
- **Delete Event**: Remove events from calendar
- **View Event**: Display full event details on calendar or in day view
- **Notify**: Set notifications/reminders for events
- **Categorize**: Assign events to categories
- **Link Contacts**: Associate contacts with events

### Contact Management
- **Create Contact**: Add first name, last name, phone, email
- **Edit Contact**: Modify contact information
- **Delete Contact**: Remove contact from system
- **View Details**: Display contact information and associated events
- **Sort**: Sort contacts by last name

### Display Options
- **Monthly View**: Overview of all events in a month
- **Day View**: Detailed view of events on a specific day
- **Contact List**: All contacts with filtering
- **Category View**: Events organized by category

---

## Development & Customization

### Adding New Features

1. **New Data Model**:
   - Create class in `Dane/` package
   - Implement `Comparable` if needed
   - Add to `DataManager` ArrayLists

2. **New GUI Screen**:
   - Create FXML file in `scenes/` directory
   - Create corresponding Controller class
   - Register in `SceneController`

3. **Database Updates**:
   - Add queries to `SQLConn.java`
   - Update schema in `data/kalendarzdb.sql`
   - Handle migration in `XML.java` if needed

### Code Organization

- **Single Responsibility**: Each class handles one main concern
- **MVC Pattern**: Controllers manage views, models contain data
- **Separation of Concerns**: GUI, logic, and data are separated
- **Comparators**: Specialized sorting logic isolated in own classes

---

## Module Information

```java
// module-info.java structure
module Kalendarz {
    requires java.desktop;        // AWT Toolkit
    requires java.xml;            // XML processing
    requires java.sql;            // Database connectivity
    requires javafx.graphics;     // Graphics
    requires javafx.fxml;         // FXML markup
    requires javafx.controls;     // UI Controls
    requires javafx.base;         // Base classes
    
    exports Kalendarz_package.Interfejs to javafx.graphics, javafx.fxml;
    opens Kalendarz_package.Interfejs to javafx.fxml;
    opens Kalendarz_package.Dane to javafx.base;
}
```

---

## Documentation

- **JavaDoc**: Generated HTML documentation in `doc/` folder
- **Source Comments**: Extensive comments in Polish and English
- **Package Info**: Package-level documentation in `package-info.java` files

View documentation by opening `doc/index.html` in a browser.

---


## Known Issues & Limitations

- Terminal UI (`TerminalUI.java`) is deprecated; use GUI instead
- Database connection errors gracefully fall back to XML (acceptable but not ideal)
- Color picker limited to predefined HEX colors
- No multi-user concurrent access support
- Window is non-resizable (can be modified in `GUI.java`)

---

## Future Enhancements

- Cloud synchronization capabilities
- Multi-user support with authentication
- Export events to iCalendar format
- Mobile companion app
- Email notifications for events
- Event recurrence patterns (daily, weekly, monthly)
- Advanced search and filtering
- Customizable calendar themes
- Backup automation to cloud storage
- Event reminders with sound/email notifications
- Integration with other calendar systems

---



## 🎓 Project Information

- **Course**: Technologie Komponentowe (Component Technologies)
- **University**: PANS in Wloclawek
- **Year**: 2024

---

## How to Use This README

1. **Getting Started**: Read "Installation & Setup" and "Building & Running"
2. **Understanding Code**: Review "Architecture" and "Data Models"
3. **Extending Features**: See "Development & Customization"
4. **Troubleshooting**: Check "Known Issues" and "Database" sections
5. **Full Reference**: Browse relevant sections as needed

---

**Last Updated**: April 2026
**Version**: 1.0
**Status**: Active Development