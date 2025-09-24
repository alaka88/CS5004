/**
 * This abstract class represents a news archive with basic attributes such as date, category, title, content, and keywords.
 * It implements the News interface and provides abstract methods for news management operations.
 * 4/11/2024
 */

import java.util.List;

public abstract class NewsArchive implements News, SearchByAssociation {
	
	private Date date;
	private NewsCategory category; 
	private String title;
	private String content;
	private List<String> keywords;
    private List<String> relatedWords;
	
    
	//Constructs a new News object
	public NewsArchive(String title, String content, Date date, NewsCategory category, List<String> keywords, List<String> relatedWords) {
	    this.title = title;
	    this.content = content;
	    this.date = date;
	    this.category = category;
	    this.keywords = keywords;
        this.relatedWords = relatedWords;
	}
	
	// Getters and setters
	@Override
    public Date getDate() {
		return date;
	}

	@Override
	public void setDate(Date date) {
		this.date = date;
	}

	@Override
	public NewsCategory getCategory() {
		return category;
	}

	@Override
	public void setCategory(NewsCategory category) {
		this.category = category;
	}

	@Override
	public String getTitle() {
		return title;
	}
	
	@Override
	public void setTitle(String title) {
		this.title = title;
	}

	@Override
	public String getContent() {
		return content;
	}

	@Override
	public void setContent(String content) {
		this.content = content;
	}

	@Override
	public List<String> getKeywords() {
		return keywords;
	}
	
	@Override
	public void setKeywords(List<String> keywords) {
		this.keywords = keywords;
	}
	
	@Override
    public List<String> getRelatedWords() {
        return relatedWords;
    }
	
	@Override
	public void setRelatedWords(List<String> relatedWords) {
		this.relatedWords = relatedWords;
	}
    
	// Abstract methods to be implemented by concrete subclasses
    public abstract void addNews(News news);
    
    public abstract void deleteNews(String title);
    
    public abstract List<News> getAllNews();
    
    public abstract List<News> getNewsByCategory(NewsCategory catogory);
    
    // news presents in string
	public String toString() {
        return "Date: " + date + "\nCategory: " + category + "\nTitle: " + title + "\nContent: " + content;
    }

}