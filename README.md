This project explore how Retrieval-augmented generation (RAG) works. It uses spring AI, docker vector database (postgress). Ollama to run llama3.1. 
The PDF file I use for this project is Esrom Consultancy.pdf. It is loaded to vector DB with spring CLI. The example PDF currently reside in resources/docs folder.

To run this project 

#First download ollama

```
curl -fsSL https://ollama.com/install.sh | sh

```

Run specific model. For this project I choosed llama3.1

```

ollama run llama3.1

```

Take a look at the IngestionService.java class to see how "Esrom Consultancy.pdf" is loaded to vector DB. 

After running the application you can use postman or Insomnia to fetch for info about Esrom Consultancy. 

<img width="996" height="584" alt="image" src="https://github.com/user-attachments/assets/9e3f3a6f-eaa6-43a4-b80b-6efe93ea6cd7" />




