package com.GermanVocabulary.demo.controller;

import com.GermanVocabulary.demo.dto.VocabularyResponse;
import com.GermanVocabulary.demo.service.GermanVocabularyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
@Controller 
public class VocabularyViewController {
 
    private final GermanVocabularyService vocabularyService;

    public VocabularyViewController(GermanVocabularyService vocabularyService){
        this.vocabularyService = vocabularyService;
    }

    @GetMapping("/")
    public String showVocabularyPage(@RequestParam(value = "niveau", required = false ) String niveau, Model model){
     
        List<VocabularyResponse> words = (niveau != null && !niveau.isEmpty() && !niveau.equalsIgnoreCase("ALL"))
            ? vocabularyService.getVocabularyByNiveau(niveau) 
            : vocabularyService.getAllVocabulary();
        model.addAttribute("words", words);
        model.addAttribute("selectedniveau", niveau!=null ? niveau :"ALL");
        return "index";
    }
}
