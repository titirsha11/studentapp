import java.util.Scanner;
            public class App {
                public static void main(String[] args) {
                    Scanner scanner = new Scanner(System.in);
                    while (true) {
                        System.out.println("\n--- Java Programming Learning App ---");
                        System.out.println("1. Java Basics");
                        System.out.println("2. Object-Oriented Programming");
                        System.out.println("3. Advanced Java");
                        System.out.println("4. Exercises (GitHub)");
                        System.out.println("5. Exercises (GeeksforGeeks)");
                        System.out.println("6. Doubt Solving Bot");
                        System.out.println("7. Exit");
                        System.out.print("Select an option: ");
                        int choice = scanner.nextInt();
                        scanner.nextLine();
                        switch (choice) {
                            case 1:
                                showJavaBasics();
                                break;
                            case 2:
                                showOOP();
                                break;
                            case 3:
                                showAdvancedJava();
                                break;
                            case 4:
                                showGitHubExercises();
                                break;
                            case 5:
                                showGFGExercises();
                                break;
                            case 6:
                                doubtSolvingBot(scanner);
                                break;
                            case 7:
                                System.out.println("Goodbye!");
                                scanner.close();
                                return;
                            default:
                                System.out.println("Invalid option. Try again.");
                        }
                    }
                    }
                }

                
                private static void doubtSolvingBot(Scanner scanner) {
                    System.out.println("\n--- Doubt Solving Bot ---");
                    System.out.println("Type your Java question (or type 'exit' to return to main menu):");
                    while (true) {
                        System.out.print("You: ");
                        String question = scanner.nextLine().trim().toLowerCase();
                        if (question.equals("exit")) {
                            System.out.println("Returning to main menu.");
                            break;
                        }
                    
                        if (question.contains("array")) {
                            System.out.println("Bot: In Java, arrays are used to store multiple values in a single variable. Example: int[] arr = new int[5];");
                        } else if (question.contains("inheritance")) {
                            System.out.println("Bot: Inheritance allows a class to acquire properties and methods of another class using 'extends'.");
                        } else if (question.contains("polymorphism")) {
                            System.out.println("Bot: Polymorphism allows objects to be treated as instances of their parent class. It is achieved via method overriding and overloading.");
                        } else if (question.contains("exception")) {
                            System.out.println("Bot: Exceptions are handled in Java using try-catch blocks. Example: try { ... } catch(Exception e) { ... }");
                        } else if (question.contains("oop") || question.contains("object oriented")) {
                            System.out.println("Bot: OOP stands for Object-Oriented Programming. Main concepts: Encapsulation, Inheritance, Polymorphism, Abstraction.");
                        } else if (question.contains("class") && question.contains("object")) {
                            System.out.println("Bot: A class is a blueprint; an object is an instance of a class.");
                        } else if (question.contains("main method")) {
                            System.out.println("Bot: The main method is the entry point: public static void main(String[] args) { }");
                        } else if (question.contains("interface")) {
                            System.out.println("Bot: An interface in Java is a reference type, similar to a class, that can contain only constants, method signatures, default methods, static methods, and nested types.");
                        } else {
                            System.out.println("Bot: Sorry, I don't know the answer. Try searching on Google or Stack Overflow:");
                            System.out.println("https://www.google.com/search?q=" + question.replace(" ", "+"));
                            System.out.println("https://stackoverflow.com/search?q=" + question.replace(" ", "+"));
                        }
                    }
                }

                private static void showJavaBasics() {
                    System.out.println("\n--- Java Basics ---");
                    System.out.println("1. Introduction to Java");
                    System.out.println("2. Data Types and Variables");
                    System.out.println("3. Operators");
                    System.out.println("4. Control Statements (if, switch, loops)");
                    System.out.println("5. Arrays");
                    System.out.println("6. Methods");
                    System.out.println("7. Input/Output");
                    System.out.println("Lecture: https://www.javatpoint.com/java-tutorial");
                }

                private static void showOOP() {
                    System.out.println("\n--- Object-Oriented Programming ---");
                    System.out.println("1. Classes and Objects");
                    System.out.println("2. Inheritance");
                    System.out.println("3. Polymorphism");
                    System.out.println("4. Abstraction");
                    System.out.println("5. Encapsulation");
                    System.out.println("Lecture: https://www.geeksforgeeks.org/object-oriented-programming-oops-concept-in-java/");
                }

                private static void showAdvancedJava() {
                    System.out.println("\n--- Advanced Java ---");
                    System.out.println("1. Exception Handling");
                    System.out.println("2. Multithreading");
                    System.out.println("3. Collections Framework");
                    System.out.println("4. File Handling");
                    System.out.println("5. JDBC");
                    System.out.println("6. Networking");
                    System.out.println("Lecture: https://www.tutorialspoint.com/advanced_java/index.htm");
                }

                private static void showGitHubExercises() {
                    System.out.println("\n--- Java Exercises on GitHub ---");
                    System.out.println("1. https://github.com/TheAlgorithms/Java");
                    System.out.println("2. https://github.com/egalli64/jex");
                    System.out.println("3. https://github.com/JavaBeginners/Java-Exercises");
                }

                private static void showGFGExercises() {
                    System.out.println("\n--- Java Exercises on GeeksforGeeks ---");
                    System.out.println("1. https://practice.geeksforgeeks.org/explore/?category%5B%5D=Java");
                    System.out.println("2. https://www.geeksforgeeks.org/java-programming-examples/");
                }
