# CS320
# CS320 Software Testing, Automation, and Quality Assurance

This repository contains portfolio artifacts from CS 320. Project One involved developing and testing Contact, Task, and Appointment services using Java and JUnit. The contact service files included here demonstrate my approach to translating software requirements into code and automated unit tests. Project Two contains my summary and reflection on the testing process, including code coverage, testing techniques, and software quality.

## How can I ensure that my code, program, or software is functional and secure?

I can ensure that software is functional by defining requirements before development and testing the code against those requirements throughout the development process. In Project One, I used JUnit tests to verify valid inputs, invalid inputs, boundary conditions, and service operations. I also used EclEmma to measure code coverage and identify portions of the program that my tests were not executing. One of the most important lessons from this course was that passing tests do not necessarily mean that every relevant part of the software has been tested.

Security also depends on controlling what data and operations a program accepts. Input validation, testing invalid conditions, limiting unnecessary functionality, and reviewing code for unintended behavior can reduce opportunities for errors and misuse. Testing should continue as software changes because new code can affect functionality that previously worked correctly.

## How do I interpret user needs and incorporate them into a program?

I interpret user needs by translating them into specific software requirements that can be implemented and tested. In Project One, requirements defined constraints such as maximum field lengths, required values, and the operations that each service needed to support. I used those requirements as the basis for both the implementation and the JUnit tests.

This also gives testing an important role in interpreting user needs. Instead of only asking whether the program runs, I can ask whether its behavior actually matches what was requested. Clear requirements provide an external standard against which the finished software can be evaluated.

## How do I approach designing software?

I approach software design by breaking a larger problem into smaller components with clearly defined responsibilities and requirements. I prefer to establish what each component needs to accomplish before adding complexity, then test those components as the project develops. As additional components are added, regression testing can help determine whether new development has affected earlier functionality.

I also learned to treat testing as part of development rather than something that happens after the software is finished. I think of good tests almost as "anti-code": code deliberately written to challenge the assumptions made while developing the program. That approach helps me evaluate my own work more critically and gives me greater confidence that a finished project will continue to function as it becomes more complex.
