# COM1008 - Software Engineering


[Lines in square brackets are placeholders or instructions; you should replace them with the appropriate information. Please ensure no placeholder text is left in the final version (including this line, and the Lines below).]

[As this is a markdown file, you should edit it in a IDE or text editor that supports markdown - don't use Microsoft Word or other word processors. For more information on markdown, see: https://www.markdownguide.org/]

[** Before you submit, preview the rendered version of the file to ensure it is formatted correctly. Gitlab will render the markdown file as HTML, so please check the output is correct. Also, you can use an IDE or text editor that supports markdown to preview the file (e.g., VSCode). ** ] 

# Assignment 1 - Report

**Student Name: Allexis James Panlilio**

**Student ID: ap02856**

## 1.1 Proto Personas

### Persona 1

 ** Emma, the Movie Enthusiast**

Emma is a 24-year-old university student studying film. She watches 4–5 movies per week and likes to discover indie and foreign films. She uses streaming services frequently and enjoys discussing movies online with friends. She finds it frustrating when recommendation engines repeat the same suggestions or don’t cater to her specific taste.

### Persona 2

** David, the Busy Parent**

David is a 39-year-old father of two and works full-time as a project manager. He only gets a couple of hours a week to relax and prefers watching light-hearted or action movies with his wife. He wants quick and accurate suggestions based on mood or time available, as he doesn't have the patience to scroll endlessly through recommendations.

## 1.2 Scenario

** Emma's Friday Night Dilemma**

It’s Friday night and Emma wants to watch something unique—maybe a French drama or an indie horror film. She opens FlickFinder and filters by genre, language, and IMDb rating. Within seconds, she has a curated list of titles matching her preferences. She finds a hidden gem and shares it with her friends through the app’s social feature.

## 1.3 User Stories

### User Story 1

** As a movie enthusiast**

I want to filter movies by genre and language so that I can discover foreign films that match my interests.


### User Story 2

** As a busy user**

I want quick recommendations based on my available time so that I can find a movie without wasting time browsing.

### User Story 3

** As a casual viewer**

I want to sort movies by IMDb rating so that I can choose from the highest-rated films first.

### User Story 4

** As a user with niche tastes**

I want to search for indie films by theme so that I can easily find films that are not mainstream.

### User Story 5

** As a social user**

I want to share movies directly from the app so that I can recommend films to my friends easily.

### User Story 6

** As a returning user**

I want to see a history of movies I’ve watched or searched for so that I don’t accidentally rewatch something I didn’t enjoy.

## 2 Critical Analysis and Reflection

### 2.1 Reflection

This project provided a solid opportunity to deepen my understanding of backend API development using Java, Javalin, and SQLite. One major success was implementing all must-have and should-have requirements, including complex SQL JOIN operations to link movie and person data. I was able to apply object-oriented design principles effectively to structure the model, controller, and DAO layers.

Another strength was debugging and resolving runtime issues, especially related to file paths and database connectivity. Fixing the classpath reference to the SQLite database ensured that endpoints returned real data, not errors. This experience improved my ability to trace and solve bugs.

Testing is one area I would improve. While core functionality works as expected in the browser, I want to expand automated integration and unit test coverage using mock objects and test databases. 

Overall, the project helped reinforce modular development and API-first thinking, with a focus on database interaction, RESTful routing, and end-to-end flow validation.


### 2.2 Professional Aspects

From a professional perspective, this project touches on several key aspects of software engineering. First, maintainability was supported by following the Model-View-Controller pattern, separating logic cleanly across DAO, controller, and model classes. 

In terms of architecture, the use of Javalin as a lightweight web framework kept the backend simple and fast, ideal for prototyping. The SQLite database was sufficient for local testing.

Legal and ethical concerns are also relevant, especially if FlickFinder were to use third-party APIs or host user data. Developers would need to ensure compliance with data protection laws (e.g., GDPR), including user consent for storing history or preferences.

Sustainability considerations include reducing server load mainly through efficient queries. Logging, monitoring, and documentation would also be needed in a professional environment to support long-term sustainability and collaboration.

This project also emphasized communication and clarity through API documentation and markdown reporting. These skills are vital in real-world development teams, ensuring others can understand and extend your work.


## 3. References

Javalin. *Javalin Documentation*. Available at: https://javalin.io/documentation (Accessed: 7 May 2025).

W3Schools. *Java JDBC Tutorial*. Available at: https://www.w3schools.blog/jdbc-tutorial (Accessed: 7 May 2025).

GeeksforGeeks. *How to Connect Java Application with MySQL Database*. Available at: https://www.geeksforgeeks.org/how-to-connect-java-application-with-mysql-database (Accessed: 7 May 2025).

GeeksforGeeks. *Introduction to REST API*. Available at: https://www.geeksforgeeks.org/rest-api-introduction (Accessed: 8 May 2025).

GeeksforGeeks. *SQL Joins – Explained*. Available at: https://www.geeksforgeeks.org/sql-join-set-1-inner-left-right-and-full-joins (Accessed: 9 May 2025).

Oracle. *JDBC Overview*. Available at: https://docs.oracle.com/javase/8/docs/technotes/guides/jdbc (Accessed: 11 May 2025).

GeeksforGeeks. *Model-View-Controller (MVC) Architecture*. Available at: https://www.geeksforgeeks.org/mvc-design-pattern (Accessed: 11 May 2025).
