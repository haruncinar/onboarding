## Service Overview
The Netherlands based bank ABC has a legacy onboarding application where customers must visit branch
offices to open a new bank account. The bank ABC wants to offer more digital services to customers, one
of such initiates is to offer digital services to onboard new customers and the bank aim is to complete
onboarding process within four hours.

As part of this initiate, ABC bank needs the following information from customers.

• FirstName and Last Name
• Gender
• Date of Birth
• Phone/Mobile Number
• Email address
• Nationality
• Residential address
• Social Security Number
• A copy of ID proof (Passport) and photo.\

The service checks all these fields, and if it finds a missing or wrong data, it returns proper message to user.

It also checks the existence of the user and again returns proper message to user and stops the onboarding process.

## Running the service

This service is production-ready. Since i have used maven, first 'maven clean install' command should run to download the libraries. 

Then the service can be run simply from OnboardingApplication, without any other need.

The Database tables will be created automatically by liquibase. The details can be checked under /src/main/resources/db directory.

Tests can be found under /test/java and run.

In /postman/onboard_api_call_by_curl file a curl method can be found and used to call /onboard endpoint. Or the input can be pasted in postman and localhost:8080/onboard (POST) can be called.

Further Exposed API details can be found below:

**Api-docs:** http://localhost:8080/api-docs

**Swagger-ui:** http://localhost:8080/swagger-ui/index.html#/


## DB Architecture Overview


![db_architecture.png](db_architecture.png)