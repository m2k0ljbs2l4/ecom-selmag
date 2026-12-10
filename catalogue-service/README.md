DOCKER = docker
.PHONY: all start stop clean

all: start

start:
	docker run --name catalogue-db -p 5434:5432 -e POSTGRES_DB=catalogue -e POSTGRES_USER=catalogue -e POSTGRES_PASSWORD=catalogue postgres:16

stop:
	docker stop catalogue-db

clean: stop
	docker rm -f catalogue-db

rebuild: clean all