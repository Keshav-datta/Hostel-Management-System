import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.Connection;
import java.sql.SQLException;

@WebListener
public class AppContextListener implements ServletContextListener {
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("HostelHub Application Starting...");
        
        ServletContext context = sce.getServletContext();
        
        // Initialize database connection
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("✓ Database connection established successfully");
                
                // Initialize database schema
                DatabaseConnection.initializeDatabase();
                
                // Store connection in servlet context for global access
                context.setAttribute("databaseConnection", conn);
                
                // Load configuration parameters
                String dbUrl = context.getInitParameter("databaseUrl");
                String dbUser = context.getInitParameter("databaseUser");
                
                System.out.println("✓ Application configuration loaded");
                System.out.println("  Database URL: " + dbUrl);
                System.out.println("  Database User: " + dbUser);
                
            } else {
                System.err.println("✗ Failed to establish database connection");
            }
        } catch (SQLException e) {
            System.err.println("✗ Database connection error: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Initialize application-wide settings
        initializeApplicationSettings(context);
        
        System.out.println("✓ HostelHub Application Started Successfully!");
    }
    
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("HostelHub Application Shutting Down...");
        
        // Close database connection
        try {
            DatabaseConnection.closeConnection();
            System.out.println("✓ Database connection closed");
        } catch (Exception e) {
            System.err.println("✗ Error closing database connection: " + e.getMessage());
        }
        
        System.out.println("✓ HostelHub Application Shutdown Complete");
    }
    
    private void initializeApplicationSettings(ServletContext context) {
        // Set application-wide attributes
        context.setAttribute("appName", "HostelHub");
        context.setAttribute("appVersion", "1.0.0");
        context.setAttribute("appDescription", "Student Hostel Management System");
        
        // Initialize default settings
        context.setAttribute("defaultPageSize", 20);
        context.setAttribute("maxUploadSize", 10485760); // 10MB
        context.setAttribute("sessionTimeout", 1800); // 30 minutes
        
        System.out.println("✓ Application settings initialized");
    }
}