# Weather Report Service

A simple Spring Boot web service that provides weather reports for configured regions with user authentication, webhook notifications, and scheduled data updates.

## Features

- **Weather Data Integration**: Integrates with OpenWeatherMap API for real-time weather reports
- **User Management**: Complete user registration, authentication, and API key management
- **Webhook Notifications**: Configurable webhook URLs for automated weather report notifications
- **Region Management**: Support for multiple geographic regions
- **Scheduled Updates**: Periodic crawling and storage of weather data
- **RESTful API**: Clean, authenticated REST endpoints
- **Search Functionality**: Search by region name and timestamp ranges
- **MySQL Database**: Persistent storage with proper entity relationships

## Technology Stack

- **Framework**: Spring Boot 3.5.5
- **Database**: MySQL
- **Security**: Custom API Key Authentication
- **HTTP Client**: WebClient
- **Mapping**: MapStruct
- **Testing**: Mockito
- **Build Tool**: Maven

## API Documentation

### Authentication

All endpoints (except user registration and login) require an API key in the request header:

```
x-api-key: your-api-key-here
```

### User Management Endpoints

#### Register User
```http
POST /api/v1/users/register
Content-Type: application/json

{
  "userName": "john_doe",
  "email": "john@example.com",
  "password": "securepassword123"
}
```

#### Login User
```http
POST /api/v1/users/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "securepassword123"
}
```

#### Configure Webhook URL
```http
POST /api/v1/users/webhook-url
x-api-key: your-api-key
Content-Type: application/json

{
  "email": "john@example.com",
  "webhookUrl": "https://your-webhook-endpoint.com/weather"
}
```

### Weather Endpoints

#### Get All Weather Reports
```http
GET /api/v1/weather
x-api-key: your-api-key
```

#### Get Weather by Region Name
```http
GET /api/v1/weather/search/name/{regionName}
x-api-key: your-api-key
```

#### Search Weather by Time Range
```http
GET /api/v1/weather/search/time-range?regionId=1&startDate=2024-01-01T10:00:00
x-api-key: your-api-key
```

### Region Endpoints

#### Get All Regions
```http
GET /api/v1/regions?status=active
x-api-key: your-api-key
```

## Webhook Integration

When a user has a webhook URL configured, the system automatically sends weather data to their endpoint whenever they request a single weather report.

### Webhook Payload Format

```json
{
  "region": "Lagos",
  "latitude": 6,
  "longitude": 3,
  "visibility": 10000,
  "windSpeed": 5.2,
  "degrees": 180,
  "gust": 7,
  "reportTime": 1704110400,
  "timeZone": 3600,
  "cod": 200
}
```
## Database Schema

### Key Tables

- **users**: User accounts with API keys and webhook URLs
- **regions**: Geographic regions for weather monitoring
- **weather_reports**: Historical weather data

### Entity Relationships

- WeatherEntity → RegionEntity (Many-to-One)
- UserEntity contains webhook configuration
- Regions have geographic coordinates for API calls

## Scheduled Tasks

The service includes automatic weather data updates:

- Fetches weather data for all active regions
- Stores data in the database
- 10 Seconds interval
- Error handling and logging

## Error Handling

The service includes comprehensive error handling:

- Custom exception classes (`BadRequestException`, `NotFoundException`) in a `GlobalExceptionHandler` file
- Global exception handler with standardized error responses
- Proper HTTP status codes
- Detailed error logging

### Example Error Response

```json
{
  "code": "5001",
  "statusCode": 404,
  "message": "Region does not exist",
}
```
### Commonly occuring errors

| Error Code | Meaning                   |
|------------|---------------------------|
| 1003       | MissingServletRequestParameterException (An Exception)  |
| 1004       | HttpRequestMethodNotSupportedException (An Exception)  |
| 1005       | MethodArgumentNotValidException (An Exception)  |
| 4002       | User with this email already exists  |
| 4003       | Email cannot be empty  |
| 4004       | Password cannot be empty  |
| 4005       | Invalid email or password  |
| 4006       | Account is not active  |
| 4007       | Password is incorrect  |
| 4008      | API key not found.  |
| 4009       | Unknown region status: %  |
| 4010       | Unknown user status: %  |
| 5000       | User not found |
| 5001       | Region does not exist |


## Security Features

- API key-based authentication
- Password hashing with BCrypt
- Email hashing for privacy
- Request filtering and validation
- Secure webhook calls with proper headers

## Changelog

### v1.0.0
- Initial release with core weather service functionality
- User authentication and API key management
- Webhook notification system
- Region and weather data management
- Comprehensive test suite