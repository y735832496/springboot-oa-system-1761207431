import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class DocumentManagementServiceTest {

    @Autowired
    private DocumentManagementService documentManagementService;

    @BeforeEach
    public void setUp() {
        // Setup for tests
    }

    /**
     * Test for creating a document.
     */
    @Test
    public void testCreateDocument() {
        String documentName = "Test Document";
        String content = "This is a test document content";
        Document document = documentManagementService.createDocument(documentName, content);
        assertNotNull(document);
        assertEquals(documentName, document.getName());
        assertEquals(content, document.getContent());
    }

    /**
     * Test for retrieving a document.
     */
    @Test
    public void testGetDocument() {
        String documentName = "Test Document";
        String content = "This is a test document content";
        Document document = documentManagementService.createDocument(documentName, content);
        Document retrievedDocument = documentManagementService.getDocument(document.getId());
        assertNotNull(retrievedDocument);
        assertEquals(document, retrievedDocument);
    }

    /**
     * Test for updating a document.
     */
    @Test
    public void testUpdateDocument() {
        String documentName = "Test Document";
        String content = "This is a test document content";
        Document document = documentManagementService.createDocument(documentName, content);
        String updatedContent = "Updated content of the document";
        documentManagementService.updateDocument(document.getId(), updatedContent);
        Document updatedDocument = documentManagementService.getDocument(document.getId());
        assertEquals(updatedContent, updatedDocument.getContent());
    }

    /**
     * Test for deleting a document.
     */
    @Test
    public void testDeleteDocument() {
        String documentName = "Test Document";
        String content = "This is a test document content";
        Document document = documentManagementService.createDocument(documentName, content);
        documentManagementService.deleteDocument(document.getId());
        Exception exception = assertThrows(EntityNotFoundException.class, () -> {
            documentManagementService.getDocument(document.getId());
        });
        assertEquals("Document not found", exception.getMessage());
    }
}