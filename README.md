              **Banking AI Customer Care Support for Issue Assistant**
Project Setup & Execution Guide
Prerequisites
•	Java 21 SDK installed on your system
•	IntelliJ IDEA (recommended IDE)
•	Maven (optional if using IntelliJ’s built-in Maven)
•	Postman or Insomnia (for REST API testing)
•	OpenAI API Key

Project Setup Steps
1.	Extract the ZIP File
o	Download and extract the provided ZIP project file to your local system.
2.	Import Project into IntelliJ IDEA
o	Open IntelliJ IDEA
o	Select File → Open
o	Choose the extracted project directory
o	When prompted, select Maven as the build tool
3.	Maven Build & Dependency Sync
o	If Maven is installed locally, you may run:
o	mvn clean install
o	Alternatively, use IntelliJ IDEA Maven Sync to download dependencies and build the project.
o	Ensure the project compiles successfully without errors.

Environment Variable Configuration
Before running the application, configure the following environment variable:
•	OPENAI_API_KEY
o	Set your OpenAI API key as an environment variable.
Example:
•	Windows (PowerShell)
•	setx OPENAI_API_KEY "your_openai_api_key"
Restart the IDE or terminal after setting the variable.
Running the Application
1.	Locate the Spring Boot main class
2.	Run the application using:
o	IntelliJ Run configuration, or
o	Maven command:
o	mvn spring-boot:run
Once started, the AI Customer Support System will be up and running.
API Testing
•	Use Postman or Insomnia to test the exposed REST APIs.
•	Send requests to the configured endpoints to interact with the AI-powered customer support system.
