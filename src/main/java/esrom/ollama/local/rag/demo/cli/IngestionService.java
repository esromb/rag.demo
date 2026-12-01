package esrom.ollama.local.rag.demo.cli;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class IngestionService implements CommandLineRunner {
    private static final Logger logger = LoggerFactory.getLogger(IngestionService.class);
    private final VectorStore vectorStore;

    @Value("classpath:/docs/Esrom Consultancy.pdf")
    private Resource esromConsultancyPdf;

    public IngestionService (VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }
    @Override
    public void run(String... args) throws Exception {
        var pdfReader = new PagePdfDocumentReader(
                esromConsultancyPdf,
                PdfDocumentReaderConfig.builder()
                        .withPageTopMargin(0)
                        .withPageBottomMargin(0)
                        .build()
        );
        List<Document> rawDocuments = pdfReader.get();

        TokenTextSplitter splitter = TokenTextSplitter.builder().build();
        List<Document> splitDocuments = splitter.apply(rawDocuments);

        // 3. Store embeddings in pgvector
        vectorStore.add(splitDocuments);
        logger.info("Vector store loaded with Esrom Consultancy PDF");
    }
}
