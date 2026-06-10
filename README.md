# Snake Game
[![Ask DeepWiki](https://devin.ai/assets/askdeepwiki.png)](https://deepwiki.com/Mr-Parth-Kaushik-ji/SnakeGame)

A classic implementation of the Snake game developed in Java using the Swing framework for the graphical user interface.

## Overview

This project is a simple yet fully functional version of the classic Snake game. The player controls a snake, guiding it to eat apples that appear on the screen. With each apple consumed, the snake grows longer, increasing the game's difficulty. The game ends if the snake collides with the edges of the screen or with its own body.

## Features

-   Classic snake gameplay: guide a growing snake to eat apples.
-   The snake's length increases with each apple eaten.
-   Game ends on collision with walls or the snake's own body.
-   Responsive keyboard controls for movement.
-   Visual "Game Over" message on defeat.
-   Custom graphics for the snake's head, body, and the apple.

## Technical Details

The application is built using standard Java libraries:

-   **GUI:** Java Swing (`JFrame`, `JPanel`) is used to create the game window and drawing surface.
-   **Game Loop:** A `javax.swing.Timer` manages the game loop, firing `ActionEvent`s at a fixed interval to update the game state and repaint the screen.
-   **Graphics:** The Java AWT `Graphics` API is used for custom painting of the game components (snake, apple) on the `JPanel`.
-   **Input Handling:** A `KeyAdapter` listens for keyboard events (arrow keys) to control the snake's direction.

## Getting Started

### Prerequisites

-   Java Development Kit (JDK) 8 or later must be installed on your system.

### Running from the Command Line

1.  Clone the repository to your local machine:
    ```sh
    git clone https://github.com/Mr-Parth-Kaushik-ji/SnakeGame.git
    cd SnakeGame
    ```

2.  Create a directory for the compiled classes:
    ```sh
    mkdir build
    ```

3.  Compile the Java source files. The classpath must include the `src` directory so the icon resources can be found.
    ```sh
    javac -d build -cp src src/snakegame/*.java
    ```

4.  Run the game:
    ```sh
    java -cp build:src snakegame.SnakeGame
    ```
    *Note for Windows users: Use a semicolon (`;`) as the classpath separator.*
    ```sh
    java -cp "build;src" snakegame.SnakeGame
    ```

### Running in NetBeans IDE

The repository includes NetBeans project files. You can open and run the project directly in Apache NetBeans IDE.

1.  Open Apache NetBeans.
2.  Go to `File` > `Open Project...`.
3.  Navigate to the cloned repository directory and select it.
4.  Click the "Run Project" button (or press `F6`).

## Controls

Use the arrow keys on your keyboard to control the direction of the snake.

-   **↑** - Move Up
-   **↓** - Move Down
-   **←** - Move Left
-   **→** - Move Right

You cannot reverse the snake's direction (e.g., press `Left` if you are moving `Right`).
