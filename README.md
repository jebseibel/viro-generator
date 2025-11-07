# Viro Generator API

A Spring Boot REST API application for managing generator data from the Xpansiv API. This application provides full CRUD operations and the ability to sync data from an external Xpansiv endpoint.

## Features

- **Sync from Xpansiv API**: Pull generator data from the Xpansiv Connect API
- **Full CRUD Operations**: Create, Read, Update, and Delete generators
- **Advanced Search**: Search generators by name, country, type, and status
- **In-Memory Database**: Uses H2 database for development and testing
- **RESTful API**: Standard REST endpoints with proper HTTP methods
- **Exception Handling**: Global exception handling with detailed error responses

## Prerequisites

- Java 17 or higher
- Gradle (wrapper included)
- Xpansiv API credentials (optional for sync feature)

## Configuration

### API Configuration

Update the following properties in `src/main/resources/application.yml`:

```yaml
xpansiv:
  api:
    base-url: https://api.xpansiv.com
    generators-endpoint: /v1/generators/search
    key: ${XPANSIV_API_KEY:}
```

You can set the `XPANSIV_API_KEY` environment variable or update the configuration file directly.

## Running the Application

### Using Gradle Wrapper

```bash
./gradlew bootRun
```

### Using Java

```bash
./gradlew build
java -jar build/libs/viro-generator-1.0.0.jar
```

The application will start on `http://localhost:8080`

## API Endpoints

### Sync Operations

- **POST** `/api/generators/sync` - Sync generators from Xpansiv API

### CRUD Operations

- **GET** `/api/generators` - Get all generators
- **GET** `/api/generators/{id}` - Get generator by ID
- **POST** `/api/generators` - Create a new generator
- **PUT** `/api/generators/{id}` - Update an existing generator
- **DELETE** `/api/generators/{id}` - Delete a generator

### Search Operations

- **GET** `/api/generators/search?name={name}` - Search generators by name
- **GET** `/api/generators/country/{country}` - Get generators by country
- **GET** `/api/generators/type/{type}` - Get generators by type
- **GET** `/api/generators/status/{status}` - Get generators by status

## Example Requests

### Sync Generators from Xpansiv API

```bash
curl -X POST http://localhost:8080/api/generators/sync
```

### Get All Generators

```bash
curl http://localhost:8080/api/generators
```

### Get Generator by ID

```bash
curl http://localhost:8080/api/generators/1
```

### Create a New Generator

```bash
curl -X POST http://localhost:8080/api/generators \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Solar Farm Alpha",
    "type": "Solar",
    "technology": "Photovoltaic",
    "capacity": 150.5,
    "capacityUnit": "MW",
    "country": "USA",
    "state": "California",
    "status": "Active"
  }'
```

### Update a Generator

```bash
curl -X PUT http://localhost:8080/api/generators/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Solar Farm Alpha Updated",
    "capacity": 200.0,
    "status": "Active"
  }'
```

### Delete a Generator

```bash
curl -X DELETE http://localhost:8080/api/generators/1
```

### Search Generators

```bash
# Search by name
curl http://localhost:8080/api/generators/search?name=solar

# Get by country
curl http://localhost:8080/api/generators/country/USA

# Get by type
curl http://localhost:8080/api/generators/type/Solar

# Get by status
curl http://localhost:8080/api/generators/status/Active
```

## H2 Database Console

The H2 database console is available at: `http://localhost:8080/h2-console`

Connection details:
- **JDBC URL**: `jdbc:h2:mem:virogeneratordb`
- **Username**: `sa`
- **Password**: (leave empty)

## Database Schema

The application uses the following main entity:

### Generator

| Field | Type | Description |
|-------|------|-------------|
| id | Long | Primary key (auto-generated) |
| externalId | String | External ID from Xpansiv API |
| name | String | Generator name |
| type | String | Type of generator (e.g., Solar, Wind) |
| technology | String | Technology used |
| capacity | Double | Generation capacity |
| capacityUnit | String | Unit of capacity (e.g., MW) |
| country | String | Country location |
| state | String | State/province location |
| city | String | City location |
| address | String | Full address |
| latitude | Double | Latitude coordinate |
| longitude | Double | Longitude coordinate |
| status | String | Current status |
| registryId | String | Registry identifier |
| certificationStatus | String | Certification status |
| description | String | Generator description |
| commissionDate | LocalDateTime | Date commissioned |
| createdAt | LocalDateTime | Record creation timestamp |
| updatedAt | LocalDateTime | Record update timestamp |

## Technology Stack

- **Spring Boot 3.2.0** - Application framework
- **Spring Data JPA** - Data persistence
- **Spring WebFlux** - Reactive HTTP client for external API calls
- **H2 Database** - In-memory database
- **Lombok** - Boilerplate code reduction
- **Gradle** - Build tool

## Development

### Building the Project

```bash
./gradlew build
```

### Running Tests

```bash
./gradlew test
```

### Clean Build

```bash
./gradlew clean build
```

## Notes

- The application currently uses an in-memory H2 database. Data will be lost when the application stops.
- To use a persistent database, update the datasource configuration in `application.yml`
- The Xpansiv API integration requires valid API credentials
- The API endpoint structure is based on common REST patterns and may need adjustment based on actual Xpansiv API documentation

## Customization

The Generator entity model is designed to be flexible. You may need to adjust the fields based on the actual response structure from the Xpansiv API. Key files to modify:

1. `GeneratorDTO.java` - Update based on actual API response
2. `XpansivApiResponse.java` - Adjust wrapper structure
3. `Generator.java` - Add/remove entity fields
4. `application.yml` - Configure API endpoints and credentials

## License

This project is provided as-is for integration with the Xpansiv API.
