# Study-Helper

This is a Java-based study tracker that helps students stay motivated by rewarding them for completing study sessions.

## The Problem

Many students struggle with finding the motivation to study and staying consistent with their study habits. I wanted to create a program that makes studying more interactive and rewarding. The goal of Study Helper is to encourage students to study by giving them rewards based on how long they study.

## How It Works

1. The user enters the subject they wish to study.
2. The user enters a short journal entry about their study goals.
3. The user starts the study timer by pressing ENTER.
4. When the user finishes studying, they press ENTER again.
5. The program records the study session.
6. After three sessions, the program calculates rewards based on the duration of each session.

The goal is to eventually allow users to spend their rewards on flowers and decorations in order to build their own virtual garden.

### Reward System

| Study Duration (Seconds) | Reward |
| --- | --- |
| 60 or more | Gold |
| 45-59 | Silver |
| 25-44 | Bronze |
| Less than 25 | No Reward |

The reward thresholds are currently measured in seconds in order to make testing the program easier.

### System Diagram

<img width="797" height="530" alt="StudyHelper drawio" src="https://github.com/user-attachments/assets/40b535c0-baaa-4357-999b-29ef5008631e" />


## Tech Stack

### Programming Language

- Java

### Libraries and Built-in Java Methods

- java.util.Scanner: Handles user input.
- java.util.ArrayList: Stores study sessions.
- java.time.LocalDate: Records the date of each study session.
- System.currentTimeMillis(): Tracks the duration of a study session.
- Thread.sleep(): Controls how often the timer updates.

### External Tools

- Visual Studio Code: Used to write and test the program.
- Git: Used for version control.
- GitHub: Used to store the repository and track project progress.

### Data Storage

The program currently uses an ArrayList to temporarily store study sessions. Each session is represented by a StudySession object that contains the subject, duration, journal entry, and date.

The sessions are cleared after each set of three sessions. Permanent storage using text files is a planned future feature.

## Setup Instructions

### Step 1: Install the Required Software

Make sure the following software is installed:

- Java Development Kit (JDK)
- Git

Visual Studio Code can also be used to edit and run the program, but it is not required.

To check that Java and Git are installed, run:

```bash
java -version
javac -version
git --version
```

### Step 2: Clone the Repository

Open a terminal and run:

```bash
git clone https://github.com/jayara19/Study-Helper.git
```

### Step 3: Open the Project Directory

```bash
cd Study-Helper
```

### Step 4: Compile the Program

```bash
javac StudyApp.java
```

### Step 5: Run the Program

```bash
java StudyApp
```

### Step 6: Use the Program

Follow the instructions displayed in the terminal. Enter a subject and journal entry, start the timer, and press ENTER when you finish studying.

### Example Input and Output

Example of completing a study session:

```text
=== Study Tracker App ===
Track your study sessions and earn rewards.
Every 3 sessions = 1 set. Rewards are calculated after each set.
Press ENTER to begin.

Enter subject: Computer Science
Enter journal: Reviewing Java concepts

Press ENTER to start studying...
Studying... Press ENTER to stop.

Time Studied: 01:00

Session Complete!
Stored! (1/3)
```

After completing three study sessions, the program displays the rewards earned for each session.

```text
=== SET COMPLETE ===
Computer Science → Gold
Math → Silver
English → Bronze

Start a new set? Press ENTER to continue or type 'no' to exit.
```

## Roadmap

- [x] Create the GitHub repository
- [x] Create the initial project plan
- [x] Design the system architecture
- [x] Implement the Java study tracking program
- [x] Allow users to enter a subject
- [x] Allow users to enter a journal entry
- [x] Implement a study session timer
- [x] Record the duration and date of each study session
- [x] Store study sessions using an ArrayList
- [x] Group study sessions into sets of three
- [x] Implement Gold, Silver, and Bronze rewards
- [ ] Implement an interactive main menu
- [ ] Implement a reward points balance
- [ ] Create a flower and decoration shop
- [ ] Allow users to purchase items using reward points
- [ ] Create an inventory system
- [ ] Save and load user progress using text files
- [ ] Implement study statistics
- [ ] Develop a graphical user interface

## Demo

https://drive.google.com/file/d/1ycBwAJqDM9ekYhtuq3J39TelM_hkvRZH/view?usp=drive_link
