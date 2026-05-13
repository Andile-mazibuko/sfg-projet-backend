package com.agilesync.AgileSync.services;

import com.agilesync.AgileSync.dto.AiProjectResponse;
import com.agilesync.AgileSync.dto.DocumentResponse;
import com.agilesync.AgileSync.model.*;
import com.agilesync.AgileSync.repo.DocumentRepository;
import com.agilesync.AgileSync.repo.SprintRepo;
import com.agilesync.AgileSync.repo.UserRepository;
import com.agilesync.AgileSync.repo.UserStoryRepo;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


@Service
public class DocumentService {
    private DocumentRepository documentRepository;
    private UserRepository userRepository;
    private SprintRepo sprintRepo;
    private AiService aiService;
    private UserStoryRepo userStoryRepo;

    public DocumentService(DocumentRepository documentRepository, UserRepository userRepository, SprintRepo sprintRepo, AiService aiService,UserStoryRepo userStoryRepo) {
        this.documentRepository = documentRepository;
        this.userRepository = userRepository;
        this.sprintRepo = sprintRepo;
        this.aiService = aiService;
        this.userStoryRepo = userStoryRepo;
    }

    public DocumentResponse upload(Long id, MultipartFile file) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Document doc = new Document();
        doc.setUser(user);
        doc.setStatus("Unprocessed");
        doc.setFileName(file.getOriginalFilename());
        try {
            doc.setFileBytes(file.getBytes());
        } catch (IOException e) {
            throw new RuntimeException("File processing failed");
        }

        return this.createDocResponse(documentRepository.save(doc));
    }

    public String getDocumentText(byte[] bytes) throws IOException {
        PDDocument pdDocument = PDDocument.load(bytes);
        PDFTextStripper textStripper = new PDFTextStripper();

        String pdfText = textStripper.getText(pdDocument);
        pdDocument.close();


        return pdfText;
    }
    public void deleteDocument(long id){
        Document doc = this.documentRepository.findById(id).orElseThrow();
        List<Sprint> docSPrints = this.sprintRepo.findByDoc(doc);
        for(Sprint sp: docSPrints){
            this.sprintRepo.delete(sp);
        }
        this.documentRepository.delete(doc);
    }
    public List<DocumentResponse> getUserDocuments(Long id){
        return this.documentRepository.findByUserId(id);
    }

    public byte[] getDocument(Long id){
        Document doc = this.documentRepository.findById(id).orElseThrow();
        return doc.getFileBytes();
    }
    public DocumentResponse getDocumentInfo(Long id){
        Document doc = this.documentRepository.findById(id).orElseThrow();
        return this.createDocResponse(doc);
    }


    /**
     *
     * @param id - document to update
     * @param status - new status
     */
    public void updateDocStatus(long id, String status){
        Document doc = this.documentRepository.findById(id).orElseThrow();
        doc.setStatus(status);
        this.documentRepository.save(doc);
    }

    /**
     * Generate sprints and user stories from sprints
     * @param sprints - AI response
     */
    public void generateSprints(Document doc,List<Sprint> sprints){

        for(Sprint s: sprints){
            s.setDoc(doc);
            for(UserStory userStory: s.getStories()){
                userStory.setSprint(s);
                for(TestCase testCase: userStory.getTestCases()){
                    testCase.setUserStory(userStory);
                    for(TestStep step: testCase.getSteps()){
                        step.setTestCase(testCase);
                    }
                }
            }
            sprintRepo.save(s);
        }
    }
    public Sprint generateSprint(Document doc, Sprint sprint){

        sprint.setDoc(doc);
        for(UserStory story: sprint.getStories()){
            story.setSprint(sprint);
            for(TestCase testCase: story.getTestCases()){
                testCase.setUserStory(story);
            }
        }
    return this.sprintRepo.save(sprint);
    }
    public Sprint getSprint(long id){
        return this.sprintRepo.findById(id).orElseThrow();
    }
    
    public List<UserStory> saveUserStories(Sprint sprint, List<UserStory> stories){
        List<UserStory> updatedItems = new ArrayList<>();
        for(UserStory story: stories){
            story.setSprint(sprint);
            for(TestCase tc : story.getTestCases()){
                tc.setUserStory(story);
            }
            updatedItems.add(this.userStoryRepo.save(story));
        }

        return updatedItems;
    }

//    public TestCase generateTestCase(TestCase ){
//
//    }

    public DocumentResponse getLastProcessedDocument(long userId) {

        List<DocumentResponse> docs= documentRepository.findLastProcessedDocument(userId,"Processed");

        if (docs.isEmpty()) {
            return null; // or throw custom exception
        }

        return docs.get(0);
    }

    public List<Sprint> getDocumentSprints(long id){
        Document doc = this.getDocumentById(id);

        return sprintRepo.findByDoc(doc);
    }

    public DocumentResponse createDocResponse(Document doc){
        DocumentResponse resp = new DocumentResponse();
        resp.setFileName(doc.getFileName());
        resp.setId(doc.getId());
        resp.setStatus(doc.getStatus());
        resp.setUploadDate(doc.getUploadDate());
        resp.setUserName(doc.getUser().getUserName());

        return resp;
    }
    public Document getDocumentById(long id){
        return this.documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found")
                );
    }

    /**
     * Async method that will process data in the backgraound while the application
     * continues with other operations
     * @param docId
     */
    @Async
    public void processDocumentAsync(Long docId) {

        try {
            Document doc = documentRepository.findById(docId)
                    .orElseThrow(() -> new RuntimeException("Doc not found"));

            updateDocStatus(doc.getId(), "Processing");

            String text = getDocumentText(doc.getFileBytes());

            AiProjectResponse resp = (AiProjectResponse) this.aiService.generateProjectPlan(text);

            generateSprints(doc, resp.getSprints());

            updateDocStatus(doc.getId(), "Processed");

        } catch (Exception e) {
            Document doc = documentRepository.findById(docId)
                    .orElseThrow(() -> new RuntimeException("Doc not found"));
            doc.setFailureReason(e.getMessage());
            System.out.println(e.getMessage());
            updateDocStatus(docId, "Failed");
        }
    }

    /**
     *
     * @param file - file to check no the database
     * @param userId - was the file uploaded by this user
     * @return - true if the file exist for the user
     */
    public boolean compareDocuments(MultipartFile file, long userId) throws IOException {
        List<Document> documents = extractDocumentsByFileName(file.getOriginalFilename());
        for(Document document: documents){

            if(document.getUser().getId() == userId){
                // file found. compare contents
                String docText = this.getDocumentText(document.getFileBytes());
                String fileText = this.getDocumentText(file.getBytes());

                return docText.equals(fileText);
            }
        }
        return false;
    }
    private List<Document> extractDocumentsByFileName(String fileName){
        return this.documentRepository.findByFileName(fileName);
    }

}
