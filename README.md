# PharmaTrack – Smart Pharmacy Inventory & Billing System

A comprehensive pharmacy management system built with Core Java, Java Swing, JDBC, and MySQL. This project is designed for B.Tech/college students as a complete mini-project for learning database connectivity and GUI programming.

---

## 📋 Project Overview

PharmaTrack is a desktop application that helps pharmacies manage their inventory, billing, and employee management efficiently. The system provides separate interfaces for Admin and Cashier users with role-based access control.

### Key Features
- **User Authentication**: Separate login for Admin and Cashier
- **Medicine Management**: Add, update, delete, and search medicines
- **Stock Management**: Track and update medicine stock levels
- **Billing System**: Generate bills with automatic stock deduction
- **Sales Reports**: View total revenue, best-selling medicines, and low stock alerts
- **Employee Management**: Register new employees with role assignment

---

## 📁 Folder Structure

```
PharmaTrack – Smart Pharmacy Inventory & Billing System/
│
├── src/
│   ├── DBConnection.java          # Database connection management
│   ├── DatabaseSetup.java        # Database and table creation
│   ├── MainPage.java             # Main entry point and home screen
│   ├── AdminLogin.java           # Admin authentication
│   ├── CashierLogin.java         # Cashier authentication
│   ├── AdminDashboard.java       # Admin main dashboard
│   ├── CashierDashboard.java     # Cashier main dashboard
│   ├── RegisterEmployee.java     # Employee registration
│   ├── AddMedicine.java          # Medicine CRUD operations
│   ├── ViewMedicines.java        # View all medicines
│   ├── SearchMedicine.java       # Search medicines
│   ├── UpdateStock.java          # Stock management
│   ├── Billing.java              # Billing and bill generation
│   ├── ViewBills.java            # View all bills
│   ├── SalesReport.java          # Sales analytics
│   └── About.java                # Project information
│
└── README.md                     # This file
```

---

## 🖥️ Screen Previews

### Main Page
```
┌─────────────────────────────────────────────────┐
│                                                 │
│              PharmaTrack                        │
│   Smart Pharmacy Inventory & Billing System    │
│                                                 │
│                                                 │
│            ┌──────────────────┐                │
│            │   Admin Login    │                │
│            └──────────────────┘                │
│                                                 │
│            ┌──────────────────┐                │
│            │  Cashier Login   │                │
│            └──────────────────┘                │
│                                                 │
│            ┌──────────────────┐                │
│            │ Employee Reg.    │                │
│            └──────────────────┘                │
│                                                 │
│            ┌──────────────────┐                │
│            │      About       │                │
│            └──────────────────┘                │
│                                                 │
│            ┌──────────────────┐                │
│            │      Exit        │                │
│            └──────────────────┘                │
│                                                 │
└─────────────────────────────────────────────────┘
```

### Admin Dashboard
```
┌─────────────────────────────────────────────────┐
│                                                 │
│              Admin Dashboard                     │
│                                                 │
│  ┌──────────────┐  ┌──────────────┐            │
│  │ Add Medicine │  │   Billing    │            │
│  └──────────────┘  └──────────────┘            │
│                                                 │
│  ┌──────────────┐  ┌──────────────┐            │
│  │View Medicines│  │  View Bills  │            │
│  └──────────────┘  └──────────────┘            │
│                                                 │
│  ┌──────────────┐  ┌──────────────┐            │
│  │Search Medicine│ │ Sales Report │            │
│  └──────────────┘  └──────────────┘            │
│                                                 │
│  ┌──────────────┐  ┌──────────────┐            │
│  │ Update Stock │  │Reg. Employee │            │
│  └──────────────┘  └──────────────┘            │
│                                                 │
│           ┌──────────────┐                     │
│           │    Logout    │                     │
│           └──────────────┘                     │
│                                                 │
└─────────────────────────────────────────────────┘
```

### Cashier Dashboard
```
┌─────────────────────────────────────────────────┐
│                                                 │
│            Cashier Dashboard                     │
│                                                 │
│            ┌──────────────────┐                │
│            │  View Medicines  │                │
│            └──────────────────┘                │
│                                                 │
│            ┌──────────────────┐                │
│            │  Search Medicine │                │
│            └──────────────────┘                │
│                                                 │
│            ┌──────────────────┐                │
│            │      Billing     │                │
│            └──────────────────┘                │
│                                                 │
│            ┌──────────────────┐                │
│            │    View Bills    │                │
│            └──────────────────┘                │
│                                                 │
│            ┌──────────────────┐                │
│            │     Logout       │                │
│            └──────────────────┘                │
│                                                 │
└─────────────────────────────────────────────────┘
```

---

## 🗄️ Database Schema

### Database Name
**PharmaTrackDB**

### Tables

#### 1. Admin
| Column    | Type         | Description          |
|-----------|--------------|----------------------|
| id        | INT          | Primary Key (Auto)   |
| username  | VARCHAR(50)  | Admin username       |
| password  | VARCHAR(50)  | Admin password       |

#### 2. Employee
| Column      | Type         | Description          |
|-------------|--------------|----------------------|
| employeeId  | VARCHAR(20)  | Primary Key          |
| name        | VARCHAR(100) | Employee name        |
| mobile      | VARCHAR(15)  | Mobile number        |
| username    | VARCHAR(50)  | Login username       |
| password    | VARCHAR(50)  | Login password       |
| role        | VARCHAR(20)  | Role (Admin/Cashier) |

#### 3. Medicine
| Column        | Type          | Description          |
|---------------|---------------|----------------------|
| medicineId    | VARCHAR(20)   | Primary Key          |
| medicineName  | VARCHAR(100)  | Medicine name        |
| company       | VARCHAR(100)  | Manufacturer         |
| category      | VARCHAR(50)   | Medicine category    |
| batchNo       | VARCHAR(50)   | Batch number         |
| expiryDate    | DATE          | Expiry date          |
| purchasePrice | DECIMAL(10,2)| Purchase price       |
| sellingPrice  | DECIMAL(10,2)| Selling price        |
| quantity      | INT           | Stock quantity       |

#### 4. Bills
| Column      | Type          | Description          |
|-------------|---------------|----------------------|
| billId      | INT           | Primary Key (Auto)   |
| customerName| VARCHAR(100)  | Customer name        |
| totalAmount | DECIMAL(10,2)| Total bill amount    |
| billDate    | DATETIME      | Bill date/time       |

#### 5. BillItems
| Column    | Type          | Description          |
|-----------|---------------|----------------------|
| id        | INT           | Primary Key (Auto)   |
| billId    | INT           | Foreign Key (Bills)  |
| medicineId| VARCHAR(20)  | Foreign Key (Medicine)|
| quantity  | INT           | Item quantity        |
| price     | DECIMAL(10,2)| Item price           |

---

## 🚀 Installation

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- MySQL Server 5.7 or higher
- MySQL Connector/J (JDBC Driver)

### Step 1: Download MySQL Connector/J
1. Visit: https://dev.mysql.com/downloads/connector/j/
2. Download the Platform Independent version (ZIP archive)
3. Extract the ZIP file
4. Find `mysql-connector-j-8.x.x.jar` inside the extracted folder

### Step 2: Add MySQL Connector to Classpath
#### Option A: Command Line (Windows)
```bash
javac -cp ".;path\to\mysql-connector-j-8.x.x.jar" src/*.java
java -cp ".;path\to\mysql-connector-j-8.x.x.jar" src.MainPage
```

#### Option B: Command Line (Linux/Mac)
```bash
javac -cp ".:/path/to/mysql-connector-j-8.x.x.jar" src/*.java
java -cp ".:/path/to/mysql-connector-j-8.x.x.jar" src.MainPage
```

#### Option C: IDE (Eclipse/IntelliJ)
1. Right-click on project → Build Path → Configure Build Path
2. Add External JARs
3. Select the MySQL Connector JAR file
4. Apply and close

### Step 3: Configure MySQL Password
Open `src/DBConnection.java` and update the MySQL password:
```java
private static final String PASSWORD = "your_mysql_password";
```

---

## 🔧 Compilation

### Compile All Java Files
```bash
cd "c:/Users/sun97/Desktop/PharmaTrack – Smart Pharmacy Inventory & Billing System"
javac -cp ".;path\to\mysql-connector-j-8.x.x.jar" src/*.java
```

---

## ▶️ Running the Application

### Step 1: Run DatabaseSetup (First Time Only)
This creates the database and all required tables:
```bash
java -cp ".;path\to\mysql-connector-j-8.x.x.jar" src.DatabaseSetup
```

**Expected Output:**
- Database "PharmaTrackDB" created
- All tables created successfully
- Default admin account created

### Step 2: Run MainPage
This starts the main application:
```bash
java -cp ".;path\to\mysql-connector-j-8.x.x.jar" src.MainPage
```

---

## 🔑 Default Admin Credentials

| Username | Password |
|----------|----------|
| admin    | admin123 |

**Note:** After first login, register employees (cashiers) through the Admin Dashboard.

---

## ✨ Project Features

### Admin Features
- ✅ Add new medicines to inventory
- ✅ Update existing medicine details
- ✅ Delete medicines from inventory
- ✅ View all medicines in a table
- ✅ Search medicines by ID, name, or company
- ✅ Update stock quantities
- ✅ Generate customer bills
- ✅ View all bills
- ✅ View sales reports (revenue, best sellers, low stock)
- ✅ Register new employees (Admin/Cashier)
- ✅ Full access to all features

### Cashier Features
- ✅ View all medicines
- ✅ Search medicines
- ✅ Generate customer bills
- ✅ View all bills
- ❌ Cannot add/update/delete medicines
- ❌ Cannot update stock
- ❌ Cannot view sales reports
- ❌ Cannot register employees

### Validation Features
- ✅ Empty field validation
- ✅ Duplicate ID/username prevention
- ✅ Numeric field validation
- ✅ Stock availability check
- ✅ Negative quantity prevention
- ✅ Price validation (> 0)
- ✅ SQL injection prevention (PreparedStatement)

---

## 📊 Database Coding Standards

### Best Practices Used
- ✅ PreparedStatement for all SQL queries
- ✅ Proper resource closing in finally blocks
- ✅ SQL exception handling
- ✅ Transaction management for billing
- ✅ Foreign key constraints
- ✅ Auto-increment primary keys

---

## 🎨 GUI Design

### Design Standards
- **Background Color:** `new Color(224, 242, 241)` (Light Teal)
- **Primary Button Color:** `new Color(0, 150, 136)` (Teal)
- **Danger Button Color:** `new Color(183, 28, 28)` (Red)
- **Warning Button Color:** `new Color(255, 152, 0)` (Orange)
- **Text Color:** `new Color(0, 96, 100)` (Dark Teal)
- **Font:** Arial, sizes 12-24
- **Layout:** Manual positioning with `setLayout(null)`
- **Window Centering:** `setLocationRelativeTo(null)`

### Components Used
- JFrame (Main windows)
- JButton (Action buttons)
- JLabel (Text labels)
- JTextField (Input fields)
- JPasswordField (Password input)
- JTable (Data display)
- JScrollPane (Scrollable areas)
- JOptionPane (Dialogs)
- JComboBox (Dropdown lists)

---

## 🔮 Future Scope

### Potential Enhancements
1. **Barcode Scanner Integration** - Scan medicine barcodes for quick billing
2. **Expiry Date Alerts** - Automatic notifications for expiring medicines
3. **Supplier Management** - Track medicine suppliers and orders
4. **Customer Management** - Maintain customer database and history
5. **Prescription Management** - Handle doctor prescriptions
6. **Discount System** - Apply discounts on medicines and bills
7. **Tax Calculation** - Automatic tax calculation in bills
8. **Receipt Printing** - Generate and print bill receipts
9. **Data Export** - Export reports to PDF/Excel
10. **Backup/Restore** - Database backup and restore functionality
11. **Multi-branch Support** - Manage multiple pharmacy branches
12. **Web Interface** - Browser-based version using Java Web technologies

---

## 📝 Coding Style

### Project Characteristics
- **Beginner-friendly** - Simple, readable code
- **Well-commented** - Every file has documentation comments
- **Object-oriented** - Proper class structure
- **No frameworks** - Pure Core Java
- **No build tools** - Manual compilation
- **Independent classes** - Each class is self-contained
- **Meaningful names** - Clear variable and method names
- **100-300 lines per file** - Manageable file sizes

---

## 🐛 Troubleshooting

### Common Issues

#### Issue: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
**Solution:** Ensure MySQL Connector JAR is in the classpath.

#### Issue: "Access denied for user 'root'@'localhost'"
**Solution:** Check MySQL password in `DBConnection.java`.

#### Issue: "Unknown database 'PharmaTrackDB'"
**Solution:** Run `DatabaseSetup.java` first to create the database.

#### Issue: Tables not created
**Solution:** Ensure MySQL server is running before running `DatabaseSetup.java`.

#### Issue: Port 3306 already in use
**Solution:** Check if MySQL is already running or change port in URL.

---

## 📚 Learning Outcomes

This project helps students learn:
- Core Java programming concepts
- Java Swing GUI development
- JDBC database connectivity
- SQL database operations
- PreparedStatement for security
- Exception handling
- Object-oriented programming
- Event-driven programming
- Transaction management

---

## 📄 License

This project is created for educational purposes. Feel free to use, modify, and distribute for learning.

---

## 👨‍💻 Developer

B.Tech/College Student Project

---

## 📞 Support

For any queries or issues, please refer to the code comments or contact your project guide.

---

**Version:** 1.0  
**Last Updated:** 2024  
**Technology:** Core Java + Swing + JDBC + MySQL
