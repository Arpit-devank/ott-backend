package com.ottplatform.ott_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ottplatform.ott_backend.models.Content;
import com.ottplatform.ott_backend.repository.ContentRepository;

@Service
public class ContentService {
    private final ContentRepository contentRepository;

    public ContentService(ContentRepository contentRepository){
        this.contentRepository = contentRepository;
    }

    public Content addContent(Content content){
        return contentRepository.save(content);
    }

    public List<Content> getAllContents(){
        return contentRepository.findAll();
    }

    public Content getContentById(Long id){
        return contentRepository.findById(id).orElseThrow(()-> new RuntimeException("Content not found"));
    }

    public void deleteContent(Long id){
        contentRepository.deleteById(id);
    }
}
