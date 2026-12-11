# Browser History Simulation

## Overview
Browser History Simulation is a Java-based mini project that demonstrates how browser navigation works using Java Collections.

The project uses `LinkedList` and `ListIterator` to maintain visited pages and perform backward and forward navigation.

## Features

1. **Visit New Page** – Add a new URL to the browser history.
2. **Go Back** – Navigate to the previously visited page.
3. **Go Forward** – Navigate to the next page in the history.
4. **Show Current Page** – Display the currently visited page.
5. **Exit** – Exit the browser history simulation.

## Concepts Used

- Java Classes and Objects
- LinkedList
- ListIterator
- Methods
- While Loop
- Switch Statement
- If-Else Conditions
- Scanner Class
- User Input Handling

## Project Structure

```text
BrowserHistorySimulation/
│
├── src/
│   └── browser_url/
│       └── BrowserHistorySimulation.java
│
├── .gitignore
└── README.md
```

## How It Works

- A `LinkedList` stores the visited URLs.
- A `ListIterator` is used to navigate through the browser history.
- When a new page is visited, any forward history is removed.
- The user can navigate backward and forward through previously visited pages.
- The current page is displayed whenever the user selects the corresponding option.

## How to Run

1. Clone the repository.
2. Open the project in Eclipse or any Java IDE.
3. Run `BrowserHistorySimulation.java`.
4. Select the required option from the browser menu.
5. Enter URLs to simulate browser navigation.

## Sample Menu

```text
************************
Browser History Simulation
************************

------ Browser Menu------
1. Visit new page
2. Go Back
3. Go Forward
4. Show Current Page
5. Exit

Enter your choice:
```

## Technologies Used

- Programming Language: Java
- IDE: Eclipse
- Concepts: Java Collections Framework

## Author

Java Programming Mini Project
