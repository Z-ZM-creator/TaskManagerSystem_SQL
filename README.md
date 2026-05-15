# Project Production
> A multi-users task manager system based on Mybatis+Java+MySQL which structed by Maven structure.

This version of system transfer the sources of data from txt and `HashMap` to `MySQL`.Which truely shifting towards data persistence in engineering projects.

## Core features included :

- Multi-users SignUp/SignIn
- Several task CRUD
- status management
- State machine
- Mybatis object-relational mapping
- MySQL persistence storage 

## Tech stack

>The main tech stack including the following types:

- Java
- Mybatis
- MySQL
- Maven
- AI assistant-Codex
- JDBC

---

# Project Structure

```mermaid
graph TD
      A[System] --> B[pom.xml]
      A --> C[src]

      C --> D[main]
      C --> E[test]

      D --> F[java]
      D --> G[resources]

      F --> H[com.zzm.taskmanagersystem]
      H --> I[Main.java]
      H --> J[Service.java]
      H --> K[mapper]
      H --> L[pojo]
      H --> M[result]
      H --> N[util]

      K --> K1[UserMapper.java]

      L --> L1[model]
      L1 --> L2[TaskModel.java]
      L1 --> L3[UserModel.java]

      M --> M1[ServiceResult.java]

      N --> N1[SqlSessionFactoryUtils.java]

      G --> G1[jdbc.properties]
      G --> G2[log4j.xml]
      G --> G3[mybatis-config.xml]
      G --> G4[mappers]

      G4 --> G5[TaskMapper.xml]
      G4 --> G6[UserMapper.xml]

      E --> T[java]
      T --> T1[com.zzm.test]
      T1 --> T2[ServiceSmoke.java]
      T1 --> T3[util]
      T3 --> T4[SqlSessionFactoryUtilsTest.java]
```

---

# Database Design

>Because of it has two type of information set,and also it has necessary key connections between two datasets. To resolve this problem,we have taken the measures which setting frogien key to connect two datasets. The design of two datasets including the following types:

1. Users TABLE

| Field | Type | Null | Key | Extra |
|---|---|---|---|---|
| id | BIGINT | NO | PRI | AUTO_INCREMENT |
| username |varchar(20) | NO | - | - | - |
|password|varchar(30)|NO|-|-|-|

2. Tasks TABLE

| Field | Type | Null | Key | Extra |
|---|---|---|---|---|
|id|bigint|NO|PRI|auto_increment
|user_id|bigint|NO|MUL|-|
|taskname|varchar(50)|YES|-|-|
|status|varchar(20)|YES|-|-|

It is worth mentioning that:the **user_id** in the Tasks TABLE was setted as a forigen_key connnected with **id** in the Users TABLE:

```MySQL

CONSTRAINT fk_tasks_users
                           FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE ON UPDATE CASCADE

```

---

# Core Architecture

 1. SQL as the only source of truth

 Database is the only persistent data source.Without any other medium to save data.

 2. Layered architecture

- Main handles interaction.
- Service handles business logic.
- Mapper handles SQL execution.

3. Database-managed primary keys

- AUTO_INCREMENT is used for ID generation.
- Java no longer manages nextId manually.

4. Task status is controlled by Java enum and stored as VARCHAR in MySQL.

---

# Features

- User sign up / sign in
- Multi-user task isolation
- Task creation
- Task status update
- Database persistence
- MyBatis ORM mapping

--- 

# Purpose of coding

As a first project after I learned MySQL,Mybatis .It's more like a practice about data persistence.
Hopefully could give readers some inspiration

---

——赵子墨
——2026/5/15 In NanJing,JiangSu,China


