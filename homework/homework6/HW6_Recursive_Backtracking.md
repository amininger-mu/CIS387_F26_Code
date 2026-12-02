# Homework 6 - Recursive Backtracking

**Course:** CIS 387 - Analysis of Algorithms - Fall 2026 \
**Instructor:** Dr. Aaron Mininger \

## Submission Instructions

**Due Date:** Dec 11 at 11:59pm

Zip up all java files and upload to Canvas. 

Note: You may not use any AI assistance or direct outside help on this assignment. 

<br>

For 2 extra credit points, answer the following questions (leave a comment on Canvas):
1. Give an estimate of how much time you spent on this assignment.
2. How difficult did you find this assignment?
3. Was anything unclear, or is there any other feedback you would give?

Your responses will be helpful feedback for refining these assignments in future courses. 

## Grading Information

| Points | Description |
|---|---|
| 20 | Effort: Does the program compile and run? Was a reasonable attempt made? |
| 20 | Part 3a: Valid `KTState.java` implementation.|
| 35 | Part 3b: Correct implementation of state space methods.|
| 25 | Part 4: Correct `findSolution` method using recursive backtracking.|

## Setup

All the code and files needed for this homework are available on the course git repository: [`https://github.com/amininger-mu/CIS387_F26_Code`](https://github.com/amininger-mu/CIS387_F26_Code)

You will see starter files in `homework/homework6`. 

<!-- pb -->

## 1. Knight's Tour Overview

In chess, a knight moves in an L-shape (2x1 squares), as shown:

![[knight.jpg|200]]

The Knight's Tour puzzle asks you to find a sequence of knight moves that will visit every square on the chessboard with no repeats.

For example, here is a solution on a 5x5 board:

![[knight5_sol.png|300]]


In this assignment, you will use recursive backtracking to solve the Knight's Tour Puzzle. 

<!-- pb -->

## 2. Starter Code

### `Square.java`
A simple record structure that represents a square on the board (has a `row` and `col`).

### `KTState.java`
Represents the current state in the tour, initialized with a board size N and a starting square. 

### `KTStateSpace.java`
Methods that implement the state space for this problem (initial state, valid moves, and transition function).

### `KTBoardPanel.java`
A class that extends JPanel and will draw the chessboard and given knights tour solution.

### `KnightsTourSolver.java`
Contains the main method, you can run it and give a board size N. It will initialize the state and perform the backtracking search to look for a valid path, then it will draw it. 

<br>

---

## 3. Knight's Tour State Space

Your first task is to implement the state space for the Knight's Tour puzzle. 

<br>

### **3A:** `KTState.java`

Start with `KTState.java`, which holds the data that represents the current state. This is meant to be a data class, meaning you can make the variables public without any methods.

Decide how to represent the current state during the search. You will need to include such info as:
- What is the current position of the knight?
- Which squares have already been visited?
- What path has the knight taken so far?

<!-- pb -->

### **3B:** `KTStateSpace.java`

Next, move on to `KTStateSpace.java` and implement the following methods:

### `KTState initialState()`
Return the starting state (knight at corner 0, 0)

### `boolean isSolution(KTState state)`
Return true if the given state represents a solution

### `Iterable<Square> getValidMoves(KTState state)`
Return a collection of valid moves from the current knight's position (taking into account boundaries of the board and which squares have been already visited).

### `void applyMove(KTState state, Square move)`
Modifies the given state and updates the knight's position to the square give by `move`

### `void undoMove(KTState state, Square move)`
Modifies the given state and updates the knight's position so that it goes back to the previous square (before the given move). 

<br>

---

## 4. Backtracking Search

In `KnightsTourSolver.java` implement the method: `boolean findSolution(KTState state)`

**Requirements:**
1. Your solution must use recursive backtracking search. 
2. It should call the methods you wrote in the `KTSearchSpace` class via the `searchSpace` variable. 
3. Use `applyMove` and `undoMove` to modify the existing state in place (do not create copies of the state). 

**Tip:** Refer to the code examples in the lesson32 folder for guidance.

You will also need to construct the solution path (an `ArrayList<Square>`) that make up the knight's tour you found. Set this `solutionPath` in the constructor to allow the code to draw it correctly.

When everything is working, run `java KnightsTourSolver 5`. You should get the solution on page 1.

See if it can find solutions for 6x6 and 7x7 board, and try 8x8 (may take several minutes). Note that no solutions exist for boards smaller than 5x5. 




