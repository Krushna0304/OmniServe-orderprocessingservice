# OmniServe Order Processing Service

This repository contains two main modules:

- **commondblib**: Shared library for common database entities, DTOs, repositories, and events.
- **orderprocessingservice**: Microservice for processing orders, handling suppliers, and managing shipments.

## Project Structure

```
commondblib/
  └── src/main/java/com/omniserve/commondblib/
      ├── dto/           # Data Transfer Objects
      ├── entity/        # JPA Entities
      ├── event/         # Event classes
      ├── repository/    # Spring Data JPA Repositories
      └── state/         # State enums/classes
orderprocessingservice/
  └── src/main/java/com/omniserve/orderprocessingservice/
      ├── controller/    # REST Controllers
      └── service/       # Service classes
```

## Getting Started

### Prerequisites
- Java 17 or later
- Maven 3.6+
- (Optional) Docker for database

### Build and Run

1. **Clone the repository:**
   ```sh
   git clone https://github.com/Krushna0304/OmniServe-orderprocessingservice.git
   cd OmniServe-orderprocessingservice
   ```
2. **Build all modules:**
   ```sh
   mvn clean install
   ```
3. **Run the services:**
   ```sh
   cd orderprocessingservice
   mvn spring-boot:run
   ```

## Features
- Modular architecture with shared database library
- Order processing and supplier management
- Shipment event handling
- Spring Boot, Spring Data JPA

## Configuration
Edit `src/main/resources/application.yml` in each module to configure database and service properties.

## Testing
Run tests with:
```sh
mvn test
```

## Contributing
Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

## License
[MIT](LICENSE)
