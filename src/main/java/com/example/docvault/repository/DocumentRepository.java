package com.example.docvault.repository;

import com.example.docvault.entity.UploadedDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentRepository extends MongoRepository<UploadedDocument, String> {
    // findBy + UploadedBy → db.documents.find({ uploadedBy: email })
    List<UploadedDocument> findByUploadedBy(String email);
}
