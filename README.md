# XML Converter Application

A web application for converting and managing XML files with support for multiple conversion formats.

## Tech Stack

### Backend

-   **Java 21**
-   **Spring Boot 3.x**
-   **Maven**

### Frontend

-   **React**
-   **JavaScript**
-   **Axios** (for API calls)
-   **Modern UI components**

## Quick Start for End Users

**Chỉ cần có Docker Desktop!**

Xem hướng dẫn chi tiết tại [DEPLOYMENT.md](DEPLOYMENT.md)

```bash
# Tải file docker-compose.prod.yml về máy, sau đó chạy:
docker-compose -f docker-compose.prod.yml up -d
```

Truy cập: http://localhost:3000

## For Developers

### Local Development

#### Backend

-   Java Development Kit (JDK) 21
-   Maven 3.6+

#### Frontend

-   Node.js 16+ and npm/yarn

### Build and Push Docker Images

Xem hướng dẫn tại [BUILD_AND_PUSH.md](BUILD_AND_PUSH.md)

```bash
# Build
docker-compose build

# Push to Docker Hub (requires login)
# See BUILD_AND_PUSH.md for details
```

### Docker Deployment

-   Docker 20.10+
-   Docker Compose 2.0+

## Project Structure

```
convertXML/
├── src/                 # Spring Boot backend source
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── frontend/            # React application
│   ├── src/
│   │   ├── components/
│   │   ├── services/
│   │   └── ...
│   └── package.json
├── Dockerfile          # Backend Docker configuration
├── docker-compose.yml  # Docker orchestration
├── pom.xml             # Maven configuration
└── README.md
```

## Prerequisites

### Local Development

#### Backend

-   Java Development Kit (JDK) 21
-   Maven 3.6+

#### Frontend

-   Node.js 16+ and npm/yarn

### Docker Deployment

-   Docker 20.10+
-   Docker Compose 2.0+

## Setup Instructions

### Option 1: Local Development

#### Backend Setup

1.  Build the project (from root directory):

    ```bash
    mvn clean install
    ```

2.  Run the Spring Boot application:

    ```bash
    mvn spring-boot:run
    ```

    The backend server will start on `http://localhost:8080`

#### Frontend Setup

1.  Navigate to the frontend directory:

    ```bash
    cd frontend
    ```

2.  Install dependencies:

    ```bash
    npm install
    # or
    yarn install
    ```

3.  Start the development server:

    ```bash
    npm start
    # or
    yarn start
    ```

    The frontend will start on `http://localhost:3000`

### Option 2: Docker Deployment

1.  Build and start all services:

    ```bash
    docker-compose up --build
    ```

2.  Or run in background:

    ```bash
    docker-compose up -d
    ```

3.  Stop services:

    ```bash
    docker-compose down
    ```

4.  View logs:

    ```bash
    docker-compose logs -f
    ```

**Access the application:**

-   Frontend: `http://localhost:3000`
-   Backend API: `http://localhost:8080`

## API Endpoints

-   `POST /api/convert` - Convert XML file to specified format
-   Additional endpoints as implemented in the controllers

## Usage

### Local Development

1.  Start the backend server from root directory: `mvn spring-boot:run`
2.  Start the frontend server: `cd frontend && npm start`
3.  Open `http://localhost:3000` in your browser
4.  Upload an XML file through the web interface
5.  Select desired output format
6.  Download the converted file

### Docker

1.  Run `docker-compose up`
2.  Open `http://localhost:3000` in your browser
3.  Use the application as described above

## Development

### Backend (Root Directory)

-   Main application: `src/main/java/`
-   Controllers: Handle API requests
-   Services: Business logic for XML conversion
-   Resources: Configuration files

### Frontend (`frontend/` directory)

-   Components: `frontend/src/components/`
-   API Services: `frontend/src/services/`
-   Main App: `frontend/src/App.js`

## Contributing

1.  Fork the repository
2.  Create a feature branch
3.  Commit your changes
4.  Push to the branch
5.  Create a Pull Request

## License

This project is licensed under the MIT License.

## Contact

For questions or support, please contact the development team.

docker-compose down

docker-compose build --no-cache

docker-compose up
