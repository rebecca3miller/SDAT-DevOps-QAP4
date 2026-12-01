# Golf Club Membership and Tournament API

## About the Project

This project is a REST API for managing members and tournaments for a golf club. I built the project using Java and Spring Boot with PostgreSQL as the database.

The API allows members and tournaments to be added and retrieved. It also allows members to be registered for tournaments and includes different search options for finding members and tournaments.

For this project I also used Docker to containerize the application and Render to deploy the API and PostgreSQL database online.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker
- Docker Compose
- Postman
- Render
- GitHub

## Member Features

The Member API allows me to:

- Add a new member
- Retrieve all members
- Retrieve a member by ID
- Search for a member by name
- Search for members by membership type
- Search for a member by phone number

Each member stores information such as their name, address, email, phone number, membership start date and membership type.

## Tournament Features

The Tournament API allows me to:

- Add a new tournament
- Retrieve tournaments
- Retrieve a tournament by ID
- Search for tournaments by start date
- Search for tournaments by location
- Register a member for a tournament

Each tournament stores its start date, end date, location, entry fee, cash prize amount and participating members.

## Search Endpoints

Some of the search endpoints I created are:

### Search Member by Name

```text
GET /api/members/searchByName/{memberName}
```

Example:

```text
GET /api/members/searchByName/Jason%20Macky
```

### Search Member by Membership Type

```text
GET /api/members/searchByMembershipType/{membershipType}
```

Example:

```text
GET /api/members/searchByMembershipType/Annual
```

### Search Member by Phone Number

```text
GET /api/members/searchByPhone/{memberPhone}
```

### Search Tournament by Start Date

```text
GET /api/tournaments/searchByStartDate/{startDate}
```

Example:

```text
GET /api/tournaments/searchByStartDate/2030-10-01
```

### Search Tournament by Location

```text
GET /api/tournaments/searchByLocation/{location}
```

If the location has spaces, `%20` can be used in the URL in Postman.

## Testing

I used Postman throughout the project to test my API endpoints.

I tested adding and retrieving members and tournaments, the different search endpoints, and registering a member for a tournament. I first tested the API locally and then tested it again using my deployed Render URL.

The Render tests confirmed that the deployed API was able to communicate with the PostgreSQL database and successfully save and retrieve data.

## Docker

I added Docker support to the project so the Spring Boot application can run inside a container.

The project includes:

- `Dockerfile`
- `docker-compose.yml`

### Build the Docker Image

```bash
docker build -t golf-club-api .
```

### Start the Application

```bash
docker compose up
```

### Stop the Application

```bash
docker compose down
```

I tested the application in Postman while it was running through Docker to make sure the API could still communicate with PostgreSQL.

## Environment Variables

Database information is handled using environment variables instead of putting passwords directly into the project.

The application uses:

```text
DB_URL
DB_USERNAME
DB_PASSWORD
```

My local `.env` file is ignored by Git so my database password is not uploaded to GitHub.

## Cloud Deployment

For the cloud deployment portion of the project, I used Render.

I created a PostgreSQL database on Render and then deployed my Dockerized Spring Boot API as a Render Web Service.

The deployed application uses environment variables to connect the Spring Boot API to the Render PostgreSQL database.

After the deployment was successful, I tested the public Render API URL using Postman. I was able to add and retrieve members and tournaments and use my search endpoints successfully.

## Issues I Ran Into

One issue I ran into was connecting the Docker container to the PostgreSQL database running on my computer. Since `localhost` inside the Docker container refers to the container itself, I had to use `host.docker.internal` so the application could connect to PostgreSQL on my computer.

I also had a small issue with the formatting of my `docker-compose.yml` file. After fixing the YAML formatting, Docker Compose was able to start the application correctly.

When deploying to Render, I had to change the server port so Render could provide the port through an environment variable while still allowing the project to use port 8080 locally.

```properties
server.port=${PORT:8080}
```

After setting up the Render database connection information as environment variables, the API deployed successfully and I was able to test it through its public URL.

## What I Learned

This project helped me understand more about how the different parts of an application work together. I was able to build the REST API, connect it to PostgreSQL, containerize it with Docker and then deploy it online.

The biggest thing I learned was the difference between running an application locally and running it inside Docker or in the cloud. I also got more practice using environment variables so database credentials do not have to be stored directly in the code.

## Project Status

The Golf Club API is working locally, through Docker and through the deployed Render web service. The main member and tournament functionality was tested using Postman.
