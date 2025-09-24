/**
 *  This interface represents a news article with basic attributes such as date, category, title, content, and keywords.
 *  It provides methods to get and set these attributes.
 * 
 * 4/11/2024
 */

import java.util.List;

public interface News {
	
    Date getDate();
    void setDate(Date date);
    
    NewsCategory getCategory();
    void setCategory(NewsCategory category);
    
    String getTitle();
    void setTitle(String title);
 
    String getContent();
    void setContent(String content);
    
    List<String> getKeywords();
    void setKeywords(List<String> keywords);
    
    List<String> getRelatedWords();
    void setRelatedWords(List<String> relatedWords); 
     
}

