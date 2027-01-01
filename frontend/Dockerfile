FROM nginx:alpine
RUN printf '%s\n' 'server {' '  listen 8080;' '  root /usr/share/nginx/html;' '  index index.html;' '  location = /health { return 200 "OK"; }' '  location / { try_files $uri $uri/ /index.html; }' '}' > /etc/nginx/conf.d/default.conf
COPY index.html /usr/share/nginx/html/
COPY *.js /usr/share/nginx/html/
COPY *.css /usr/share/nginx/html/
EXPOSE 8080
