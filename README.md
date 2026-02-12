# Java Student Utility App

## 📖 Project Description

A console-based Java application that demonstrates fundamental programming concepts through a menu-driven system. This application allows users to perform various operations including arithmetic calculations, number analysis, loops, and day-of-week display.

## 🛠 Built With

- **Java** - Programming language
- **Scanner Class** - For user input handling
- **Git & GitHub** - Version control

## ✨ Key Features

The application provides the following functionality through an interactive menu:

1. **Add Two Numbers** - Performs arithmetic addition on two integers
2. **Check EVEN or ODD** - Determines if a number is even or odd using ternary operator
3. **Print Numbers from 1 to N** - Displays a sequence of numbers using a for loop
4. **Display Day of the Week** - Shows the day name based on number input (1-7) using switch statement
5. **Exit** - Terminates the application gracefully

## 🎯 Learning Objectives

This project demonstrates:
- Variables and data types
- Arithmetic and comparison operators
- Ternary operator
- Decision making (if/else statements)
- Switch statements
- For loops
- Methods and method calls
- User input with Scanner class
- Code organization and commenting

## 💻 Getting Started

### Prerequisites

- Java Development Kit (JDK) 7 or higher
- A text editor or IDE (VS Code, IntelliJ IDEA, Eclipse, etc.)
- Command line/Terminal access

### Setup & Installation

1. Clone the repository:
```bash
git clone https://github.com/oluwatobi-fasasi/java-week1-student-utility-app.git
```

2. Navigate to the project directory:
```bash
cd java-week1-student-utility-app
```

### How to Run

1. **Compile the program:**
```bash
javac StudentUtilityApp.java
```

2. **Run the program:**
```bash
java StudentUtilityApp
```

3. Follow the on-screen menu prompts and enter your choice (1-5)

## 📸 Sample Output

```
===STUDENT UTILITY APP===
1. Add two numbers
2. Check if a number is EVEN or ODD
3. Print numbers from 1 to N
4. Display day of the week
5. Exit
Enter your choice: 1

--- ADD TWO NUMBERS ---
Enter first number: 15
Enter second number: 25
Result: 15 + 25 = 40

===STUDENT UTILITY APP===
1. Add two numbers
2. Check if a number is EVEN or ODD
3. Print numbers from 1 to N
4. Display day of the week
5. Exit
Enter your choice: 2

--- CHECK EVEN OR ODD ---
Enter a number: 7
The number 7 is ODD

===STUDENT UTILITY APP===
1. Add two numbers
2. Check if a number is EVEN or ODD
3. Print numbers from 1 to N
4. Display day of the week
5. Exit
Enter your choice: 3

--- PRINT NUMBERS FROM 1 TO N ---
Enter a number (N): 5
Numbers from 1 to 5:
1 2 3 4 5

===STUDENT UTILITY APP===
1. Add two numbers
2. Check if a number is EVEN or ODD
3. Print numbers from 1 to N
4. Display day of the week
5. Exit
Enter your choice: 4

--- DAY OF THE WEEK ---
Enter a number (1-7): 3
Wednesday

===STUDENT UTILITY APP===
1. Add two numbers
2. Check if a number is EVEN or ODD
3. Print numbers from 1 to N
4. Display day of the week
5. Exit
Enter your choice: 5

Thank you for using the Student Utility App!
Goodbye!
```

## 📝 Code Structure

The application is organized into the following methods:

- `main()` - Entry point, contains the main program loop
- `displayMenu()` - Shows menu options and captures user choice
- `addTwoNumbers()` - Adds two integers
- `checkEvenOdd()` - Checks if a number is even or odd
- `printNumbers()` - Prints numbers from 1 to N
- `dayOfTheWeek()` - Displays day name based on number
- `exitApp()` - Displays exit message

## 👤 Author

**Oluwatobi Fasasi**

- GitHub: [@oluwatobi-fasasi](https://github.com/oluwatobi-fasasi)

## 🔭 Future Enhancements

- [ ] Add input validation for non-integer inputs
- [ ] Add more mathematical operations (subtraction, multiplication, division)
- [ ] Implement a calculator mode
- [ ] Add file I/O operations
- [ ] Create a GUI version using JavaFX or Swing

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

Feel free to check the [issues page](https://github.com/oluwatobi-fasasi/java-week1-student-utility-app/issues).

## ⭐️ Show Your Support

Give a ⭐️ if you like this project!

## 📝 License

This project is [MIT](LICENSE) licensed.

---

**Note:** This project was created as part of Week 1 coding assignment to demonstrate understanding of Java fundamentals including Git workflow, variables, operators, decision making, loops, and methods.