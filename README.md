# QueryMind AI

AI-powered RAG (Retrieval-Augmented Generation) assistant built with Spring Boot and Spring AI.

It stores document embeddings in MariaDB Vector Store and answers questions using similarity search, so answers come from your own documents instead of only the LLM.

## Features
- Upload and index documents
- Vector similarity search using MariaDB
- Question answering with RAG
- REST APIs built with Spring Boot
- Local LLM support with Ollama

## Tech Stack
- Java
- Spring Boot
- Spring AI
- MariaDB (Vector Store)
- Ollama
- Maven

## How It Works
1. Document text is converted into embeddings
2. Embeddings are stored in MariaDB vector table
3. User asks a question
4. Similarity search finds the most relevant document chunks
5. LLM generates answer using those chunks as context

## Run Locally
1. Clone the repository
```bash
git clone https://github.com/pratiknalawade111-sketch/querymind-ai.git
