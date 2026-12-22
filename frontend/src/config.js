// src/config.js
const config = {
    // Change to import.meta.env, and note that variables in the .env file must start with VITE_
    apiUrl: import.meta.env.VITE_API_URL || 'http://localhost:8080/api',
    appName: import.meta.env.VITE_APP_NAME || 'My App'
};

export default config;