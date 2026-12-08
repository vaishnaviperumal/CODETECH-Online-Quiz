# CODETECH-Online-Quiz
​A simple, beginner-friendly console-based Quiz Application built in Java using arrays and loops to ask questions, check answers, and calculate the final score
# QuizMaster (Quiz Application)

## Intern Details
- **Intern ID:** CIS797
- **Name:** Vaishnavi P
- **Duration:** 4 weeks
- **Project Name:** QuizMaster (Quiz Application)

## Project Overview
A simple, beginner-friendly console-based **Quiz Application** written in Java. It presents multiple-choice questions one by one, checks the user's input (`A`, `B`, `C`, or `D`), keeps track of the score, and displays the final result.

## Features
- **Multiple-Choice Questions:** Displays questions with options (`A`, `B`, `C`, `D`) in the console.
- **Case-Insensitive Input:** Accepts lowercase or uppercase letters (such as `b` or `B`) and trims extra spaces.
- **Instant Feedback:** Lets the user know right away if their answer is correct or shows the right option when wrong.
- **Score Summary:** Calculates and prints the final score at the end of the quiz.

## How It Works
1. **Question & Answer Setup:** Stores questions in a `String[]` array and matching correct answers in a `char[]` array.
2. **Quiz Loop:** Loops through each question, reads the user's answer using `Scanner`, and compares it with the expected answer.
3. **Score Calculation:** Increments `score` for every right answer and displays the final total out of the number of questions.

## Sample Quiz Questions & Answers
| Question # | Topic | Correct Answer |
| :--- | :--- | :--- |
| 1 | Java keyword to create a class | `B` |
| 2 | Data type for true/false values | `C` |
| 3 | Entry-point method of a Java program | `C` |

## How to Run in Eclipse
1. Open the **QuizApp** project in Eclipse.
2. Open `src/quiz/QuizApp.java` (with `package quiz;` at the top).
3. Run it as a **Java Application** and type your answers (`A`, `B`, `C`, or `D`) in the Console.
