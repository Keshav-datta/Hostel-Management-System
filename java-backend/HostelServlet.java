import models.Student;
import models.Room;
import models.Allocation;
import models.Hostel;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

@WebServlet("/api/*")
public class HostelServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Gson gson = new Gson();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        String pathInfo = request.getPathInfo();
        PrintWriter out = response.getWriter();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                // Root API endpoint
                JsonObject info = new JsonObject();
                info.addProperty("name", "HostelHub API");
                info.addProperty("version", "1.0");
                info.addProperty("status", "running");
                out.print(gson.toJson(info));
            } else if (pathInfo.equals("/students")) {
                handleGetStudents(request, response, out);
            } else if (pathInfo.equals("/rooms")) {
                handleGetRooms(request, response, out);
            } else if (pathInfo.equals("/hostels")) {
                handleGetHostels(request, response, out);
            } else if (pathInfo.equals("/allocations")) {
                handleGetAllocations(request, response, out);
            } else if (pathInfo.equals("/dashboard")) {
                handleGetDashboardData(request, response, out);
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                JsonObject error = new JsonObject();
                error.addProperty("error", "Endpoint not found");
                error.addProperty("path", pathInfo);
                out.print(gson.toJson(error));
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            JsonObject error = new JsonObject();
            error.addProperty("error", "Internal server error");
            error.addProperty("message", e.getMessage());
            out.print(gson.toJson(error));
            e.printStackTrace();
        } finally {
            out.flush();
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        String pathInfo = request.getPathInfo();
        PrintWriter out = response.getWriter();
        
        try {
            if (pathInfo.equals("/students")) {
                handleCreateStudent(request, response, out);
            } else if (pathInfo.equals("/rooms/allocate")) {
                handleAllocateRoom(request, response, out);
            } else if (pathInfo.equals("/attendance")) {
                handleMarkAttendance(request, response, out);
            } else if (pathInfo.equals("/maintenance")) {
                handleCreateMaintenanceRequest(request, response, out);
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                JsonObject error = new JsonObject();
                error.addProperty("error", "Endpoint not found");
                out.print(gson.toJson(error));
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            JsonObject error = new JsonObject();
            error.addProperty("error", "Internal server error");
            error.addProperty("message", e.getMessage());
            out.print(gson.toJson(error));
            e.printStackTrace();
        } finally {
            out.flush();
        }
    }
    
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        String pathInfo = request.getPathInfo();
        PrintWriter out = response.getWriter();
        
        try {
            if (pathInfo.startsWith("/students/")) {
                handleUpdateStudent(request, response, out);
            } else if (pathInfo.startsWith("/rooms/")) {
                handleUpdateRoom(request, response, out);
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                JsonObject error = new JsonObject();
                error.addProperty("error", "Endpoint not found");
                out.print(gson.toJson(error));
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            JsonObject error = new JsonObject();
            error.addProperty("error", "Internal server error");
            error.addProperty("message", e.getMessage());
            out.print(gson.toJson(error));
            e.printStackTrace();
        } finally {
            out.flush();
        }
    }
    
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        String pathInfo = request.getPathInfo();
        PrintWriter out = response.getWriter();
        
        try {
            if (pathInfo.startsWith("/students/")) {
                handleDeleteStudent(request, response, out);
            } else if (pathInfo.startsWith("/allocations/")) {
                handleDeleteAllocation(request, response, out);
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                JsonObject error = new JsonObject();
                error.addProperty("error", "Endpoint not found");
                out.print(gson.toJson(error));
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            JsonObject error = new JsonObject();
            error.addProperty("error", "Internal server error");
            error.addProperty("message", e.getMessage());
            out.print(gson.toJson(error));
            e.printStackTrace();
        } finally {
            out.flush();
        }
    }
    
    // Handler methods for GET requests
    private void handleGetStudents(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException {
        
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE 1=1";
        
        // Add filters if present
        String course = request.getParameter("course");
        String year = request.getParameter("year");
        String status = request.getParameter("status");
        
        if (course != null && !course.isEmpty()) {
            sql += " AND course = ?";
        }
        if (year != null && !year.isEmpty()) {
            sql += " AND year = ?";
        }
        if (status != null && !status.isEmpty()) {
            sql += " AND status = ?";
        }
        
        sql += " ORDER BY last_name, first_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            int paramIndex = 1;
            if (course != null && !course.isEmpty()) {
                stmt.setString(paramIndex++, course);
            }
            if (year != null && !year.isEmpty()) {
                stmt.setInt(paramIndex++, Integer.parseInt(year));
            }
            if (status != null && !status.isEmpty()) {
                stmt.setString(paramIndex++, status);
            }
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getString("student_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setCourse(rs.getString("course"));
                student.setYear(rs.getInt("year"));
                student.setGender(rs.getString("gender"));
                student.setDateOfBirth(rs.getDate("date_of_birth"));
                student.setStatus(rs.getString("status"));
                student.setRegistrationDate(rs.getTimestamp("registration_date"));
                student.setProfilePicture(rs.getString("profile_picture"));
                
                students.add(student);
            }
        }
        
        out.print(gson.toJson(students));
    }
    
    private void handleGetRooms(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException {
        
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms WHERE 1=1";
        
        // Add filters if present
        String hostelId = request.getParameter("hostelId");
        String status = request.getParameter("status");
        String roomType = request.getParameter("roomType");
        
        if (hostelId != null && !hostelId.isEmpty()) {
            sql += " AND hostel_id = ?";
        }
        if (status != null && !status.isEmpty()) {
            sql += " AND status = ?";
        }
        if (roomType != null && !roomType.isEmpty()) {
            sql += " AND room_type = ?";
        }
        
        sql += " ORDER BY hostel_id, floor_number, room_id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            int paramIndex = 1;
            if (hostelId != null && !hostelId.isEmpty()) {
                stmt.setString(paramIndex++, hostelId);
            }
            if (status != null && !status.isEmpty()) {
                stmt.setString(paramIndex++, status);
            }
            if (roomType != null && !roomType.isEmpty()) {
                stmt.setString(paramIndex++, roomType);
            }
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Room room = new Room();
                room.setRoomId(rs.getString("room_id"));
                room.setHostelId(rs.getString("hostel_id"));
                room.setFloorNumber(rs.getInt("floor_number"));
                room.setRoomType(rs.getString("room_type"));
                room.setCapacity(rs.getInt("capacity"));
                room.setCurrentOccupancy(rs.getInt("current_occupancy"));
                room.setMonthlyRent(rs.getDouble("monthly_rent"));
                room.setStatus(rs.getString("status"));
                
                // Get students for this room
                List<String> students = getStudentsForRoom(room.getRoomId());
                room.setStudents(students);
                
                rooms.add(room);
            }
        }
        
        out.print(gson.toJson(rooms));
    }
    
    private void handleGetHostels(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException {
        
        List<Hostel> hostels = new ArrayList<>();
        String sql = "SELECT * FROM hostels ORDER BY hostel_id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Hostel hostel = new Hostel();
                hostel.setHostelId(rs.getString("hostel_id"));
                hostel.setHostelName(rs.getString("hostel_name"));
                hostel.setAddress(rs.getString("address"));
                hostel.setWardenName(rs.getString("warden_name"));
                hostel.setWardenContact(rs.getString("warden_contact"));
                hostel.setTotalRooms(rs.getInt("total_rooms"));
                hostel.setTotalCapacity(rs.getInt("total_capacity"));
                hostel.setStatus(rs.getString("status"));
                
                hostels.add(hostel);
            }
        }
        
        out.print(gson.toJson(hostels));
    }
    
    private void handleGetAllocations(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException {
        
        List<Map<String, Object>> allocations = new ArrayList<>();
        String sql = """
            SELECT a.*, s.first_name, s.last_name, s.course, s.year, r.room_id, r.hostel_id 
            FROM allocations a 
            JOIN students s ON a.student_id = s.student_id 
            JOIN rooms r ON a.room_id = r.room_id 
            WHERE 1=1
            """;
        
        // Add filters if present
        String studentId = request.getParameter("studentId");
        String roomId = request.getParameter("roomId");
        String status = request.getParameter("status");
        
        if (studentId != null && !studentId.isEmpty()) {
            sql += " AND a.student_id = ?";
        }
        if (roomId != null && !roomId.isEmpty()) {
            sql += " AND a.room_id = ?";
        }
        if (status != null && !status.isEmpty()) {
            sql += " AND a.status = ?";
        }
        
        sql += " ORDER BY a.allocation_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            int paramIndex = 1;
            if (studentId != null && !studentId.isEmpty()) {
                stmt.setString(paramIndex++, studentId);
            }
            if (roomId != null && !roomId.isEmpty()) {
                stmt.setString(paramIndex++, roomId);
            }
            if (status != null && !status.isEmpty()) {
                stmt.setString(paramIndex++, status);
            }
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Map<String, Object> allocation = new HashMap<>();
                allocation.put("allocationId", rs.getInt("allocation_id"));
                allocation.put("studentId", rs.getString("student_id"));
                allocation.put("roomId", rs.getString("room_id"));
                allocation.put("allocationDate", rs.getDate("allocation_date"));
                allocation.put("semester", rs.getString("semester"));
                allocation.put("academicYear", rs.getString("academic_year"));
                allocation.put("status", rs.getString("status"));
                allocation.put("roomRent", rs.getDouble("room_rent"));
                allocation.put("paymentStatus", rs.getString("payment_status"));
                allocation.put("studentName", rs.getString("first_name") + " " + rs.getString("last_name"));
                allocation.put("course", rs.getString("course"));
                allocation.put("year", rs.getInt("year"));
                allocation.put("hostelId", rs.getString("hostel_id"));
                
                allocations.add(allocation);
            }
        }
        
        out.print(gson.toJson(allocations));
    }
    
    private void handleGetDashboardData(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException {
        
        Map<String, Object> dashboardData = new HashMap<>();
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            // Total students
            String totalStudentsSql = "SELECT COUNT(*) as total FROM students WHERE status = 'Active'";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(totalStudentsSql)) {
                if (rs.next()) {
                    dashboardData.put("totalStudents", rs.getInt("total"));
                }
            }
            
            // Total rooms and occupancy
            String roomStatsSql = """
                SELECT 
                    COUNT(*) as totalRooms,
                    SUM(current_occupancy) as totalOccupied,
                    SUM(capacity) as totalCapacity
                FROM rooms 
                WHERE status != 'maintenance'
                """;
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(roomStatsSql)) {
                if (rs.next()) {
                    dashboardData.put("totalRooms", rs.getInt("totalRooms"));
                    dashboardData.put("occupiedRooms", rs.getInt("totalOccupied"));
                    dashboardData.put("totalCapacity", rs.getInt("totalCapacity"));
                    
                    int occupancyRate = 0;
                    if (rs.getInt("totalCapacity") > 0) {
                        occupancyRate = (int) ((double) rs.getInt("totalOccupied") / rs.getInt("totalCapacity") * 100);
                    }
                    dashboardData.put("occupancyRate", occupancyRate);
                }
            }
            
            // Monthly revenue
            String revenueSql = """
                SELECT SUM(r.monthly_rent) as monthlyRevenue
                FROM allocations a
                JOIN rooms r ON a.room_id = r.room_id
                WHERE a.status = 'Active' 
                AND MONTH(a.allocation_date) = MONTH(CURRENT_DATE)
                AND YEAR(a.allocation_date) = YEAR(CURRENT_DATE)
                """;
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(revenueSql)) {
                if (rs.next()) {
                    dashboardData.put("monthlyRevenue", rs.getDouble("monthlyRevenue"));
                }
            }
            
            // Recent activity
            String recentActivitySql = """
                SELECT 'student' as type, student_id as id, first_name as name, registration_date as date
                FROM students 
                ORDER BY registration_date DESC 
                LIMIT 5
                """;
            List<Map<String, Object>> recentActivity = new ArrayList<>();
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(recentActivitySql)) {
                while (rs.next()) {
                    Map<String, Object> activity = new HashMap<>();
                    activity.put("type", rs.getString("type"));
                    activity.put("id", rs.getString("id"));
                    activity.put("name", rs.getString("name"));
                    activity.put("date", rs.getTimestamp("date"));
                    recentActivity.add(activity);
                }
            }
            dashboardData.put("recentActivity", recentActivity);
        }
        
        out.print(gson.toJson(dashboardData));
    }
    
    // Handler methods for POST requests
    private void handleCreateStudent(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException, IOException {
        
        // Parse JSON request body
        Student student = gson.fromJson(request.getReader(), Student.class);
        
        String sql = """
            INSERT INTO students (
                student_id, first_name, last_name, email, phone, course, year, 
                gender, date_of_birth, emergency_contact_name, emergency_contact_phone,
                emergency_contact_relationship, emergency_contact_address,
                hostel_preference, room_type_preference, special_requirements
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, student.getStudentId());
            stmt.setString(2, student.getFirstName());
            stmt.setString(3, student.getLastName());
            stmt.setString(4, student.getEmail());
            stmt.setString(5, student.getPhone());
            stmt.setString(6, student.getCourse());
            stmt.setInt(7, student.getYear());
            stmt.setString(8, student.getGender());
            stmt.setDate(9, new java.sql.Date(student.getDateOfBirth().getTime()));
            stmt.setString(10, student.getEmergencyContactName());
            stmt.setString(11, student.getEmergencyContactPhone());
            stmt.setString(12, student.getEmergencyContactRelationship());
            stmt.setString(13, student.getEmergencyContactAddress());
            stmt.setString(14, student.getHostelPreference());
            stmt.setString(15, student.getRoomTypePreference());
            stmt.setString(16, student.getSpecialRequirements());
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                response.setStatus(HttpServletResponse.SC_CREATED);
                JsonObject success = new JsonObject();
                success.addProperty("message", "Student created successfully");
                success.addProperty("studentId", student.getStudentId());
                out.print(gson.toJson(success));
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                JsonObject error = new JsonObject();
                error.addProperty("error", "Failed to create student");
                out.print(gson.toJson(error));
            }
        }
    }
    
    private void handleAllocateRoom(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException, IOException {
        
        JsonObject data = gson.fromJson(request.getReader(), JsonObject.class);
        String studentId = data.get("studentId").getAsString();
        String roomId = data.get("roomId").getAsString();
        String semester = data.get("semester").getAsString();
        String academicYear = data.get("academicYear").getAsString();
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            try {
                // Check if room is available
                String checkRoomSql = "SELECT * FROM rooms WHERE room_id = ? AND status = 'vacant'";
                try (PreparedStatement checkStmt = conn.prepareStatement(checkRoomSql)) {
                    checkStmt.setString(1, roomId);
                    ResultSet rs = checkStmt.executeQuery();
                    if (!rs.next()) {
                        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                        JsonObject error = new JsonObject();
                        error.addProperty("error", "Room not available");
                        out.print(gson.toJson(error));
                        return;
                    }
                }
                
                // Get room rent
                double roomRent = 0;
                String getRentSql = "SELECT monthly_rent FROM rooms WHERE room_id = ?";
                try (PreparedStatement rentStmt = conn.prepareStatement(getRentSql)) {
                    rentStmt.setString(1, roomId);
                    ResultSet rs = rentStmt.executeQuery();
                    if (rs.next()) {
                        roomRent = rs.getDouble("monthly_rent");
                    }
                }
                
                // Create allocation
                String allocationSql = """
                    INSERT INTO allocations (student_id, room_id, allocation_date, semester, academic_year, room_rent)
                    VALUES (?, ?, CURRENT_DATE, ?, ?, ?)
                    """;
                try (PreparedStatement allocStmt = conn.prepareStatement(allocationSql)) {
                    allocStmt.setString(1, studentId);
                    allocStmt.setString(2, roomId);
                    allocStmt.setString(3, semester);
                    allocStmt.setString(4, academicYear);
                    allocStmt.setDouble(5, roomRent);
                    allocStmt.executeUpdate();
                }
                
                // Update room status
                String updateRoomSql = "UPDATE rooms SET status = 'occupied', current_occupancy = current_occupancy + 1 WHERE room_id = ?";
                try (PreparedStatement updateStmt = conn.prepareStatement(updateRoomSql)) {
                    updateStmt.setString(1, roomId);
                    updateStmt.executeUpdate();
                }
                
                conn.commit();
                
                JsonObject success = new JsonObject();
                success.addProperty("message", "Room allocated successfully");
                success.addProperty("studentId", studentId);
                success.addProperty("roomId", roomId);
                out.print(gson.toJson(success));
                
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
    
    private void handleMarkAttendance(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException, IOException {
        
        JsonObject data = gson.fromJson(request.getReader(), JsonObject.class);
        String studentId = data.get("studentId").getAsString();
        String status = data.get("status").getAsString();
        String remarks = data.has("remarks") ? data.get("remarks").getAsString() : null;
        
        String sql = """
            INSERT INTO attendance (student_id, attendance_date, check_in_time, status, remarks)
            VALUES (?, CURRENT_DATE, CURRENT_TIME, ?, ?)
            """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            stmt.setString(2, status);
            stmt.setString(3, remarks);
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                JsonObject success = new JsonObject();
                success.addProperty("message", "Attendance marked successfully");
                success.addProperty("studentId", studentId);
                out.print(gson.toJson(success));
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                JsonObject error = new JsonObject();
                error.addProperty("error", "Failed to mark attendance");
                out.print(gson.toJson(error));
            }
        }
    }
    
    private void handleCreateMaintenanceRequest(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException, IOException {
        
        JsonObject data = gson.fromJson(request.getReader(), JsonObject.class);
        String studentId = data.get("studentId").getAsString();
        String roomId = data.get("roomId").getAsString();
        String category = data.get("category").getAsString();
        String description = data.get("description").getAsString();
        String priority = data.has("priority") ? data.get("priority").getAsString() : "Medium";
        
        String sql = """
            INSERT INTO maintenance_requests (student_id, room_id, category, description, priority, request_date)
            VALUES (?, ?, ?, ?, ?, CURRENT_DATE)
            """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            stmt.setString(2, roomId);
            stmt.setString(3, category);
            stmt.setString(4, description);
            stmt.setString(5, priority);
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                response.setStatus(HttpServletResponse.SC_CREATED);
                JsonObject success = new JsonObject();
                success.addProperty("message", "Maintenance request created successfully");
                out.print(gson.toJson(success));
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                JsonObject error = new JsonObject();
                error.addProperty("error", "Failed to create maintenance request");
                out.print(gson.toJson(error));
            }
        }
    }
    
    // Helper methods
    private List<String> getStudentsForRoom(String roomId) throws SQLException {
        List<String> students = new ArrayList<>();
        String sql = """
            SELECT s.student_id 
            FROM allocations a 
            JOIN students s ON a.student_id = s.student_id 
            WHERE a.room_id = ? AND a.status = 'Active'
            """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, roomId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                students.add(rs.getString("student_id"));
            }
        }
        
        return students;
    }
    
    // Handler methods for PUT requests
    private void handleUpdateStudent(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException, IOException {
        
        String pathInfo = request.getPathInfo();
        String studentId = pathInfo.substring("/students/".length());
        
        Student student = gson.fromJson(request.getReader(), Student.class);
        
        String sql = """
            UPDATE students SET 
                first_name = ?, last_name = ?, email = ?, phone = ?, 
                course = ?, year = ?, gender = ?, status = ?
            WHERE student_id = ?
            """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, student.getFirstName());
            stmt.setString(2, student.getLastName());
            stmt.setString(3, student.getEmail());
            stmt.setString(4, student.getPhone());
            stmt.setString(5, student.getCourse());
            stmt.setInt(6, student.getYear());
            stmt.setString(7, student.getGender());
            stmt.setString(8, student.getStatus());
            stmt.setString(9, studentId);
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                JsonObject success = new JsonObject();
                success.addProperty("message", "Student updated successfully");
                out.print(gson.toJson(success));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                JsonObject error = new JsonObject();
                error.addProperty("error", "Student not found");
                out.print(gson.toJson(error));
            }
        }
    }
    
    private void handleUpdateRoom(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException, IOException {
        
        String pathInfo = request.getPathInfo();
        String roomId = pathInfo.substring("/rooms/".length());
        
        Room room = gson.fromJson(request.getReader(), Room.class);
        
        String sql = """
            UPDATE rooms SET 
                hostel_id = ?, floor_number = ?, room_type = ?, capacity = ?, 
                monthly_rent = ?, status = ?
            WHERE room_id = ?
            """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, room.getHostelId());
            stmt.setInt(2, room.getFloorNumber());
            stmt.setString(3, room.getRoomType());
            stmt.setInt(4, room.getCapacity());
            stmt.setDouble(5, room.getMonthlyRent());
            stmt.setString(6, room.getStatus());
            stmt.setString(7, roomId);
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                JsonObject success = new JsonObject();
                success.addProperty("message", "Room updated successfully");
                out.print(gson.toJson(success));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                JsonObject error = new JsonObject();
                error.addProperty("error", "Room not found");
                out.print(gson.toJson(error));
            }
        }
    }
    
    // Handler methods for DELETE requests
    private void handleDeleteStudent(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException {
        
        String pathInfo = request.getPathInfo();
        String studentId = pathInfo.substring("/students/".length());
        
        String sql = "UPDATE students SET status = 'Inactive' WHERE student_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                JsonObject success = new JsonObject();
                success.addProperty("message", "Student deactivated successfully");
                out.print(gson.toJson(success));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                JsonObject error = new JsonObject();
                error.addProperty("error", "Student not found");
                out.print(gson.toJson(error));
            }
        }
    }
    
    private void handleDeleteAllocation(HttpServletRequest request, HttpServletResponse response, PrintWriter out) 
            throws SQLException {
        
        String pathInfo = request.getPathInfo();
        String allocationId = pathInfo.substring("/allocations/".length());
        
        String sql = "UPDATE allocations SET status = 'Cancelled' WHERE allocation_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, Integer.parseInt(allocationId));
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                JsonObject success = new JsonObject();
                success.addProperty("message", "Allocation cancelled successfully");
                out.print(gson.toJson(success));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                JsonObject error = new JsonObject();
                error.addProperty("error", "Allocation not found");
                out.print(gson.toJson(error));
            }
        }
    }
}