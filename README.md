# Quiz Tinença Responsable

Educational quiz game in Java about responsible pet ownership, for children and young people.
Project: Protectora Animals II (DAM 26/27) - Vicenç Sánchez Bordón.

## How to play
1. Run `Main.java`.
2. Enter your username.
3. Choose a category: Cats or Dogs.
4. Choose how many questions you want (minimum 5).
5. Answer with A, B or C (uppercase or lowercase).
6. At the end you get your score and a message. You can play again or exit.
7. When you exit, the statistics of all games are shown.

## Classes
- **Main**: entry point, replay loop and statistics.
- **QuizEngine**: game logic, answer validation, score and messages. Saves games in an ArrayList.
- **QuestionBank**: 40 questions (20 Cats, 20 Dogs) in a static array. Picks random questions by category.
- **Question**: question text, category and 3 answers.
- **Answer**: letter (A/B/C), text and whether it is correct.
- **GameRecord**: username, date and time, correct and incorrect answers.

## Technologies
Java (JDK 27), IntelliJ IDEA, Git and GitHub.