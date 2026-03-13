# KLEF FSAD Exam – Hibernate Course Management Project

## Project Structure
```
HibernateProject/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/klef/fsad/exam/
        │       ├── Course.java          ← Entity Class (Persistent Object)
        │       └── ClientDemo.java      ← Client Demo (Insert + View operations)
        └── resources/
            └── hibernate.cfg.xml        ← Hibernate Configuration
```

## Prerequisites
- Java 11+
- Maven 3.6+
- MySQL 8.x running on localhost:3306

## Database Setup
```sql
-- Run in MySQL (database is auto-created, but you can also create it manually)
CREATE DATABASE IF NOT EXISTS fsadexam;
```

## Configuration
Edit `src/main/resources/hibernate.cfg.xml` and update:
```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">YOUR_PASSWORD</property>
```

## Course Entity Properties
| Column          | Type        | Description                     |
|-----------------|-------------|---------------------------------|
| course_id       | INT (PK)    | Auto-generated primary key      |
| course_name     | VARCHAR(150)| Name of the course              |
| course_description | VARCHAR(500) | Course description           |
| course_date     | DATE        | Start date of the course        |
| course_status   | VARCHAR(50) | Active / Upcoming / Completed   |
| course_duration | INT         | Duration in weeks               |
| instructor_name | VARCHAR(100)| Instructor name                 |
| max_students    | INT         | Maximum enrollment capacity     |
| course_fee      | DOUBLE      | Course fee amount               |

## Operations Implemented
### Operation I – Insert Record
```java
Course course = new Course("Full Stack Application Development", ...);
int id = ClientDemo.insertCourse(course);
```

### Operation II – View Record by ID
```java
Course found = ClientDemo.viewCourseById(1);
```

## Run the Project
```bash
# 1. Build
mvn clean compile

# 2. Run
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

## Expected Console Output
```
═══════════════════════════════════════════════
   KLEF FSAD EXAM – Hibernate Course Manager
   Database : fsadexam
═══════════════════════════════════════════════

[ OPERATION I ] Inserting a new Course record...
✔  Course inserted successfully!
   Auto-Generated Course ID : 1

[ OPERATION II ] Retrieving Course by ID...
✔  Course found!
╔══════════════════════════════════════════╗
║           COURSE RECORD DETAILS          ║
╠══════════════════════════════════════════╣
║  ID          : 1
║  Name        : Full Stack Application Development
...
╚══════════════════════════════════════════╝
```
