/**
 * This interface defines methods related to mapping keywords and 
 * searching news based on mapped keywords.
 * 
 * 4/14/2024
 */
import java.util.List;

public interface SearchByAssociation{
	
	// Maps keywords to their related words
    void mapKeywords(List<String> keywords, List<String> relatedWords);

    // Searches for news based on a mapped keyword
    List<String> MappedKeyword(String mappedKeyword);
    
}