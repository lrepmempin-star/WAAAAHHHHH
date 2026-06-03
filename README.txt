====================================================
  MotorPH Employee App — Java Swing GUI
  Group 5 | Payroll Management System
====================================================

REQUIREMENTS
------------
- Java JDK 11 or higher (Java 17+ recommended)
  Download: https://adoptium.net/
- VS Code with "Extension Pack for Java" (optional but recommended)

PROJECT STRUCTURE
-----------------
MotorPH Employee App/
  src/         Java source files (no package declarations)
  data/        CSV data files
    Employee Details.csv
    Attendance Record.csv
  bin/         Compiled class files (created on compile — do not submit)
  compile.bat  Windows: compile script
  run.bat      Windows: run script
  compile.sh   Mac/Linux: compile script
  run.sh       Mac/Linux: run script
  README.txt   This file

HOW TO RUN
----------

Option A: Using VS Code
  1. Open the project folder in VS Code
  2. Install "Extension Pack for Java" if prompted
  3. Open src/Main.java
  4. Click the Run button (play icon) in the top-right corner
     OR right-click Main.java -> Run Java

Option B: Using Terminal on Windows
  1. Open Command Prompt in the project folder
  2. Run: compile.bat
  3. Run: run.bat

Option C: Using Terminal on Mac/Linux
  1. Open Terminal in the project folder
  2. Run: chmod +x compile.sh run.sh
  3. Run: ./compile.sh
  4. Run: ./run.sh

Option D: Manual Commands (any OS)
  1. mkdir bin
  2. javac -d bin src/*.java
  3. java -cp bin Main

LOGIN CREDENTIALS
-----------------
  Employee login:       username: employee       password: 12345
  Payroll Staff login:  username: payroll_staff  password: 12345

FEATURES BY ROLE
----------------

EMPLOYEE:
  - Dashboard with system overview and stats
  - My Profile: Search and view full employee information
  - My Attendance: View attendance records with computed work hours

PAYROLL STAFF:
  - Dashboard with system overview and stats
  - Process Payroll: Calculate payroll for a specific employee
    (Shows monthly breakdown: Jun-Dec 2024 with all deductions)
  - All Employees: Process payroll for all employees at once
    (Background processing with progress indicator)

PAYROLL COMPUTATION DETAILS
----------------------------
  Cutoff 1: Days 1-15 of month  (no deductions applied)
  Cutoff 2: Days 16-EOM         (all deductions applied)

  Deductions:
    SSS:           Bracket-based (P135 - P1,125)
    PhilHealth:    3% of gross / 2 (employee share)
    Pag-IBIG:      1% if gross P1,000-P1,500, else 2%
    Withholding:   Progressive tax brackets

  Grace Period:    Up to 8:10 AM counts as 8:00 AM start
  Lunch Deduction: 1 hour unpaid break deducted
  Max Hours/Day:   8.0 hours

COLOR PALETTE
-------------
  Primary Red:   #8B0000
  Accent Orange: #FC6508
  Dark BG:       #050505
  Sidebar:       #43464B
  Light BG:      #F9F9F9

====================================================
