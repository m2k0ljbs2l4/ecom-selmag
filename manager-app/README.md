```bash
# Остановить контейнер
docker stop manager-db

# Удалить контейнер
docker rm manager-db

# Запустить заново (БД будет чистой)
docker run --name manager-db -p 5435:5432 -e POSTGRES_DB=manager -e POSTGRES_USER=manager -e POSTGRES_PASSWORD=manager postgres:16
```