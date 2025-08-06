# 🚀 Quick Setup Guide - Bank Management System

## ⚡ Quick Start

### Prerequisites Check
Make sure you have installed:
- ✅ Java 11+ (`java -version`)
- ✅ Maven 3.6+ (`mvn -version`)
- ✅ Node.js 14+ (`node -version`)
- ✅ MySQL 8.0+ (running on localhost:3306)

### 🗄️ Database Setup
1. Start MySQL server
2. Default credentials in `backend/src/main/resources/application.properties`:
   - Username: `root`
   - Password: `password`
   - Database: `bank_management` (auto-created)

### 🔧 Backend Setup (5 minutes)
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
✅ Backend running on: http://localhost:8080
✅ Swagger docs: http://localhost:8080/swagger-ui/

### 🎨 Frontend Setup (3 minutes)
```bash
cd frontend
npm install
npm start
```
✅ Frontend running on: http://localhost:3000

## 🎯 What You Get

### Backend Features
- ✅ RESTful APIs for customer CRUD operations
- ✅ MySQL database with JPA/Hibernate
- ✅ Input validation and error handling
- ✅ Swagger API documentation
- ✅ CORS enabled for frontend
- ✅ Layered architecture (Controller/Service/Repository)

### Frontend Features
- ✅ Modern React with Material-UI
- ✅ Customer listing with search/filter
- ✅ Add/Edit customer forms
- ✅ Customer details view
- ✅ Delete with confirmation
- ✅ Responsive design
- ✅ Loading states and error handling

## 🧪 Test the Application

1. **Create a Customer**:
   - Go to http://localhost:3000
   - Click "Add Customer"
   - Fill the form and submit

2. **View Customers**:
   - Navigate to "Customers" page
   - See all customers in a table

3. **Edit Customer**:
   - Click the edit icon on any customer
   - Modify details and save

4. **Delete Customer**:
   - Click the delete icon
   - Confirm deletion

5. **API Testing**:
   - Visit http://localhost:8080/swagger-ui/
   - Test all endpoints directly

## 📁 Project Structure
```
Bank Management/
├── backend/                 # Spring Boot Backend
│   ├── src/main/java/com/bankmanagement/
│   │   ├── controller/     # REST APIs
│   │   ├── service/        # Business Logic
│   │   ├── repository/     # Data Access
│   │   ├── model/          # JPA Entities
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── exception/      # Error Handling
│   │   └── config/         # Configuration
│   └── pom.xml
├── frontend/                # React Frontend
│   ├── src/components/     # React Components
│   ├── src/services/       # API Services
│   └── package.json
└── README.md
```

## 🔧 Configuration

### Database Configuration
Edit `backend/src/main/resources/application.properties`:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### API Configuration
Edit `frontend/src/services/api.js`:
```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

## 🚀 Deployment

### Backend Deployment
```bash
cd backend
mvn clean package
java -jar target/bank-management-system-0.0.1-SNAPSHOT.jar
```

### Frontend Deployment
```bash
cd frontend
npm run build
# Deploy build/ folder to any static hosting
```

## 🆘 Troubleshooting

### Common Issues

1. **Database Connection Error**:
   - Check MySQL is running
   - Verify credentials in application.properties
   - Ensure database exists or auto-create is enabled

2. **Port Already in Use**:
   - Backend: Change `server.port` in application.properties
   - Frontend: Use `PORT=3001 npm start`

3. **CORS Issues**:
   - Backend CORS is configured for http://localhost:3000
   - Check frontend API URL configuration

4. **Build Errors**:
   - Backend: `mvn clean install`
   - Frontend: `rm -rf node_modules && npm install`

## 📞 Support

- Check the main README.md for detailed documentation
- Review backend/README.md for backend-specific info
- Review frontend/README.md for frontend-specific info

---

**🎉 You're all set! Enjoy your Bank Management System!** 