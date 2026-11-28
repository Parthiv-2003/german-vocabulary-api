package com.GermanVocabulary.demo.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data 
@Builder
@NoArgsConstructor 
@AllArgsConstructor 
public class VocabularyResponse {
    
    private String wort;
    private String symbol;
    private String niveau;
    private String definition;
    private String beispiel;


}
