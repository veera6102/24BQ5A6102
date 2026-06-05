# Stage 1

## APIs

GET /notifications

GET /notifications/{id}

POST /notifications

PUT /notifications/{id}/read

DELETE /notifications/{id}

## Real Time Notifications

WebSocket will be used for real-time notifications.

# Stage 2

Database: PostgreSQL

Table:

notifications
-------------
id
studentId
title
message
notificationType
isRead
createdAt

Problems:
- Slow queries
- Large tables

Solutions:
- Indexing
- Partitioning
- Read replicas

# Stage 3

Slow Query:

SELECT *
FROM notifications
WHERE studentID = 1042
AND isRead = false
ORDER BY createdAt DESC;

Reason:
Full table scan.

Index:

CREATE INDEX idx_notification
ON notifications(studentID,isRead,createdAt);

Placement Query:

SELECT *
FROM notifications
WHERE notificationType='Placement'
AND createdAt >= NOW() - INTERVAL '7 DAYS';

# Stage 4

Solutions:

1. Pagination
2. Redis Cache
3. Infinite Scroll
4. Read Replicas

Tradeoffs:

Redis:
+ Fast
- Extra memory

Pagination:
+ Less DB load
- More API requests

# Stage 5

Problems:

- Sequential processing
- Slow for 50000 students
- No retries

Solution:

Use RabbitMQ/Kafka.

Flow:

HR
↓
Queue
↓
Workers
↓
Email Service
↓
Push Notification Service

Benefits:

- Retry support
- Scalable
- Fault tolerant