import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/hostel_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";
    
    private static Connection connection = null;
    
    // Private constructor to prevent instantiation
    private DatabaseConnection() {
    }
    
    /**
     * Get a database connection
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Load MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Set connection properties
                Properties properties = new Properties();
                properties.setProperty("user", DB_USER);
                properties.setProperty("password", DB_PASSWORD);
                properties.setProperty("useSSL", "false");
                properties.setProperty("serverTimezone", "UTC");
                properties.setProperty("allowPublicKeyRetrieval", "true");
                
                // Create connection
                connection = DriverManager.getConnection(DB_URL, properties);
                
                System.out.println("Database connection established successfully!");
            } catch (ClassNotFoundException e) {
                System.err.println("MySQL JDBC Driver not found!");
                throw new SQLException("Failed to load MySQL JDBC Driver", e);
            } catch (SQLException e) {
                System.err.println("Failed to establish database connection!");
                throw e;
            }
        }
        return connection;
    }
    
    /**
     * Close the database connection
     */
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("Database connection closed successfully!");
            } catch (SQLException e) {
                System.err.println("Error closing database connection: " + e.getMessage());
            }
        }
    }
    
    /**
     * Test database connection
     * @return true if connection is successful, false otherwise
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Database connection test failed: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Initialize database schema
     */
    public static void initializeDatabase() {
        try (Connection conn = getConnection()) {
            // Create students table
            String createStudentsTable = """
                CREATE TABLE IF NOT EXISTS students (
                    student_id VARCHAR(20) PRIMARY KEY,
                    first_name VARCHAR(50) NOT NULL,
                    last_name VARCHAR(50) NOT NULL,
                    email VARCHAR(100) UNIQUE NOT NULL,
                    phone VARCHAR(15),
                    course VARCHAR(50),
                    year INT,
                    gender VARCHAR(10),
                    date_of_birth DATE,
                    emergency_contact_name VARCHAR(100),
                    emergency_contact_phone VARCHAR(15),
                    emergency_contact_relationship VARCHAR(50),
                    emergency_contact_address TEXT,
                    hostel_preference VARCHAR(10),
                    room_type_preference VARCHAR(20),
                    special_requirements TEXT,
                    status VARCHAR(20) DEFAULT 'Active',
                    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    profile_picture VARCHAR(255),
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
                ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
                """;
            
            // Create rooms table
            String createRoomsTable = """
                CREATE TABLE IF NOT EXISTS rooms (
                    room_id VARCHAR(10) PRIMARY KEY,
                    hostel_id VARCHAR(10) NOT NULL,
                    floor_number INT NOT NULL,
                    room_type VARCHAR(20) NOT NULL,
                    capacity INT NOT NULL,
                    current_occupancy INT DEFAULT 0,
                    monthly_rent DECIMAL(10,2) NOT NULL,
                    status VARCHAR(20) DEFAULT 'vacant',
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                    INDEX idx_hostel_id (hostel_id),
                    INDEX idx_status (status)
                ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
                """;
            
            // Create hostels table
            String createHostelsTable = """
                CREATE TABLE IF NOT EXISTS hostels (
                    hostel_id VARCHAR(10) PRIMARY KEY,
                    hostel_name VARCHAR(100) NOT NULL,
                    address TEXT,
                    warden_name VARCHAR(100),
                    warden_contact VARCHAR(15),
                    total_rooms INT DEFAULT 0,
                    total_capacity INT DEFAULT 0,
                    facilities JSON,
                    status VARCHAR(20) DEFAULT 'Active',
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
                ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
                """;
            
            // Create allocations table
            String createAllocationsTable = """
                CREATE TABLE IF NOT EXISTS allocations (
                    allocation_id INT AUTO_INCREMENT PRIMARY KEY,
                    student_id VARCHAR(20) NOT NULL,
                    room_id VARCHAR(10) NOT NULL,
                    allocation_date DATE NOT NULL,
                    semester VARCHAR(20),
                    academic_year VARCHAR(20),
                    status VARCHAR(20) DEFAULT 'Active',
                    check_in_date DATE,
                    check_out_date DATE,
                    room_rent DECIMAL(10,2) NOT NULL,
                    payment_status VARCHAR(20) DEFAULT 'Pending',
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
                    FOREIGN KEY (room_id) REFERENCES rooms(room_id) ON DELETE CASCADE,
                    INDEX idx_student_id (student_id),
                    INDEX idx_room_id (room_id),
                    INDEX idx_status (status)
                ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
                """;
            
            // Create attendance table
            String createAttendanceTable = """
                CREATE TABLE IF NOT EXISTS attendance (
                    attendance_id INT AUTO_INCREMENT PRIMARY KEY,
                    student_id VARCHAR(20) NOT NULL,
                    attendance_date DATE NOT NULL,
                    check_in_time TIME,
                    check_out_time TIME,
                    status VARCHAR(20) DEFAULT 'Present',
                    remarks TEXT,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
                    INDEX idx_student_id (student_id),
                    INDEX idx_attendance_date (attendance_date)
                ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
                """;
            
            // Create maintenance_requests table
            String createMaintenanceTable = """
                CREATE TABLE IF NOT EXISTS maintenance_requests (
                    request_id INT AUTO_INCREMENT PRIMARY KEY,
                    student_id VARCHAR(20) NOT NULL,
                    room_id VARCHAR(10) NOT NULL,
                    category VARCHAR(50) NOT NULL,
                    description TEXT NOT NULL,
                    priority VARCHAR(20) DEFAULT 'Medium',
                    status VARCHAR(20) DEFAULT 'Pending',
                    request_date DATE NOT NULL,
                    resolved_date DATE,
                    resolved_by VARCHAR(100),
                    remarks TEXT,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
                    FOREIGN KEY (room_id) REFERENCES rooms(room_id) ON DELETE CASCADE,
                    INDEX idx_student_id (student_id),
                    INDEX idx_room_id (room_id),
                    INDEX idx_status (status)
                ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
                """;
            
            // Create payments table
            String createPaymentsTable = """
                CREATE TABLE IF NOT EXISTS payments (
                    payment_id INT AUTO_INCREMENT PRIMARY KEY,
                    student_id VARCHAR(20) NOT NULL,
                    allocation_id INT NOT NULL,
                    amount DECIMAL(10,2) NOT NULL,
                    payment_date DATE NOT NULL,
                    payment_method VARCHAR(50),
                    transaction_id VARCHAR(100),
                    payment_status VARCHAR(20) DEFAULT 'Completed',
                    remarks TEXT,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
                    FOREIGN KEY (allocation_id) REFERENCES allocations(allocation_id) ON DELETE CASCADE,
                    INDEX idx_student_id (student_id),
                    INDEX idx_payment_date (payment_date)
                ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
                """;
            
            // Execute table creation
            conn.createStatement().execute(createStudentsTable);
            conn.createStatement().execute(createRoomsTable);
            conn.createStatement().execute(createHostelsTable);
            conn.createStatement().execute(createAllocationsTable);
            conn.createStatement().execute(createAttendanceTable);
            conn.createStatement().execute(createMaintenanceTable);
            conn.createStatement().execute(createPaymentsTable);
            
            System.out.println("Database schema initialized successfully!");
            
        } catch (SQLException e) {
            System.err.println("Error initializing database schema: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Main method for testing database connection
     */
    public static void main(String[] args) {
        System.out.println("Testing database connection...");
        
        if (testConnection()) {
            System.out.println("✓ Database connection test passed!");
            initializeDatabase();
        } else {
            System.out.println("✗ Database connection test failed!");
            System.out.println("Please ensure MySQL is running and the database exists.");
            System.out.println("Create database using: CREATE DATABASE hostel_db;");
        }
        
        closeConnection();
    }
}