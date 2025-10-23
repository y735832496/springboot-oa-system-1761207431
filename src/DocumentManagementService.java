import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DocumentManagementService {

    /**
     * Fetches all documents from the database.
     * @return List of documents.
     */
    @Transactional(readOnly = true)
    public List<Document> getAllDocuments() {
        // Implementation for fetching all documents
        return null;
    }

    /**
     * Fetches a specific document by its ID.
     * @param id The ID of the document to fetch.
     * @return The document with the given ID.
     */
    @Transactional(readOnly = true)
    public Document getDocumentById(Long id) {
        // Implementation for fetching a document by ID
        return null;
    }

    /**
     * Creates a new document and saves it to the database.
     * @param document The document to be created.
     * @return The created document.
     */
    @Transactional
    public Document createDocument(Document document) {
        // Implementation for creating a new document
        return null;
    }

    /**
     * Updates an existing document in the database.
     * @param document The document with updated information.
     * @return The updated document.
     */
    @Transactional
    public Document updateDocument(Document document) {
        // Implementation for updating a document
        return null;
    }

    /**
     * Deletes a document from the database.
     * @param id The ID of the document to delete.
     */
    @Transactional
    public void deleteDocument(Long id) {
        // Implementation for deleting a document
    }
}