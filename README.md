# HostelHub - Student Hostel Management System

A comprehensive web-based application for managing student hostel operations including room allocation, attendance tracking, maintenance management, and financial reporting.

## Features

### 🏢 Room Management
- **Interactive Floor Plans**: Visual room allocation with drag-and-drop functionality
- **Smart Room Allocation**: Preference-based room assignment for students
- **Real-time Occupancy Tracking**: Live updates on room availability and status
- **Maintenance Management**: Request tracking and resolution system

### 👥 Student Management
- **Digital Registration**: Multi-step student onboarding process
- **Profile Management**: Comprehensive student information system
- **Attendance Tracking**: QR code-based check-in/check-out system
- **Leave Management**: Digital leave request and approval workflow

### 📊 Analytics & Reporting
- **Real-time Dashboard**: Live metrics and KPI monitoring
- **Financial Analytics**: Revenue tracking and financial reports
- **Occupancy Trends**: Historical data analysis and forecasting
- **Student Demographics**: Comprehensive statistical analysis

### 💰 Financial Management
- **Automated Billing**: Monthly rent calculation and invoicing
- **Payment Tracking**: Multiple payment method integration
- **Revenue Analytics**: Detailed financial reporting and insights
- **Outstanding Dues Management**: Automated reminder system

## Technology Stack

### Frontend
- **HTML5 & CSS3**: Modern responsive design
- **Tailwind CSS**: Utility-first styling framework
- **JavaScript (ES6+)**: Dynamic functionality and interactivity
- **ECharts.js**: Data visualization and analytics charts
- **Anime.js**: Smooth animations and micro-interactions

### Backend
- **Java Servlets**: HTTP request handling and business logic
- **JDBC**: Database connectivity and operations
- **MySQL**: Relational database management system
- **JSON**: Data exchange format
- **Gson**: Java-JSON serialization library

### Database Schema
- **Students**: Complete student information and profiles
- **Rooms**: Room details, capacity, and occupancy status
- **Hostels**: Hostel information and management
- **Allocations**: Room allocation records and history
- **Attendance**: Daily attendance tracking
- **Maintenance**: Service requests and resolution tracking
- **Payments**: Financial transactions and billing records

## Project Structure

```
HostelHub/
├── index.html                 # Main dashboard
├── students.html              # Student management
├── rooms.html                 # Room allocation
├── reports.html               # Analytics dashboard
├── main.js                    # Core JavaScript functionality
├── resources/                 # Images and assets
│   ├── hero-hostel.jpg        # Hero image
│   ├── room-interior.jpg      # Room interior
│   └── admin-office.jpg       # Admin office
├── java-backend/              # Java backend files
│   ├── HostelServlet.java     # Main API servlet
│   ├── DatabaseConnection.java # JDBC connection manager
│   ├── CORSFilter.java        # Cross-origin resource sharing
│   ├── AppContextListener.java # Application lifecycle manager
│   ├── models/                # Java model classes
│   │   ├── Student.java       # Student entity
│   │   ├── Room.java          # Room entity
│   │   ├── Hostel.java        # Hostel entity
│   │   └── Allocation.java    # Room allocation entity
│   └── web.xml               # Servlet configuration
├── interaction.md             # Interaction design document
├── design.md                  # Design style guide
├── outline.md                 # Project outline
└── README.md                  # This file
```

## Installation & Setup

### Prerequisites
- **Java Development Kit (JDK) 8 or higher**
- **Apache Tomcat 9.0 or higher**
- **MySQL 8.0 or higher**
- **Modern web browser (Chrome, Firefox, Safari, Edge)**

### Database Setup

1. **Create MySQL Database**
```sql
CREATE DATABASE hostel_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hostel_db;
```

2. **Run Database Initialization**
```bash
# Navigate to java-backend directory
cd java-backend

# Compile and run database initialization
javac -cp ".:mysql-connector-java-8.0.x.jar" DatabaseConnection.java
java -cp ".:mysql-connector-java-8.0.x.jar" DatabaseConnection
```

### Backend Deployment

1. **Compile Java Backend**
```bash
cd java-backend
javac -cp ".:lib/*" *.java models/*.java
```

2. **Deploy to Tomcat**
- Copy compiled `.class` files to `WEB-INF/classes/`
- Place MySQL JDBC driver in `WEB-INF/lib/`
- Deploy WAR file to Tomcat webapps directory

3. **Configure Database Connection**
Update database credentials in `DatabaseConnection.java`:
```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/hostel_db";
private static final String DB_USER = "your_username";
private static final String DB_PASSWORD = "your_password";
```

### Frontend Deployment

1. **Static Files**
- Place all HTML, CSS, and JavaScript files in web root
- Ensure `resources/` directory contains all images
- Configure web server to serve static content

2. **API Integration**
Update API endpoints in `main.js` if needed:
```javascript
const API_BASE_URL = '/hostelhub/api';
```

## API Endpoints

### Students API
- `GET /api/students` - List all students
- `POST /api/students` - Create new student
- `PUT /api/students/{id}` - Update student
- `DELETE /api/students/{id}` - Deactivate student

### Rooms API
- `GET /api/rooms` - List all rooms
- `POST /api/rooms/allocate` - Allocate room to student
- `PUT /api/rooms/{id}` - Update room details

### Hostels API
- `GET /api/hostels` - List all hostels
- `GET /api/hostels/{id}` - Get hostel details

### Analytics API
- `GET /api/dashboard` - Get dashboard metrics
- `GET /api/reports/occupancy` - Occupancy analytics
- `GET /api/reports/financial` - Financial reports

### Attendance API
- `POST /api/attendance` - Mark attendance
- `GET /api/attendance` - Get attendance records

### Maintenance API
- `POST /api/maintenance` - Create maintenance request
- `GET /api/maintenance` - List maintenance requests

## Usage Guide

### Getting Started
1. **Access Dashboard**: Navigate to `index.html` for system overview
2. **Register Students**: Use the student registration form with multi-step process
3. **Allocate Rooms**: Drag and drop students to available rooms
4. **Track Attendance**: Use QR code scanner for check-in/check-out
5. **Generate Reports**: Access analytics dashboard for insights

### Key Features
- **Real-time Updates**: Live occupancy and attendance tracking
- **Smart Allocation**: Preference-based room assignment
- **Comprehensive Analytics**: Data-driven decision making
- **Mobile Responsive**: Works on all device sizes
- **Export Capabilities**: PDF, Excel, and CSV report generation

## Configuration

### Database Configuration
```java
// DatabaseConnection.java
private static final String DB_URL = "jdbc:mysql://localhost:3306/hostel_db";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "password";
```

### Application Settings
```xml
<!-- web.xml -->
<context-param>
    <param-name>databaseUrl</param-name>
    <param-value>jdbc:mysql://localhost:3306/hostel_db</param-value>
</context-param>
```

## Security Considerations

### Authentication & Authorization
- Implement user authentication for admin access
- Role-based access control for different user types
- Session management with secure token handling

### Data Protection
- Input validation and sanitization
- SQL injection prevention with prepared statements
- XSS protection with proper output encoding

### Network Security
- HTTPS encryption for data transmission
- CORS configuration for cross-origin requests
- Secure cookie handling

## Performance Optimization

### Database Optimization
- Indexing on frequently queried columns
- Connection pooling for database connections
- Query optimization for large datasets

### Frontend Optimization
- Lazy loading of images and components
- Minification of CSS and JavaScript
- Browser caching strategies

### Backend Optimization
- Efficient data serialization with Gson
- Connection pooling with HikariCP
- Asynchronous request handling

## Troubleshooting

### Common Issues
1. **Database Connection Failed**
   - Check MySQL service status
   - Verify database credentials
   - Ensure JDBC driver is available

2. **Servlet Not Found**
   - Verify web.xml configuration
   - Check servlet mapping URLs
   - Ensure proper deployment

3. **CORS Errors**
   - Check CORS filter configuration
   - Verify allowed origins
   - Review preflight request handling

### Debug Mode
Enable debug logging by setting:
```java
System.setProperty("DEBUG", "true");
```

## Future Enhancements

### Planned Features
- **Mobile Application**: Native iOS and Android apps
- **AI-Powered Allocation**: Machine learning for optimal room matching
- **IoT Integration**: Smart room sensors and automation
- **Advanced Analytics**: Predictive analytics and forecasting
- **Multi-language Support**: Internationalization capabilities

### Integration Possibilities
- **Payment Gateways**: Online payment processing
- **SMS Gateway**: Automated notifications
- **Email Services**: Bulk communication system
- **Biometric Systems**: Advanced attendance tracking

## Contributing

### Development Setup
1. Fork the repository
2. Create a feature branch
3. Implement changes with tests
4. Submit a pull request

### Code Standards
- Follow Java naming conventions
- Use meaningful variable and method names
- Add comprehensive JavaDoc comments
- Maintain consistent code formatting

## License

This project is licensed under the MIT License. See LICENSE file for details.

## Support

For technical support or questions:
- Create an issue in the repository
- Check the troubleshooting section
- Review API documentation
- Contact development team

## Acknowledgments

- **Frontend Libraries**: Anime.js, ECharts.js, Tailwind CSS
- **Backend Technologies**: Java Servlet API, MySQL, Gson
- **Design Inspiration**: Modern web design principles
- **Educational Resources**: Online documentation and tutorials

---

**HostelHub** - Streamlining student accommodation management with modern technology.