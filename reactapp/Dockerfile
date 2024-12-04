# Step 1: Build the app
FROM node:16 AS builder

# Set working directory
WORKDIR /app

# Copy package.json and package-lock.json (if available)
COPY package*.json ./

# Install dependencies
RUN npm install

# Copy the rest of the application code
COPY . .

# Build the app
RUN npm run build

# Step 2: Serve the app using Nginx
FROM nginx:alpine

# Install curl (used to download envsubst)
RUN apk --no-cache add curl

# Download envsubst to handle environment variable substitution in Nginx config
RUN curl -L https://github.com/a8m/envsubst/releases/download/v1.2.0/envsubst-$(uname -s)-$(uname -m) -o envsubst && \
    chmod +x envsubst && \
    mv envsubst /usr/local/bin

# Copy custom Nginx configuration (optional, you can skip this if you don't need to modify the default Nginx config)
COPY ./nginx.conf /etc/nginx/nginx.template

# Copy the build output from the builder stage
COPY --from=builder /app/dist /usr/share/nginx/html

# Start Nginx and substitute environment variables in Nginx config
CMD ["/bin/sh", "-c", "envsubst < /etc/nginx/nginx.template > /etc/nginx/conf.d/default.conf && nginx -g 'daemon off;'"]
