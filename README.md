# ⚡ Mini-Redis Clone (Java)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Sockets](https://img.shields.io/badge/TCP/IP_Sockets-007396?style=for-the-badge)
![Multithreading](https://img.shields.io/badge/Multithreading-4CAF50?style=for-the-badge)

A fully functional, multi-threaded, in-memory key-value data store built completely from scratch in Java. This project mimics the core mechanics of Redis, utilizing raw TCP sockets for client-server communication and concurrent data structures for thread-safe operations.

## 🚀 Key Features

- **Multi-Threaded Architecture:** Handles multiple client connections simultaneously using Java `Thread` and `Runnable`.
- **Thread-Safe In-Memory Storage:** Utilizes `ConcurrentHashMap` to prevent race conditions and `ConcurrentModificationException` during high-volume read/write operations.
- **Data Persistence (RDB Snapshot):** Includes a `SAVE` command that serializes the in-memory state to a local `dump.db` file, which is automatically loaded upon server restart to prevent data loss.
- **Zero Dependencies:** Built entirely using Java's standard libraries (`java.net`, `java.io`, `java.util.concurrent`).

## 🛠️ Supported Commands

- `SET <key> <value>`: Stores a key-value pair in memory.
- `GET <key>`: Retrieves the value associated with the key (returns `(nil)` if not found).
- `DELETE <key>`: Removes the key and its value from memory (returns `1` if successful, `0` if not found).
- `SAVE`: Persists the current database state to the disk (`dump.db`).

## 💻 How to Run and Test Locally

1. Clone the repository and compile the Java files:
   ```bash
   git clone [https://github.com/0zan0cak/Mini-Redis-Clone.git](https://github.com/0zan0cak/Mini-Redis-Clone.git)
   javac Server.java
   ```
