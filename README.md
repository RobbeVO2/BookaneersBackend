# Bookaneers Project Instructions

## Docker
setup the docker container by moving to infrastructure directory and giving in the command
``` shell
docker compose up -d
```
and close it again with
``` shell
docker compose down
```
you can find the configuration of the container in [docker-compose.yml](infrastructure%2Fdocker-compose.yml)

## LLM server
wij maken gebruik van LM studio om een API server op te zetten waar we het model aanspreken. dit creëert een localhost server
maar we weten zelf niet of dit ook gedeployde servers ondersteund

