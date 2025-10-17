Here’s a shorter and cleaner **README.md** version 👇

---

# 🪙 Simple Blockchain in Java

A minimal blockchain implementation in Java, inspired by [Programmers Blockchain’s tutorial](https://medium.com/programmers-blockchain/create-simple-blockchain-java-tutorial-from-scratch-6eeed3cb03fa).

---

## 📘 Overview

This project demonstrates the core blockchain concepts:

* Blocks linked by cryptographic hashes
* Proof-of-work mining with adjustable difficulty
* Chain validation
* JSON output using Gson

---

## 🛠 Requirements

* Java 17+
* Maven
* Gson dependency:

  ```xml
  <dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.13.2</version>
  </dependency>
  ```

---

## 🚀 Run

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass=com.srinivas.App
```

---

## 📂 Structure

```
src/
 └─ com/srinivas/
     ├─ App.java
     ├─ Block.java
     └─ StringUtil.java
```

---

## 💡 Features

* SHA-256 hashing for block creation
* Proof-of-work mining (`difficulty` setting)
* Chain validation
* JSON pretty-print via Gson

---

## ⚠ Note

This is an educational blockchain model — no transactions, consensus, or networking.
Use it for learning blockchain fundamentals only.
