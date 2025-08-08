# Kafka Demo Project in Java

## Kafka commands

**Note:** This is for local development only.

### Start Kafka in detached mode
docker compose up -d

### Verify docker containers
docker ps

### Stop Kafka
docker compose down

### Create a topic in Kafka
docker exec -it kafka kafka-topics.sh --create \
--topic demo-topic \
--bootstrap-server localhost:9092 \
--partitions 3 \
--replication-factor 1

### List topics in Kafka
docker exec -it kafka kafka-topics.sh --list --bootstrap-server localhost:9092

### Change the local branch name to "main"
git branch -M main

### update the origin to remote
git remote add origin git@github.com:narayanachebolu/kafka-demo.git

### push changes to origin
git push -u origin main