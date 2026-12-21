Scalability and Traffic Management

Terminal 1
PORT=4001 node backend.js

Terminal 2
PORT=4002 node backend.js

Terminal 3
node proxy.js

Test load balancing
for i in $(seq 1 4); do curl -s http://localhost:3000/; echo; done

Test rate limiting
for i in $(seq 1 8); do curl -s -o /dev/null -w "%{http_code}\n" http://localhost:3000/; done

Run test.sh
./test.sh
