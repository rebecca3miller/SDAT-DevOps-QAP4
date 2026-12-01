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

## Screenshots

Below are screenshots showing the main features of the project working.

### Member API Testing

#### Retrieve All Members

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/7aaf9211-fbea-43b8-92ba-1d39a6dae310" />


#### Search Member by Name

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/04e7f302-e4d9-4bdd-be4e-960a38b065cc" />


#### Search Member by Membership Type

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/b7910bfa-0cb8-49a2-b225-049fa8ce8129" />


#### Search Member by Phone Number

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/654dfb2b-7917-4d0f-a2dc-fb4a7d9d3c85" />


### Tournament API Testing

#### Retrieve Tournaments

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/391ad50d-7fa6-448a-b773-7691414aa39c" />


#### Search Tournament by Start Date

<img width="5712" height="4284" alt="image" src="https://github.com/user-attachments/assets/aac3d6bb-cf30-44b7-9d8c-60cc0e97e10d" />


#### Search Tournament by Location

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/51f36f2e-7c56-48cc-9b1b-204daea9b2d4" />


#### Register Member to Tournament

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/c41e8da8-2bb9-43fc-9d04-194dfcfba63c" />


### Docker

#### Application Running in Docker

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/fef85710-55f6-4512-846b-ccfb8463da7c" />


### Render Deployment

#### PostgreSQL Database

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/a4d8dad2-d53f-4379-a9cc-c052c91ca040" />


#### Successful API Deployment

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/6cb9271d-ec1d-4065-b9b9-0456a6a9fc20" />


#### Live API Testing

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/269b4d48-f71e-4835-bbf5-bc298bdb80be" />

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/3e70b1c0-a00a-4847-a4b5-ca9d7f39f284" />

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/08f65517-4a33-464d-a9be-60afe95b4b78" />

<img width="4032" height="3024" alt="image" src="https://github.com/user-attachments/assets/7e37beb0-1b7b-42b8-83c2-ad17fe9265ea" />

