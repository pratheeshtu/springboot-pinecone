# Spring Boot AI Vector Search with Pinecone and LangChain4j

This project demonstrates how to integrate **LangChain4j**, a Java library for building LLM-powered applications, with **Spring Boot** to create a simple AI service that stores and searches vector embeddings using **Pinecone Vector Database**.

---

## Features

1. Store text data as **vector embeddings** in Pinecone.
2. Perform **cosine similarity searches** on stored embeddings.
3. Two REST API endpoints:
   - `/api/ai/pinechat-store` → Store text(s) in Pinecone.
   - `/api/ai/pinechat` → Search for similar text(s) using a query string.
4. Spring Boot WAR file deployment compatible with servers like **Tomcat**.

---

## Prerequisites

1. Java 17+ installed.
2. Maven or Gradle build system.
3. Pinecone account:
   - Sign up at [https://www.pinecone.io/](https://www.pinecone.io/)
   - Create an API key and a vector index.

---


