# Bajaj Finserv Health - Java Qualifier Challenge

## Project Overview
This Spring Boot application automatically completes the Bajaj Finserv Health qualifier challenge by:
1. Generating a webhook on startup
2. Solving a SQL problem based on registration number
3. Submitting the solution to the webhook URL

## Requirements
- Java 24
- Maven 3.6+
- Spring Boot 4.0.0-M2

## Project Structure
```
src/main/java/com/GSAshwin/webhook/
├── App.java                    # Main application class with ApplicationRunner
├── ChallengeService.java       # Main service orchestrating the challenge flow
├── config/
│   └── RestTemplateConfig.java # RestTemplate configuration
├── dto/                        # Data Transfer Objects
│   ├── WebhookRequest.java     # Webhook generation request
│   ├── WebhookResponse.java    # Webhook generation response
│   └── SolutionRequest.java    # Solution submission request
└── service/
    ├── SqlProblemSolver.java   # SQL problem solving logic
    └── WebhookClient.java      # HTTP client for webhook APIs
```

## How It Works

### 1. Webhook Generation
On application startup, the app sends a POST request to:
```
POST https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA
```
With the body:
```json
{
  "name": "John Doe",
  "regNo": "REG12347",
  "email": "john@example.com"
}
```

### 2. SQL Problem Solving
Based on the last two digits of the registration number:
- **Odd digits** → Question 1
- **Even digits** → Question 2

The current registration number "REG12347" ends with "47" (odd), so it will solve Question 1.

### 3. Solution Submission
The solved SQL query is submitted to the webhook URL using the JWT token:
```
POST {webhook_url}
Headers:
  Authorization: {accessToken}
  Content-Type: application/json
Body:
{
  "finalQuery": "YOUR_SQL_QUERY_HERE"
}
```

## Configuration
The application uses the following configuration in `application.properties`:
- Server port: 8080
- H2 in-memory database for JPA
- Detailed logging for debugging
- RestTemplate timeout settings

## Running the Application

### Prerequisites
1. Ensure Java 24 is installed
2. Ensure Maven is installed

### Build and Run
```bash
# Navigate to the demo directory
cd demo

# Clean and build the project
mvn clean package

# Run the application
mvn spring-boot:run
```

### Alternative: Run JAR directly
```bash
# After building
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

## Expected Output
When the application runs successfully, you should see logs like:
```
Starting Bajaj Finserv Health auto-webhook SQL submitter...
Starting Bajaj Finserv Health Challenge...
Step 1: Generating webhook...
Webhook generated successfully. URL: {webhook_url}, Token: {token}...
Step 2: Solving SQL problem...
SQL problem solved. Solution: {sql_query}
Step 3: Submitting solution to webhook...
Solution submitted successfully. Response: {response}
Challenge completed successfully!
Finished.
```

## Important Notes

### SQL Problem Solutions
The current implementation contains placeholder SQL queries. You need to:
1. Access the Google Drive links provided in the challenge
2. Read the actual SQL problems
3. Update the `solveQuestion1()` and `solveQuestion2()` methods in `SqlProblemSolver.java`

### Registration Number
The current implementation uses "REG12347". You should update this in:
- `WebhookClient.java` (line with `new WebhookRequest`)
- `ChallengeService.java` (line with `String registrationNumber`)

### Error Handling
The application includes comprehensive error handling and logging. Check the console output for any issues during execution.

## Troubleshooting

### Common Issues
1. **Connection refused**: Check if the API endpoints are accessible
2. **Invalid JWT**: Ensure the access token is properly formatted
3. **SQL parsing errors**: Verify the SQL query syntax

### Debug Mode
Enable debug logging by setting in `application.properties`:
```properties
logging.level.com.GSAshwin.webhook=DEBUG
logging.level.org.springframework.web.client=DEBUG
```

## Submission Requirements
For the Bajaj Finserv Health qualifier, ensure you have:
- ✅ Working Spring Boot application
- ✅ Automatic webhook generation on startup
- ✅ SQL problem solving based on registration number
- ✅ Solution submission to webhook URL
- ✅ JWT token usage in Authorization header
- ✅ No controller/endpoint triggering the flow
- ✅ RestTemplate or WebClient implementation

## License
This project is created for the Bajaj Finserv Health Java qualifier challenge.
