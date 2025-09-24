/**
 * This class implements the NewsArchive interface, providing concrete implementation for news archiving operations.
 * 4/11/2024
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;


public class NewsArchiveImpl extends NewsArchive {
	
	// Instance variables
	private List<News> newsList = new ArrayList<>();
	// This variable represents a mapping between keywords related words .
	// store the mapping list
	private Map<String, List<String>> keywordToRelatedWordsMap = new HashMap<>();

	// Constructor
    public NewsArchiveImpl(String title, String content, Date date, NewsCategory category, List<String> keywords, List<String> relatedWords) {
        super(title, content, date, category, keywords, relatedWords);

    }
    
    // Add news into the list
	@Override
    public void addNews(News news) {
        newsList.add(news);
    }

	// Delete news by title from news list use predicate
    @Override
    public void deleteNews(String title) {
    	// Remove news with the specified title from the newsList
        newsList.removeIf(news->news.getTitle().equals(title));
    }

    // Put all news in the news list
    @Override
    public List<News> getAllNews() {
        return newsList;   // Return the entire newsList containing all news objects
    }  
    
    // get a news list with certain category
    @Override
    public List<News> getNewsByCategory(NewsCategory category) {
        return newsList.stream()
                .filter(news -> news.getCategory().equals(category))
                .collect(Collectors.toList());
    }
    
    // Search news by keyword and put in the list
    public List<News> searchByKeyword(String keyword) {
        return newsList.stream()
                .filter(news -> news.getTitle().contains(keyword) ||
                                news.getContent().contains(keyword) )                   
                .collect(Collectors.toList());
    }
    
    // use fold to count certain keyword occurrence in the news list
    public long countKeywordOccurrences(String keyword) {
        return newsList.stream()
                .filter(news -> news.getTitle().contains(keyword) ||
                                news.getContent().contains(keyword))                       
                .mapToLong(news -> 1) // map to number 1 as long as one news contain the keyword
                .reduce(0, Long::sum); // use reduce to get sum of the occurrence
    }
    
    // Maps keywords to their corresponding related words.
    public void mapKeywords(List<String> keywords, List<String> relatedWords) {
        for (int i = 0; i < keywords.size(); i++) {
            String keyword = keywords.get(i);  // Get the current keyword
            String relatedWord = relatedWords.get(i); // Get the related word corresponding to the keyword
            List<String> relatedWordList = new ArrayList<>();
            relatedWordList.add(relatedWord); // Add the related word to a list
            keywordToRelatedWordsMap.put(keyword, relatedWordList); // Map the keyword to its related word list in the keywordToRelatedWordsMap
        }
    }
    
    // Returns the related words mapped to the given keyword. 
    public List<String> MappedKeyword(String keyword) {
    	// Get the related words mapped to the given keyword 
        List<String> relatedWords = keywordToRelatedWordsMap.get(keyword);
        if (relatedWords != null) { // If related words exist for the keyword, return them
            return relatedWords;
        } else {
            return new ArrayList<>();
        }
    }
    
    // Searches for news based on the given mapped keyword, 
    // including direct matches and matches with related keywords.
    public List<News> searchByMapped(String mappedkeyword) {
        List<News> matchingNews = new ArrayList<>(); 
        
        // Get news directly matching the mapped keyword
        matchingNews.addAll(newsList.stream()
            .filter(news -> news.getTitle().contains(mappedkeyword) ||
                            news.getContent().contains(mappedkeyword))                       
            .collect(Collectors.toList()));
        
        // Get news matching related words
        List<String> relatedKeywords;
        if (keywordToRelatedWordsMap.containsKey(mappedkeyword)) {
            relatedKeywords = keywordToRelatedWordsMap.get(mappedkeyword);
        } else {
            relatedKeywords = Collections.emptyList();
        }
        matchingNews.addAll(newsList.stream()
            .filter(news -> relatedKeywords.stream()
                .anyMatch(relatedKeyword -> news.getTitle().contains(relatedKeyword) ||
                                            news.getContent().contains(relatedKeyword)))                                               
            .collect(Collectors.toList()));
        
        // Remove duplicate news
        List<News> finalNews = new ArrayList<>(new LinkedHashSet<>(matchingNews));
        
        return finalNews;
    }
    
    // Filter the news in certain condition
    public List<News> getList(Predicate<News> predicate){
    	return newsList.stream()
    			       .filter(predicate)
    			       .collect(Collectors.toList());
    }
    
    // Map the news to list with news title
    public List<String> mapNewsTitles() {
        List<String> newsTitles = newsList.stream()
                .map(News::getTitle) // convert News to title
                .collect(Collectors.toList()); 
        return newsTitles;
    }
    
    @Override
    public String toString() {
        String result = super.toString()+ "\n";
        for (News news : newsList) {
            result += news.toString()+ "\n";
        }
        return result;
    }
}