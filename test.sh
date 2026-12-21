#!/bin/bash

echo "Load-balancing responses:"
for i in $(seq 1 4); do
  curl -s http://localhost:3000/
  echo
done

echo
echo "Rate-limit status codes:"
sleep 5
for i in $(seq 1 8); do
  curl -s -o /dev/null -w "%{http_code}\n" http://localhost:3000/
done
