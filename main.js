// HostelHub - Main JavaScript File
// Student Hostel Management System

// Global variables
let currentStep = 1;
let selectedRoom = null;
let selectedStudent = null;
let students = [];
let rooms = [];
let allocations = [];
let maintenanceRequests = [];

// Initialize the application
document.addEventListener('DOMContentLoaded', function() {
    initializeApp();
    loadMockData();
    setupEventListeners();
    initializeCharts();
    startRealTimeUpdates();
});

// Initialize application
function initializeApp() {
    console.log('HostelHub initialized');
    
    // Initialize animations
    if (typeof anime !== 'undefined') {
        animatePageLoad();
    }
    
    // Set current date for forms
    const today = new Date().toISOString().split('T')[0];
    const dateInputs = document.querySelectorAll('input[type="date"]');
    dateInputs.forEach(input => {
        if (!input.value) input.value = today;
    });
}

// Load mock data for demonstration
function loadMockData() {
    // Mock students data
    students = [
        {
            id: 'STU001',
            firstName: 'John',
            lastName: 'Doe',
            email: 'john.doe@university.edu',
            phone: '+1234567890',
            course: 'Computer Science',
            year: 2,
            gender: 'Male',
            status: 'Active',
            roomId: 'A101',
            profilePic: 'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=100&h=100&fit=crop&crop=face'
        },
        {
            id: 'STU002',
            firstName: 'Jane',
            lastName: 'Smith',
            email: 'jane.smith@university.edu',
            phone: '+1234567891',
            course: 'Engineering',
            year: 3,
            gender: 'Female',
            status: 'Active',
            roomId: 'A102',
            profilePic: 'https://images.unsplash.com/photo-1494790108755-2616b612b786?w=100&h=100&fit=crop&crop=face'
        },
        {
            id: 'STU003',
            firstName: 'Michael',
            lastName: 'Johnson',
            email: 'michael.johnson@university.edu',
            phone: '+1234567892',
            course: 'Business',
            year: 1,
            gender: 'Male',
            status: 'Active',
            roomId: null,
            profilePic: 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=100&h=100&fit=crop&crop=face'
        },
        {
            id: 'STU004',
            firstName: 'Emily',
            lastName: 'Brown',
            email: 'emily.brown@university.edu',
            phone: '+1234567893',
            course: 'Medicine',
            year: 4,
            gender: 'Female',
            status: 'Active',
            roomId: 'B201',
            profilePic: 'https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=100&h=100&fit=crop&crop=face'
        },
        {
            id: 'STU005',
            firstName: 'David',
            lastName: 'Wilson',
            email: 'david.wilson@university.edu',
            phone: '+1234567894',
            course: 'Computer Science',
            year: 2,
            gender: 'Male',
            status: 'Active',
            roomId: null,
            profilePic: 'https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=100&h=100&fit=crop&crop=face'
        }
    ];
    
    // Mock rooms data
    rooms = [
        {
            id: 'A101',
            hostelId: 'A',
            floor: 1,
            roomType: 'double',
            capacity: 2,
            currentOccupancy: 1,
            monthlyRent: 500,
            status: 'occupied',
            students: ['STU001']
        },
        {
            id: 'A102',
            hostelId: 'A',
            floor: 1,
            roomType: 'double',
            capacity: 2,
            currentOccupancy: 1,
            monthlyRent: 500,
            status: 'occupied',
            students: ['STU002']
        },
        {
            id: 'A103',
            hostelId: 'A',
            floor: 1,
            roomType: 'double',
            capacity: 2,
            currentOccupancy: 0,
            monthlyRent: 500,
            status: 'vacant',
            students: []
        },
        {
            id: 'B201',
            hostelId: 'B',
            floor: 2,
            roomType: 'single',
            capacity: 1,
            currentOccupancy: 1,
            monthlyRent: 800,
            status: 'occupied',
            students: ['STU004']
        },
        {
            id: 'B202',
            hostelId: 'B',
            floor: 2,
            roomType: 'triple',
            capacity: 3,
            currentOccupancy: 0,
            monthlyRent: 350,
            status: 'vacant',
            students: []
        },
        {
            id: 'A104',
            hostelId: 'A',
            floor: 1,
            roomType: 'double',
            capacity: 2,
            currentOccupancy: 0,
            monthlyRent: 500,
            status: 'maintenance',
            students: []
        }
    ];
    
    // Mock maintenance requests
    maintenanceRequests = [
        {
            id: 'REQ001',
            studentId: 'STU001',
            roomId: 'A101',
            category: 'Plumbing',
            description: 'Leaky faucet in bathroom',
            priority: 'Medium',
            status: 'pending',
            requestDate: '2024-01-15',
            resolvedDate: null
        },
        {
            id: 'REQ002',
            studentId: 'STU002',
            roomId: 'A102',
            category: 'Electrical',
            description: 'Light bulb replacement needed',
            priority: 'Low',
            status: 'in-progress',
            requestDate: '2024-01-16',
            resolvedDate: null
        },
        {
            id: 'REQ003',
            studentId: 'STU004',
            roomId: 'B201',
            category: 'HVAC',
            description: 'Air conditioning not working',
            priority: 'High',
            status: 'resolved',
            requestDate: '2024-01-10',
            resolvedDate: '2024-01-12'
        }
    ];
    
    // Update UI with mock data
    updateDashboardMetrics();
    renderStudentsGrid();
    renderRoomsGrid();
    renderFloorPlan();
    renderStudentQueue();
}

// Setup event listeners
function setupEventListeners() {
    // Search functionality
    const searchInput = document.getElementById('student-search');
    if (searchInput) {
        searchInput.addEventListener('input', filterStudents);
    }
    
    // Filter functionality
    const courseFilter = document.getElementById('course-filter');
    const yearFilter = document.getElementById('year-filter');
    if (courseFilter) courseFilter.addEventListener('change', filterStudents);
    if (yearFilter) yearFilter.addEventListener('change', filterStudents);
    
    // Form submissions
    const registrationForm = document.getElementById('registration-form');
    if (registrationForm) {
        registrationForm.addEventListener('submit', handleRegistration);
    }
    
    const allocationForm = document.getElementById('allocation-form');
    if (allocationForm) {
        allocationForm.addEventListener('submit', handleAllocation);
    }
    
    const roomForm = document.getElementById('room-form');
    if (roomForm) {
        roomForm.addEventListener('submit', handleRoomAddition);
    }
    
    // Report period change
    const reportPeriod = document.getElementById('report-period');
    if (reportPeriod) {
        reportPeriod.addEventListener('change', updateReports);
    }
}

// Animation functions
function animatePageLoad() {
    anime({
        targets: '.metric-card, .chart-container, .student-card, .room-card',
        translateY: [50, 0],
        opacity: [0, 1],
        delay: anime.stagger(100),
        duration: 800,
        easing: 'easeOutExpo'
    });
}

// Dashboard functions
function updateDashboardMetrics() {
    const totalStudents = students.length;
    const occupiedRooms = rooms.filter(room => room.status === 'occupied').length;
    const totalRooms = rooms.length;
    const occupancyRate = totalRooms > 0 ? Math.round((occupiedRooms / totalRooms) * 100) : 0;
    const monthlyRevenue = rooms.reduce((total, room) => {
        return total + (room.currentOccupancy * room.monthlyRent);
    }, 0);
    
    // Update dashboard elements
    updateElement('total-students', totalStudents);
    updateElement('occupied-rooms', occupiedRooms);
    updateElement('occupancy-rate', occupancyRate + '%');
    updateElement('monthly-revenue', '$' + monthlyRevenue.toLocaleString());
    
    // Update room metrics on rooms page
    updateElement('total-rooms', totalRooms);
    updateElement('available-rooms', rooms.filter(room => room.status === 'vacant').length);
    updateElement('occupied-rooms-count', occupiedRooms);
    updateElement('maintenance-rooms', rooms.filter(room => room.status === 'maintenance').length);
}

// Student management functions
function renderStudentsGrid() {
    const grid = document.getElementById('students-grid');
    if (!grid) return;
    
    grid.innerHTML = '';
    
    students.forEach(student => {
        const card = createStudentCard(student);
        grid.appendChild(card);
    });
}

function createStudentCard(student) {
    const card = document.createElement('div');
    card.className = 'student-card bg-white rounded-xl shadow-lg p-6';
    
    card.innerHTML = `
        <div class="flex items-center space-x-4 mb-4">
            <img src="${student.profilePic}" alt="${student.firstName} ${student.lastName}" 
                 class="w-16 h-16 rounded-full object-cover">
            <div>
                <h3 class="text-lg font-semibold text-gray-900">${student.firstName} ${student.lastName}</h3>
                <p class="text-gray-600">${student.id}</p>
                <span class="inline-block px-2 py-1 text-xs rounded-full ${student.status === 'Active' ? 'bg-emerald-100 text-emerald-800' : 'bg-gray-100 text-gray-800'}">${student.status}</span>
            </div>
        </div>
        <div class="space-y-2 text-sm">
            <div class="flex justify-between">
                <span class="text-gray-600">Course:</span>
                <span class="font-medium">${student.course}</span>
            </div>
            <div class="flex justify-between">
                <span class="text-gray-600">Year:</span>
                <span class="font-medium">${student.year}</span>
            </div>
            <div class="flex justify-between">
                <span class="text-gray-600">Room:</span>
                <span class="font-medium">${student.roomId || 'Not Allocated'}</span>
            </div>
        </div>
        <div class="flex space-x-2 mt-4">
            <button onclick="viewStudentDetails('${student.id}')" class="flex-1 bg-blue-600 hover:bg-blue-700 text-white py-2 px-4 rounded-lg text-sm transition-all duration-200">
                View Details
            </button>
            <button onclick="editStudent('${student.id}')" class="flex-1 bg-gray-600 hover:bg-gray-700 text-white py-2 px-4 rounded-lg text-sm transition-all duration-200">
                Edit
            </button>
        </div>
    `;
    
    return card;
}

function filterStudents() {
    const searchTerm = document.getElementById('student-search')?.value.toLowerCase() || '';
    const courseFilter = document.getElementById('course-filter')?.value || '';
    const yearFilter = document.getElementById('year-filter')?.value || '';
    
    const filteredStudents = students.filter(student => {
        const matchesSearch = student.firstName.toLowerCase().includes(searchTerm) ||
                            student.lastName.toLowerCase().includes(searchTerm) ||
                            student.id.toLowerCase().includes(searchTerm);
        const matchesCourse = !courseFilter || student.course === courseFilter;
        const matchesYear = !yearFilter || student.year.toString() === yearFilter;
        
        return matchesSearch && matchesCourse && matchesYear;
    });
    
    renderFilteredStudents(filteredStudents);
}

function renderFilteredStudents(filteredStudents) {
    const grid = document.getElementById('students-grid');
    if (!grid) return;
    
    grid.innerHTML = '';
    
    filteredStudents.forEach(student => {
        const card = createStudentCard(student);
        grid.appendChild(card);
    });
    
    // Animate filtered results
    if (typeof anime !== 'undefined') {
        anime({
            targets: '.student-card',
            scale: [0.8, 1],
            opacity: [0, 1],
            delay: anime.stagger(50),
            duration: 400,
            easing: 'easeOutExpo'
        });
    }
}

// Registration modal functions
function openRegistrationModal() {
    const modal = document.getElementById('registration-modal');
    if (modal) {
        modal.classList.add('active');
        currentStep = 1;
        updateRegistrationStep();
    }
}

function closeRegistrationModal() {
    const modal = document.getElementById('registration-modal');
    if (modal) {
        modal.classList.remove('active');
        resetRegistrationForm();
    }
}

function nextStep() {
    if (currentStep < 4) {
        currentStep++;
        updateRegistrationStep();
    }
}

function previousStep() {
    if (currentStep > 1) {
        currentStep--;
        updateRegistrationStep();
    }
}

function updateRegistrationStep() {
    // Update step indicators
    const indicators = document.querySelectorAll('.step-indicator');
    indicators.forEach((indicator, index) => {
        if (index + 1 <= currentStep) {
            indicator.classList.add('active');
        } else {
            indicator.classList.remove('active');
        }
    });
    
    // Show/hide form steps
    const steps = document.querySelectorAll('.form-step');
    steps.forEach((step, index) => {
        if (index + 1 === currentStep) {
            step.classList.add('active');
        } else {
            step.classList.remove('active');
        }
    });
    
    // Update navigation buttons
    const prevBtn = document.getElementById('prev-btn');
    const nextBtn = document.getElementById('next-btn');
    const submitBtn = document.getElementById('submit-btn');
    
    if (prevBtn) prevBtn.style.display = currentStep > 1 ? 'block' : 'none';
    if (nextBtn) nextBtn.style.display = currentStep < 4 ? 'block' : 'none';
    if (submitBtn) submitBtn.style.display = currentStep === 4 ? 'block' : 'none';
}

function resetRegistrationForm() {
    const form = document.getElementById('registration-form');
    if (form) form.reset();
    currentStep = 1;
    updateRegistrationStep();
}

function handleRegistration(e) {
    e.preventDefault();
    
    const formData = new FormData(e.target);
    const newStudent = {
        id: 'STU' + String(students.length + 1).padStart(3, '0'),
        firstName: formData.get('firstName'),
        lastName: formData.get('lastName'),
        email: formData.get('email'),
        phone: formData.get('phone'),
        course: formData.get('course'),
        year: parseInt(formData.get('year')),
        gender: formData.get('gender'),
        status: 'Active',
        roomId: null,
        profilePic: 'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=100&h=100&fit=crop&crop=face'
    };
    
    students.push(newStudent);
    updateDashboardMetrics();
    renderStudentsGrid();
    closeRegistrationModal();
    
    showNotification('Student registered successfully!', 'success');
}

// Room management functions
function renderRoomsGrid() {
    const grid = document.getElementById('rooms-grid');
    if (!grid) return;
    
    grid.innerHTML = '';
    
    rooms.forEach(room => {
        const card = createRoomCard(room);
        grid.appendChild(card);
    });
}

function createRoomCard(room) {
    const card = document.createElement('div');
    card.className = `room-card bg-white rounded-xl shadow-lg p-6 room-${room.status}`;
    
    const statusColor = {
        'vacant': 'emerald',
        'occupied': 'amber',
        'maintenance': 'red'
    }[room.status];
    
    card.innerHTML = `
        <div class="flex justify-between items-start mb-4">
            <div>
                <h3 class="text-lg font-semibold text-gray-900">Room ${room.id}</h3>
                <p class="text-gray-600">Hostel ${room.hostelId} • Floor ${room.floor}</p>
            </div>
            <span class="inline-block px-3 py-1 text-xs rounded-full bg-${statusColor}-100 text-${statusColor}-800 capitalize">${room.status}</span>
        </div>
        <div class="space-y-2 text-sm">
            <div class="flex justify-between">
                <span class="text-gray-600">Type:</span>
                <span class="font-medium capitalize">${room.roomType}</span>
            </div>
            <div class="flex justify-between">
                <span class="text-gray-600">Capacity:</span>
                <span class="font-medium">${room.currentOccupancy}/${room.capacity}</span>
            </div>
            <div class="flex justify-between">
                <span class="text-gray-600">Monthly Rent:</span>
                <span class="font-medium">$${room.monthlyRent}</span>
            </div>
        </div>
        <div class="flex space-x-2 mt-4">
            <button onclick="viewRoomDetails('${room.id}')" class="flex-1 bg-blue-600 hover:bg-blue-700 text-white py-2 px-4 rounded-lg text-sm transition-all duration-200">
                View Details
            </button>
            ${room.status === 'vacant' ? `
                <button onclick="allocateRoom('${room.id}')" class="flex-1 bg-emerald-600 hover:bg-emerald-700 text-white py-2 px-4 rounded-lg text-sm transition-all duration-200">
                    Allocate
                </button>
            ` : ''}
        </div>
    `;
    
    return card;
}

function renderFloorPlan() {
    const floorPlan = document.getElementById('floor-plan');
    if (!floorPlan) return;
    
    floorPlan.innerHTML = '';
    
    // Get rooms for current hostel (default to A)
    const currentHostel = 'A';
    const hostelRooms = rooms.filter(room => room.hostelId === currentHostel);
    
    hostelRooms.forEach(room => {
        const roomUnit = createRoomUnit(room);
        floorPlan.appendChild(roomUnit);
    });
}

function createRoomUnit(room) {
    const unit = document.createElement('div');
    unit.className = `room-unit bg-white border-2 rounded-lg p-4 text-center cursor-pointer`;
    unit.style.borderColor = {
        'vacant': '#10b981',
        'occupied': '#f59e0b',
        'maintenance': '#ef4444'
    }[room.status];
    
    unit.innerHTML = `
        <div class="font-semibold text-gray-900">${room.id}</div>
        <div class="text-xs text-gray-600 mt-1">${room.currentOccupancy}/${room.capacity}</div>
        <div class="w-full bg-gray-200 rounded-full h-2 mt-2">
            <div class="bg-${room.status === 'vacant' ? 'emerald' : room.status === 'occupied' ? 'amber' : 'red'}-500 h-2 rounded-full" 
                 style="width: ${(room.currentOccupancy / room.capacity) * 100}%"></div>
        </div>
    `;
    
    unit.addEventListener('click', () => selectRoom(room.id));
    
    return unit;
}

function selectRoom(roomId) {
    selectedRoom = roomId;
    
    // Update visual selection
    document.querySelectorAll('.room-unit').forEach(unit => {
        unit.classList.remove('selected');
    });
    
    event.target.closest('.room-unit').classList.add('selected');
    
    // Update room details panel
    const room = rooms.find(r => r.id === roomId);
    updateRoomDetails(room);
    
    // Update allocation zone
    const allocationZone = document.getElementById('selected-room');
    if (allocationZone) {
        allocationZone.innerHTML = `
            <p class="text-blue-600 font-medium">Selected Room: ${roomId}</p>
            <p class="text-sm text-gray-600">Capacity: ${room.currentOccupancy}/${room.capacity}</p>
        `;
    }
}

function updateRoomDetails(room) {
    const detailsPanel = document.getElementById('room-details');
    if (!detailsPanel) return;
    
    detailsPanel.innerHTML = `
        <div class="space-y-4">
            <div>
                <h4 class="font-semibold text-gray-900">Room ${room.id}</h4>
                <p class="text-gray-600">Hostel ${room.hostelId} • Floor ${room.floor}</p>
            </div>
            <div class="space-y-2 text-sm">
                <div class="flex justify-between">
                    <span class="text-gray-600">Type:</span>
                    <span class="font-medium capitalize">${room.roomType}</span>
                </div>
                <div class="flex justify-between">
                    <span class="text-gray-600">Capacity:</span>
                    <span class="font-medium">${room.currentOccupancy}/${room.capacity}</span>
                </div>
                <div class="flex justify-between">
                    <span class="text-gray-600">Monthly Rent:</span>
                    <span class="font-medium">$${room.monthlyRent}</span>
                </div>
                <div class="flex justify-between">
                    <span class="text-gray-600">Status:</span>
                    <span class="font-medium capitalize">${room.status}</span>
                </div>
            </div>
            ${room.students.length > 0 ? `
                <div>
                    <h5 class="font-medium text-gray-900 mb-2">Current Occupants:</h5>
                    <div class="space-y-1">
                        ${room.students.map(studentId => {
                            const student = students.find(s => s.id === studentId);
                            return student ? `<p class="text-sm text-gray-600">${student.firstName} ${student.lastName}</p>` : '';
                        }).join('')}
                    </div>
                </div>
            ` : ''}
        </div>
    `;
}

function renderStudentQueue() {
    const queue = document.getElementById('student-queue');
    if (!queue) return;
    
    const unallocatedStudents = students.filter(student => !student.roomId);
    
    queue.innerHTML = '';
    
    unallocatedStudents.forEach(student => {
        const studentItem = document.createElement('div');
        studentItem.className = 'student-item bg-gray-50 rounded-lg p-3 cursor-grab';
        studentItem.draggable = true;
        
        studentItem.innerHTML = `
            <div class="flex items-center space-x-3">
                <img src="${student.profilePic}" alt="${student.firstName}" class="w-8 h-8 rounded-full object-cover">
                <div class="flex-1">
                    <div class="font-medium text-sm">${student.firstName} ${student.lastName}</div>
                    <div class="text-xs text-gray-600">${student.course} • Year ${student.year}</div>
                </div>
            </div>
        `;
        
        // Add drag and drop functionality
        studentItem.addEventListener('dragstart', (e) => {
            e.dataTransfer.setData('text/plain', student.id);
            studentItem.classList.add('dragging');
        });
        
        studentItem.addEventListener('dragend', () => {
            studentItem.classList.remove('dragging');
        });
        
        queue.appendChild(studentItem);
    });
}

// Modal functions
function openAllocationModal() {
    const modal = document.getElementById('allocation-modal');
    if (modal) {
        modal.classList.add('active');
        populateAllocationForm();
    }
}

function closeAllocationModal() {
    const modal = document.getElementById('allocation-modal');
    if (modal) {
        modal.classList.remove('active');
    }
}

function populateAllocationForm() {
    const studentSelect = document.querySelector('select[name="studentId"]');
    const roomSelect = document.querySelector('select[name="roomId"]');
    
    if (studentSelect) {
        studentSelect.innerHTML = '<option value="">Select Student</option>';
        students.filter(s => !s.roomId).forEach(student => {
            const option = document.createElement('option');
            option.value = student.id;
            option.textContent = `${student.firstName} ${student.lastName} (${student.id})`;
            studentSelect.appendChild(option);
        });
    }
    
    if (roomSelect) {
        roomSelect.innerHTML = '<option value="">Select Room</option>';
        rooms.filter(r => r.status === 'vacant').forEach(room => {
            const option = document.createElement('option');
            option.value = room.id;
            option.textContent = `Room ${room.id} (Hostel ${room.hostelId})`;
            roomSelect.appendChild(option);
        });
    }
}

function handleAllocation(e) {
    e.preventDefault();
    
    const formData = new FormData(e.target);
    const studentId = formData.get('studentId');
    const roomId = formData.get('roomId');
    
    if (!studentId || !roomId) {
        showNotification('Please select both student and room', 'error');
        return;
    }
    
    // Update student
    const student = students.find(s => s.id === studentId);
    if (student) {
        student.roomId = roomId;
    }
    
    // Update room
    const room = rooms.find(r => r.id === roomId);
    if (room) {
        room.currentOccupancy++;
        room.students.push(studentId);
        if (room.currentOccupancy >= room.capacity) {
            room.status = 'occupied';
        }
    }
    
    updateDashboardMetrics();
    renderStudentsGrid();
    renderRoomsGrid();
    renderFloorPlan();
    renderStudentQueue();
    closeAllocationModal();
    
    showNotification('Room allocated successfully!', 'success');
}

// Attendance functions
function openAttendanceModal() {
    const modal = document.getElementById('attendance-modal');
    if (modal) {
        modal.classList.add('active');
    }
}

function closeAttendanceModal() {
    const modal = document.getElementById('attendance-modal');
    if (modal) {
        modal.classList.remove('active');
    }
}

function simulateQRScan() {
    const result = document.getElementById('scan-result');
    if (result) {
        result.innerHTML = 'Scanning...';
        
        setTimeout(() => {
            const randomStudent = students[Math.floor(Math.random() * students.length)];
            result.innerHTML = `
                <div class="text-emerald-600 font-medium">✓ Scan Successful</div>
                <div class="text-sm text-gray-600 mt-1">${randomStudent.firstName} ${randomStudent.lastName}</div>
                <div class="text-xs text-gray-500">${new Date().toLocaleTimeString()}</div>
            `;
        }, 2000);
    }
}

// Maintenance functions
function openMaintenanceModal() {
    const modal = document.getElementById('maintenance-modal');
    if (modal) {
        modal.classList.add('active');
        renderMaintenanceRequests();
    }
}

function closeMaintenanceModal() {
    const modal = document.getElementById('maintenance-modal');
    if (modal) {
        modal.classList.remove('active');
    }
}

function renderMaintenanceRequests() {
    const pendingContainer = document.getElementById('pending-requests');
    const progressContainer = document.getElementById('progress-requests');
    const resolvedContainer = document.getElementById('resolved-requests');
    
    if (!pendingContainer || !progressContainer || !resolvedContainer) return;
    
    // Clear containers
    pendingContainer.innerHTML = '';
    progressContainer.innerHTML = '';
    resolvedContainer.innerHTML = '';
    
    maintenanceRequests.forEach(request => {
        const requestCard = createMaintenanceCard(request);
        
        switch (request.status) {
            case 'pending':
                pendingContainer.appendChild(requestCard);
                break;
            case 'in-progress':
                progressContainer.appendChild(requestCard);
                break;
            case 'resolved':
                resolvedContainer.appendChild(requestCard);
                break;
        }
    });
}

function createMaintenanceCard(request) {
    const card = document.createElement('div');
    card.className = 'maintenance-card bg-white rounded-lg p-3 border cursor-pointer';
    
    const student = students.find(s => s.id === request.studentId);
    
    card.innerHTML = `
        <div class="flex justify-between items-start mb-2">
            <div class="text-sm font-medium text-gray-900">${request.id}</div>
            <span class="status-${request.status} px-2 py-1 text-xs rounded-full capitalize">${request.status}</span>
        </div>
        <div class="text-sm text-gray-600 mb-1">${request.category}</div>
        <div class="text-xs text-gray-500 mb-2">${request.description}</div>
        <div class="text-xs text-gray-400">
            ${student ? `${student.firstName} ${student.lastName}` : 'Unknown'} • Room ${request.roomId}
        </div>
    `;
    
    return card;
}

// Room management functions
function openRoomModal() {
    const modal = document.getElementById('room-modal');
    if (modal) {
        modal.classList.add('active');
    }
}

function closeRoomModal() {
    const modal = document.getElementById('room-modal');
    if (modal) {
        modal.classList.remove('active');
    }
}

function handleRoomAddition(e) {
    e.preventDefault();
    
    const formData = new FormData(e.target);
    const newRoom = {
        id: formData.get('roomId'),
        hostelId: formData.get('hostelId'),
        floor: parseInt(formData.get('floor')),
        roomType: formData.get('roomType'),
        capacity: {
            'single': 1,
            'double': 2,
            'triple': 3,
            'quad': 4
        }[formData.get('roomType')],
        currentOccupancy: 0,
        monthlyRent: parseFloat(formData.get('monthlyRent')),
        status: 'vacant',
        students: []
    };
    
    rooms.push(newRoom);
    updateDashboardMetrics();
    renderRoomsGrid();
    renderFloorPlan();
    closeRoomModal();
    
    showNotification('Room added successfully!', 'success');
}

// Chart initialization
function initializeCharts() {
    if (typeof echarts === 'undefined') return;
    
    initializeOccupancyChart();
    initializeRevenueChart();
    initializeDemographicsChart();
    initializeMaintenanceChart();
}

function initializeOccupancyChart() {
    const chartElement = document.getElementById('occupancy-chart') || document.getElementById('occupancy-trends-chart');
    if (!chartElement) return;
    
    const chart = echarts.init(chartElement);
    
    const option = {
        tooltip: {
            trigger: 'axis'
        },
        xAxis: {
            type: 'category',
            data: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun']
        },
        yAxis: {
            type: 'value',
            max: 100,
            axisLabel: {
                formatter: '{value}%'
            }
        },
        series: [{
            name: 'Occupancy Rate',
            type: 'line',
            data: [75, 82, 85, 88, 87, 90],
            smooth: true,
            lineStyle: {
                color: '#3b82f6',
                width: 3
            },
            areaStyle: {
                color: {
                    type: 'linear',
                    x: 0,
                    y: 0,
                    x2: 0,
                    y2: 1,
                    colorStops: [{
                        offset: 0, color: 'rgba(59, 130, 246, 0.3)'
                    }, {
                        offset: 1, color: 'rgba(59, 130, 246, 0.1)'
                    }]
                }
            }
        }],
        grid: {
            left: '3%',
            right: '4%',
            bottom: '3%',
            containLabel: true
        }
    };
    
    chart.setOption(option);
    
    // Resize chart on window resize
    window.addEventListener('resize', () => chart.resize());
}

function initializeRevenueChart() {
    const chartElement = document.getElementById('revenue-chart') || document.getElementById('revenue-analysis-chart');
    if (!chartElement) return;
    
    const chart = echarts.init(chartElement);
    
    const option = {
        tooltip: {
            trigger: 'axis',
            formatter: function(params) {
                return params[0].name + '<br/>' + 
                       params[0].seriesName + ': $' + params[0].value.toLocaleString();
            }
        },
        xAxis: {
            type: 'category',
            data: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun']
        },
        yAxis: {
            type: 'value',
            axisLabel: {
                formatter: function(value) {
                    return '$' + (value / 1000) + 'K';
                }
            }
        },
        series: [{
            name: 'Revenue',
            type: 'bar',
            data: [42000, 45000, 48000, 44000, 47000, 45280],
            itemStyle: {
                color: {
                    type: 'linear',
                    x: 0,
                    y: 0,
                    x2: 0,
                    y2: 1,
                    colorStops: [{
                        offset: 0, color: '#10b981'
                    }, {
                        offset: 1, color: '#059669'
                    }]
                }
            }
        }],
        grid: {
            left: '3%',
            right: '4%',
            bottom: '3%',
            containLabel: true
        }
    };
    
    chart.setOption(option);
    
    // Resize chart on window resize
    window.addEventListener('resize', () => chart.resize());
}

function initializeDemographicsChart() {
    const chartElement = document.getElementById('demographics-chart');
    if (!chartElement) return;
    
    const chart = echarts.init(chartElement);
    
    const courseData = students.reduce((acc, student) => {
        acc[student.course] = (acc[student.course] || 0) + 1;
        return acc;
    }, {});
    
    const option = {
        tooltip: {
            trigger: 'item',
            formatter: '{a} <br/>{b}: {c} ({d}%)'
        },
        series: [{
            name: 'Courses',
            type: 'pie',
            radius: ['40%', '70%'],
            center: ['50%', '50%'],
            data: Object.entries(courseData).map(([course, count]) => ({
                value: count,
                name: course
            })),
            emphasis: {
                itemStyle: {
                    shadowBlur: 10,
                    shadowOffsetX: 0,
                    shadowColor: 'rgba(0, 0, 0, 0.5)'
                }
            },
            itemStyle: {
                borderRadius: 5,
                borderColor: '#fff',
                borderWidth: 2
            }
        }]
    };
    
    chart.setOption(option);
    
    // Resize chart on window resize
    window.addEventListener('resize', () => chart.resize());
}

function initializeMaintenanceChart() {
    const chartElement = document.getElementById('maintenance-chart');
    if (!chartElement) return;
    
    const chart = echarts.init(chartElement);
    
    const statusData = maintenanceRequests.reduce((acc, request) => {
        acc[request.status] = (acc[request.status] || 0) + 1;
        return acc;
    }, {});
    
    const option = {
        tooltip: {
            trigger: 'axis',
            axisPointer: {
                type: 'shadow'
            }
        },
        xAxis: {
            type: 'category',
            data: Object.keys(statusData).map(status => status.charAt(0).toUpperCase() + status.slice(1).replace('-', ' '))
        },
        yAxis: {
            type: 'value'
        },
        series: [{
            name: 'Requests',
            type: 'bar',
            data: Object.values(statusData),
            itemStyle: {
                color: function(params) {
                    const colors = ['#f59e0b', '#3b82f6', '#10b981'];
                    return colors[params.dataIndex];
                }
            }
        }],
        grid: {
            left: '3%',
            right: '4%',
            bottom: '3%',
            containLabel: true
        }
    };
    
    chart.setOption(option);
    
    // Resize chart on window resize
    window.addEventListener('resize', () => chart.resize());
}

// Utility functions
function updateElement(id, value) {
    const element = document.getElementById(id);
    if (element) {
        element.textContent = value;
    }
}

function showNotification(message, type = 'info') {
    // Create notification element
    const notification = document.createElement('div');
    notification.className = `fixed top-4 right-4 z-50 px-6 py-4 rounded-lg shadow-lg text-white transition-all duration-300 transform translate-x-full`;
    
    // Set background color based on type
    switch (type) {
        case 'success':
            notification.classList.add('bg-emerald-600');
            break;
        case 'error':
            notification.classList.add('bg-red-600');
            break;
        case 'warning':
            notification.classList.add('bg-amber-600');
            break;
        default:
            notification.classList.add('bg-blue-600');
    }
    
    notification.innerHTML = `
        <div class="flex items-center space-x-3">
            <div class="flex-1">${message}</div>
            <button onclick="this.parentElement.parentElement.remove()" class="text-white hover:text-gray-200">
                <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
                </svg>
            </button>
        </div>
    `;
    
    document.body.appendChild(notification);
    
    // Animate in
    setTimeout(() => {
        notification.classList.remove('translate-x-full');
    }, 100);
    
    // Auto remove after 5 seconds
    setTimeout(() => {
        notification.classList.add('translate-x-full');
        setTimeout(() => notification.remove(), 300);
    }, 5000);
}

function startRealTimeUpdates() {
    // Simulate real-time updates every 30 seconds
    setInterval(() => {
        // Update some metrics randomly
        const elements = ['total-students', 'occupied-rooms', 'occupancy-rate'];
        const randomElement = elements[Math.floor(Math.random() * elements.length)];
        
        if (randomElement === 'total-students') {
            const currentValue = parseInt(document.getElementById(randomElement).textContent) || 0;
            const newValue = currentValue + Math.floor(Math.random() * 3) - 1;
            if (newValue >= 0) {
                updateElement(randomElement, newValue);
            }
        }
    }, 30000);
}

// Export functions
function exportReport() {
    showNotification('Report export feature coming soon!', 'info');
}

function exportToPDF() {
    showNotification('PDF export feature coming soon!', 'info');
}

function exportToExcel() {
    showNotification('Excel export feature coming soon!', 'info');
}

function exportToCSV() {
    showNotification('CSV export feature coming soon!', 'info');
}

// Placeholder functions for future implementation
function viewStudentDetails(studentId) {
    showNotification(`Viewing details for student ${studentId}`, 'info');
}

function editStudent(studentId) {
    showNotification(`Editing student ${studentId}`, 'info');
}

function viewRoomDetails(roomId) {
    showNotification(`Viewing details for room ${roomId}`, 'info');
}

function allocateRoom(roomId) {
    openAllocationModal();
    // Pre-select the room
    setTimeout(() => {
        const roomSelect = document.querySelector('select[name="roomId"]');
        if (roomSelect) {
            roomSelect.value = roomId;
        }
    }, 100);
}

function openLeaveModal() {
    showNotification('Leave management feature coming soon!', 'info');
}

function closeLeaveModal() {
    const modal = document.getElementById('leave-modal');
    if (modal) {
        modal.classList.remove('active');
    }
}

function openNewMaintenanceModal() {
    showNotification('New maintenance request feature coming soon!', 'info');
}

function selectHostel(hostelId) {
    // Update hostel selector buttons
    document.querySelectorAll('.hostel-selector').forEach(btn => {
        btn.classList.remove('bg-blue-600', 'text-white');
        btn.classList.add('text-gray-600');
    });
    
    const selectedBtn = document.querySelector(`[data-hostel="${hostelId}"]`);
    if (selectedBtn) {
        selectedBtn.classList.add('bg-blue-600', 'text-white');
        selectedBtn.classList.remove('text-gray-600');
    }
    
    // Re-render floor plan for selected hostel
    renderFloorPlan();
}

function updateOccupancyChart(period) {
    showNotification(`Updating occupancy chart for ${period}`, 'info');
}

function updateRevenueChart(period) {
    showNotification(`Updating revenue chart for ${period}`, 'info');
}

function updateReports() {
    showNotification('Updating reports...', 'info');
}

// Initialize drag and drop for allocation zone
document.addEventListener('dragover', (e) => {
    e.preventDefault();
    const dropZone = document.getElementById('allocation-zone');
    if (dropZone && dropZone.contains(e.target)) {
        dropZone.classList.add('dragover');
    }
});

document.addEventListener('dragleave', (e) => {
    const dropZone = document.getElementById('allocation-zone');
    if (dropZone && !dropZone.contains(e.relatedTarget)) {
        dropZone.classList.remove('dragover');
    }
});

document.addEventListener('drop', (e) => {
    e.preventDefault();
    const dropZone = document.getElementById('allocation-zone');
    if (dropZone && dropZone.contains(e.target)) {
        dropZone.classList.remove('dragover');
        
        const studentId = e.dataTransfer.getData('text/plain');
        if (selectedRoom && studentId) {
            // Perform allocation
            const student = students.find(s => s.id === studentId);
            const room = rooms.find(r => r.id === selectedRoom);
            
            if (student && room && room.status === 'vacant') {
                student.roomId = selectedRoom;
                room.currentOccupancy++;
                room.students.push(studentId);
                room.status = 'occupied';
                
                updateDashboardMetrics();
                renderStudentsGrid();
                renderRoomsGrid();
                renderFloorPlan();
                renderStudentQueue();
                
                showNotification(`Student ${student.firstName} allocated to room ${selectedRoom}`, 'success');
            }
        }
    }
});

console.log('HostelHub main.js loaded successfully');