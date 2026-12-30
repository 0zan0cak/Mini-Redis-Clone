# ⚡ Mini-Redis Clone (Java)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Sockets](https://img.shields.io/badge/TCP/IP_Sockets-007396?style=for-the-badge)
![Multithreading](https://img.shields.io/badge/Multithreading-4CAF50?style=for-the-badge)

A lightweight, multi-threaded, in-memory key-value data store built from scratch in core Java. This project implements core Redis-style mechanics using raw TCP sockets on port `6379`, concurrent client worker threads, and disk snapshot persistence without external dependencies.

## 🚀 Key Features

- **Multi-Threaded TCP Architecture:** Accepts concurrent client connections on port `6379` via `ServerSocket` and dispatches each client to a dedicated `ClientHandler` thread (`Runnable`).
- **Thread-Safe In-Memory Storage:** Uses `ConcurrentHashMap<String, String>` to handle concurrent reads and writes safely without race conditions or `ConcurrentModificationException`.
- **Disk Snapshot Persistence (`dump.db`):** Supports a `SAVE` command that serializes the in-memory store to `dump.db` and automatically reloads persisted entries on server startup.
- **Zero External Dependencies:** Built strictly with Java standard libraries (`java.net`, `java.io`, `java.util.concurrent`).

## 🏗️ Architecture & Project Structure

- `Server.java`: Binds a `ServerSocket` on port `6379`, initializes the shared `Database`, and spawns a `Thread` per incoming client connection.
- `ClientHandler.java`: Parses line-based text commands over each client socket and routes them to the shared `Database` instance.
- `Database.java`: Wraps `ConcurrentHashMap` for thread-safe `SET`/`GET`/`DELETE` operations and handles `dump.db` snapshot save/load I/O.

## 🛠️ Supported Commands

| Command | Description | Example Response |
| :--- | :--- | :--- |
| `SET <key> <value>` | Stores or updates a key-value pair in memory | `Ok` |
| `GET <key>` | Retrieves the value for `<key>` | `<value>` or `(nil)` |
| `DELETE <key>` | Removes `<key>` from memory | `1` (deleted) or `0` (missing) |
| `SAVE` | Persists the current in-memory store to `dump.db` | `OK - The database has been saved to disk!` |

## 💻 How to Run and Test Locally

**Prerequisites:** JDK 14+ (uses Java switch expressions).

1. Clone the repository and compile all source files:
   ```bash
   git clone https://github.com/0zan0cak/Mini-Redis-Clone.git
   cd Mini-Redis-Clone
   javac Server.java ClientHandler.java Database.java
   ```

2. Start the server (listens on port `6379`):
   ```bash
   java Server
   ```

3. Connect from another terminal using `nc` (Netcat) or `telnet`:
   ```bash
   nc localhost 6379
   ```
   Example session:
   ```text
   SET user ozan
   Ok
   GET user
   ozan
   SAVE
   OK - The database has been saved to disk!
   DELETE user
   1
   GET user
   (nil)
   ```
