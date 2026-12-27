# Etapa 1: compilar Angular
FROM node:24-alpine AS build
WORKDIR /app
COPY package*.json ./
# Instala las versiones exactas del lock
RUN npm ci
COPY . .
RUN npm run build

# Etapa 2: servir los archivos con Nginx
FROM nginx:stable-alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=build /app/dist/frontend/browser /usr/share/nginx/html
