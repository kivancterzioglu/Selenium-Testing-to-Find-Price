package com.qa.automation.services;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class for parsing web page content using Jsoup
 */
public class ContentParser {
    
    /**
     * Fetches and parses meaningful paragraphs from a URL
     * @param url URL to fetch content from
     * @return List of meaningful paragraph texts
     */
    public List<String> parseMeaningfulParagraphs(String url) {
        List<String> paragraphs = new ArrayList<>();
        
        try {
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(10000)
                    .get();
            
            // Remove script and style elements
            doc.select("script, style").remove();
            
            // Get paragraphs
            Elements paraElements = doc.select("p");
            
            for (Element para : paraElements) {
                String text = para.text().trim();
                // Only include paragraphs with meaningful content (more than 50 characters)
                if (text.length() > 50 && !text.isEmpty()) {
                    paragraphs.add(text);
                }
            }
            
            // If no paragraphs found, try getting text from body
            if (paragraphs.isEmpty()) {
                String bodyText = doc.body().text();
                if (bodyText.length() > 50) {
                    // Split by sentences or chunks
                    String[] sentences = bodyText.split("\\. ");
                    for (String sentence : sentences) {
                        if (sentence.length() > 50) {
                            paragraphs.add(sentence);
                        }
                    }
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error fetching content from " + url + ": " + e.getMessage());
            paragraphs.add("Error: Could not fetch content from this URL.");
        } catch (Exception e) {
            System.err.println("Error parsing content from " + url + ": " + e.getMessage());
            paragraphs.add("Error: Could not parse content from this URL.");
        }
        
        return paragraphs;
    }
    
    /**
     * Gets combined text content from a URL
     * @param url URL to fetch content from
     * @return Combined text content
     */
    public String getCombinedContent(String url) {
        List<String> paragraphs = parseMeaningfulParagraphs(url);
        return String.join(" ", paragraphs);
    }
}

