package org.example.smartloan.config;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.allminilml6v2.AllMiniLmL6V2EmbeddingModel;
import dev.langchain4j.model.huggingface.HuggingFaceEmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeEmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeServerlessIndexConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static dev.langchain4j.internal.Utils.randomUUID;

@Configuration
public class LlmConfig {
    @Value("${pinecone.api.key}")
    private String pcKey;

    @Value("${hugging.face.api.key}")
    private String hugFaceKey;

     @Bean
    public EmbeddingModel embeddingModel() {
        //return new AllMiniLmL6V2EmbeddingModel();
         EmbeddingModel embeddingModel = HuggingFaceEmbeddingModel.builder()
                 .accessToken(hugFaceKey)  // your Hugging Face token
                 .modelId("thenlper/gte-large")
                 .build();
         return embeddingModel;
    }
    @Bean
    public EmbeddingStore<TextSegment> embeddingStore(EmbeddingModel embeddingModel) {
        if(System.getenv(pcKey)==null){
            System.out.println("Pinecone API Key is null..."+pcKey);
            System.setProperty("pcKey", pcKey);
        }
        System.out.println("Pinecone API Key: " + System.getProperty("pcKey"));
        EmbeddingStore<TextSegment> embeddingStore = PineconeEmbeddingStore.builder()
                .apiKey(System.getProperty("pcKey"))
                .index("docidx")
                .nameSpace(randomUUID())
                .createIndex(PineconeServerlessIndexConfig.builder()
                        .cloud("AWS")
                        .region("us-east-1")
                        .dimension(embeddingModel.dimension())
                        .build())
                .build();
        return embeddingStore;
    }
}
