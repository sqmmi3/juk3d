# Base image with Node.js and Expo CLI
FROM node:18

# Install expo-cli globally
RUN npm install -g expo-cli

# Create app directory
WORKDIR /app

# Copy package.json and lock file
COPY package.json package-lock.json* ./

# Install dependencies
RUN npm install
RUN npm install -g @expo/ngrok

# Copy the entire project
COPY . .

# Expose Expo's default ports
EXPOSE 8081 19000 19001 19002

# Start the Expo project
CMD ["npm", "start"]
