package com.ottplatform.ott_backend.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ottplatform.ott_backend.models.Content;
import com.ottplatform.ott_backend.service.ContentService;

@RestController
@RequestMapping("/api/contents")
public class ContentController {
    private ContentService contentService;

    public ContentController(ContentService contentService){
        this.contentService = contentService;
    }

    @PostMapping
    public Content addContent(@RequestBody Content content){
        System.out.println("DEBUG Content: " + content.toString());
        return contentService.addContent(content);
    }

    @GetMapping
    public List<Content> getAllContents(){
        return contentService.getAllContents();
    }

    @GetMapping("/{id}")
    public Content getContentById(@PathVariable Long id){
        return contentService.getContentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteContent(@PathVariable Long id){
        contentService.deleteContent(id);
    }
}
