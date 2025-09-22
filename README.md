\# Campus Course \& Records Manager (CCRM)



\## Project Overview



\[cite\_start]The \*\*Campus Course \& Records Manager (CCRM)\*\* is a console-based Java application built to handle the core administrative tasks of an academic institute\[cite: 2]. \[cite\_start]It provides a menu-driven interface to manage student records, course catalogs, enrollments, and grading, demonstrating a wide range of core and advanced Java SE features\[cite: 1].



---



\## Features



\* \[cite\_start]\*\*Student Management\*\*: Add, list, update, and deactivate student records\[cite: 2, 1].

\* \[cite\_start]\*\*Course Management\*\*: Create, list, search, and filter courses, as well as assign instructors\[cite: 2, 1].

\* \[cite\_start]\*\*Enrollment \& Grading\*\*: Handle student enrollment in courses, record marks, compute GPA, and generate transcripts\[cite: 2, 1].

\* \[cite\_start]\*\*File Utilities\*\*: Import and export data using CSV-like text files and perform backups to timestamped folders using Java NIO.2\[cite: 2, 1].



---



\## Technical Stack \& Concepts Demonstrated



This project is built using \*\*Java SE\*\* and showcases the following technical concepts as required by the project statement:



\* \[cite\_start]\*\*Object-Oriented Programming\*\*: Encapsulation, Inheritance, Abstraction, and Polymorphism\[cite: 4].

\* \[cite\_start]\*\*Core Java\*\*: Packages, primitive types, control structures (if-else, switch, loops), arrays, and strings\[cite: 3].

\* \*\*Advanced Concepts\*\*:

&nbsp;   \* \[cite\_start]Interfaces and Abstract Classes\[cite: 4].

&nbsp;   \* \[cite\_start]Nested Classes (static and inner)\[cite: 4].

&nbsp;   \* \[cite\_start]Enums with constructors and fields (e.g., `Semester`, `Grade`)\[cite: 4].

&nbsp;   \* \[cite\_start]Functional Interfaces \& Lambda Expressions (for comparators and filters)\[cite: 4].

&nbsp;   \* \[cite\_start]Exception Handling (custom checked and unchecked exceptions)\[cite: 5].

\* \*\*Modern Java APIs\*\*:

&nbsp;   \* \[cite\_start]\*\*NIO.2\*\*: For robust file operations using `Path` and `Files` APIs\[cite: 5].

&nbsp;   \* \[cite\_start]\*\*Streams API\*\*: For data processing, filtering, and aggregation\[cite: 5].

&nbsp;   \* \[cite\_start]\*\*Date/Time API\*\*: For handling all date-related fields and timestamps\[cite: 5].

\* \*\*Design Patterns\*\*:

&nbsp;   \* \[cite\_start]\*\*Singleton\*\*: Used for application configuration (`AppConfig`)\[cite: 5].

&nbsp;   \* \[cite\_start]\*\*Builder\*\*: Used for flexible `Course` object creation\[cite: 5].



---



\## How to Run



1\.  \*\*Prerequisites\*\*: Ensure you have JDK 11 or a higher version installed.

2\.  \*\*Compile\*\*: Open a terminal, navigate to the `src` directory, and run the Java compiler:

&nbsp;   ```bash

&nbsp;   javac edu/ccrm/cli/Main.java

&nbsp;   ```

3\.  \*\*Run\*\*: From the same `src` directory, execute the main class:

&nbsp;   ```bash

&nbsp;   java edu.ccrm.cli.Main

&nbsp;   ```

4\.  \*\*Run with Assertions\*\*: To enable assertions as required, use the `-ea` flag:

&nbsp;   ```bash

&nbsp;   java -ea edu.ccrm.cli.Main

&nbsp;   ```



---



\## Required Java Notes



\### Evolution of Java



\[cite\_start]A brief timeline of major Java releases and their key features\[cite: 3].



\* \*\*1995\*\*: Java 1.0 is released by Sun Microsystems.

\* \*\*2004\*\*: Java 5.0 (Tiger) introduces significant language features like Generics, Enums, and Annotations.

\* \*\*2014\*\*: Java 8 marks a major evolution with the introduction of Lambda Expressions, the Stream API, and a new Date/Time API.

\* \*\*2018\*\*: Java 11 becomes a new Long-Term Support (LTS) version, solidifying modern features.



\### Java ME vs. SE vs. EE



\[cite\_start]A comparison of the Java platforms\[cite: 3].



| Platform                      | Primary Use                               |

| ----------------------------- | ----------------------------------------- |

| \*\*Java ME\*\* (Micro Edition)   | Mobile devices, embedded systems          |

| \*\*Java SE\*\* (Standard Edition)| Desktop, servers, console applications    |

| \*\*Java EE\*\* (Enterprise Edition) | Large-scale, web, and enterprise systems|



\### Java Architecture: JDK, JRE, JVM



\[cite\_start]An overview of the Java platform components\[cite: 3].



\* \*\*JVM (Java Virtual Machine)\*\*: An abstract machine that executes Java bytecode, enabling platform independence.

\* \*\*JRE (Java Runtime Environment)\*\*: The software package that provides the JVM and the necessary libraries to \*run\* Java applications.

\* \*\*JDK (Java Development Kit)\*\*: A superset of the JRE that includes tools to \*develop\* Java applications, such as the compiler (`javac`).



---



