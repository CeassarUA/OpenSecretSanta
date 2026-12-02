docker buildx build --platform linux/arm64 -f server/Dockerfile -t ceassar/opensecretsanta-server:latest --push .

docker buildx build --platform linux/arm64 -f app/webApp/Dockerfile -t ceassar/opensecretsanta-web:latest --push .
