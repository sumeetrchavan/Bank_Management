# Bank Management System - Frontend

React.js frontend application for the Bank Management System with Material-UI components.

## 🏗️ Architecture

This frontend follows modern React patterns:

- **Functional Components**: Using React hooks
- **Material-UI**: For consistent and beautiful UI components
- **React Router**: For navigation and routing
- **Axios**: For API communication
- **Component-based**: Modular and reusable components

## 🚀 Features

- ✅ Modern React.js with functional components and hooks
- ✅ Material-UI for beautiful and responsive design
- ✅ Complete CRUD operations (Create, Read, Update, Delete)
- ✅ Form validation and error handling
- ✅ Loading states and user feedback
- ✅ Responsive design for all screen sizes
- ✅ React Router for navigation
- ✅ Axios for API communication
- ✅ Confirmation dialogs for destructive actions

## 🛠️ Prerequisites

- Node.js 14 or higher
- npm or yarn
- Backend server running on `http://localhost:8080`

## 📦 Setup Instructions

### 1. Install Dependencies

```bash
cd frontend
npm install
```

### 2. Start Development Server

```bash
npm start
```

The application will start on `http://localhost:3000`

### 3. Build for Production

```bash
npm run build
```

## 🎯 Available Scripts

| Script | Description |
|--------|-------------|
| `npm start` | Starts the development server |
| `npm run build` | Builds the app for production |
| `npm test` | Launches the test runner |
| `npm run eject` | Ejects from Create React App |

## 📁 Project Structure

```
src/
├── components/              # React Components
│   ├── CustomerList.js      # Customer listing page
│   ├── CustomerForm.js      # Add/Edit customer form
│   ├── CustomerView.js      # Customer details view
│   └── Navigation.js        # Navigation component
├── services/                # API Services
│   └── api.js              # Axios configuration and API calls
├── App.js                   # Main application component
├── index.js                 # Application entry point
└── index.css               # Global styles
```

## 🎨 Components

### CustomerList
- Displays all customers in a table format
- Actions: View, Edit, Delete
- Responsive design with Material-UI table
- Delete confirmation dialog

### CustomerForm
- Handles both create and edit operations
- Form validation with error messages
- Material-UI form components
- Loading states during submission

### CustomerView
- Detailed customer information display
- Quick action buttons
- Responsive layout with cards

### Navigation
- Main navigation menu
- Material-UI buttons with icons
- Responsive design

## 🔧 Configuration

### API Configuration

Update the API base URL in `src/services/api.js`:

```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

### Material-UI Theme

Customize the theme in `src/App.js`:

```javascript
const theme = createTheme({
  palette: {
    primary: {
      main: '#1976d2',
    },
    secondary: {
      main: '#dc004e',
    },
  },
});
```

## 🧪 Testing

```bash
# Run tests in watch mode
npm test

# Run tests with coverage
npm test -- --coverage

# Run tests in CI mode
npm test -- --watchAll=false
```

## 🚀 Deployment

### Build for Production

```bash
npm run build
```

This creates a `build` folder with optimized production files.

### Deploy to Static Hosting

The `build` folder can be deployed to:
- Netlify
- Vercel
- GitHub Pages
- AWS S3
- Any static file server

### Environment Variables

Create a `.env` file for environment-specific configuration:

```env
REACT_APP_API_URL=http://localhost:8080/api
REACT_APP_ENV=development
```

## 🎨 UI/UX Features

### Responsive Design
- Mobile-first approach
- Responsive tables and forms
- Adaptive navigation

### User Experience
- Loading indicators
- Error messages
- Success notifications
- Confirmation dialogs
- Form validation feedback

### Material-UI Components
- Tables with sorting and pagination
- Forms with validation
- Dialogs and modals
- Cards and paper components
- Icons and typography

## 🔍 Development

### Code Structure
- Functional components with hooks
- Custom hooks for reusable logic
- Service layer for API calls
- Component composition

### Best Practices
- PropTypes for type checking
- Error boundaries for error handling
- Memoization for performance
- Clean and readable code

## 🛡️ Security

- Input validation on forms
- XSS prevention through React
- Secure API communication
- Error handling without information leakage

## 📱 Browser Support

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## 🤝 Contributing

1. Follow React best practices
2. Use functional components and hooks
3. Add proper error handling
4. Write tests for new features
5. Follow Material-UI design patterns
6. Ensure responsive design

## 📝 License

This project is licensed under the MIT License.

## 🎉 Acknowledgments

- React team for the amazing framework
- Material-UI team for the beautiful components
- Create React App team for the excellent tooling 