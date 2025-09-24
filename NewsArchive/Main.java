/**
 * The Main class demonstrates the functionality of the NewsArchiveImpl class.
 * It creates and manages news objects, adds them to the news archive, performs operations
 * such as adding, updating, deleting news, searching news by category, keyword, mapped keyword,
 * counting keyword occurrences, and mapping keywords to related words.
 * The main method serves as tests the functionality of this program.
 * 
 * 4/14/2024
 */

import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
    	
        NewsArchiveImpl newsArchive = new NewsArchiveImpl("Title","Content",new Date(16, 3, 2024), NewsCategory.ARCHAEOLOGY, List.of("kw1", "kw2","kw3"), List.of("rw1", "rw2"));
        // Creates some News object
        News news1 = new NewsArchiveImpl("SpaceX launches Starlink satellites from Cape Canaveral.",
        		"SpaceX at the Cape Canaveral Space Force Station, 23 Starlink satellites were sent into orbit during a Falcon 9 launch.",
        		new Date(12, 4, 2024), NewsCategory.AEROSPACE_AND_AVIATION, List.of("SpaceX", "Starlink","satellites"), List.of("Elon Musk", "rocket"));
        News news2 = new NewsArchiveImpl("Low family income linked to altered patterns of brain connectivity in children",
        		"A study found that lower family income is linked to changes in children's brain connectivity, particularly areas related to cognition and sensory processing, highlighting the impact of socioeconomic status on brain development and cognitive performance.",
        		new Date(13, 4, 2024), NewsCategory.BRAIN_AND_NEUROSCIENCE, List.of("brain", "cognition"), List.of("IQ", "intelligence"));
        News news3 = new NewsArchiveImpl("Researchers develop first genetic maps for disease-linked DNA repeats",
        		"A research team built the first genetic reference maps for short lengths of DNA repeated multiple times which are known to cause more than 50 lethal human diseases, including amyotrophic lateral sclerosis, Huntington's disease and multiple cancers.",
        		new Date(11, 4, 2024), NewsCategory.BIOTECHNOLOGY, List.of("genetic", "DNA"), List.of("diseases", "cancers"));
        News news4 = new NewsArchiveImpl("Chinese archeologists have dug up fresh clues about early humans.",
        		"Researchers uncover dramatic new evidence about paleolithic people, turning back the clock on a key moment in prehistory\r\n"
        		+ "Insights about diet, abilities and beliefs could ‘upend’ our understanding about how Old Stone Age people lived",
        		new Date(12, 4, 2024), NewsCategory.ARCHAEOLOGY, List.of("archeologists", "paleolithic"), List.of("Stone Age", "prehistory"));
        News news5 = new NewsArchiveImpl("BlackRock assets hit record $10.5 trillion as markets surge",
        		"BlackRock announced in January the acquisition of Global Infrastructure Partners for $12.5 billion, as the asset manager aims to expand into private markets and alternative assets through infrastructure investments around the globe.",
        		new Date(13, 4, 2024), NewsCategory.FINANCIAL_INVESTMENT, List.of("BlackRock", "assets","investment"), List.of("market", "trillion"));
        News news6 = new NewsArchiveImpl("75% of enterprise coders will use AI helpers by 2028.",
        		"The study of nearly 600 global respondents found that nearly two-thirds (63%) of organizations are either piloting, deploying, or have already deployed AI code assistants, highlighting the efficiency-boosting technology’s pivotal role in programming.",
        		new Date(9, 4, 2024), NewsCategory.TECHNOLOGY, List.of("AI", "coders","programming"), List.of("software engineers", "generate"));
        News news7 = new NewsArchiveImpl("Elon Musk predicts AI will overtake human intelligence next year",
        		"Elon Musk has been consistently bullish on the development of so-called artificial general intelligence, AI tools so powerful they can beat the most capable individuals in any domain.",
        		new Date(11, 4, 2024), NewsCategory.TECHNOLOGY, List.of("AI", "artificial"), List.of("future"));

        // Adds some news
        newsArchive.addNews(news1);
        newsArchive.addNews(news2);
        newsArchive.addNews(news3);
        newsArchive.addNews(news4);
        newsArchive.addNews(news5);
        newsArchive.addNews(news6);
        newsArchive.addNews(news7);

        // Display all news
        System.out.println("All News:");
        List<News> allNews = newsArchive.getAllNews();
        for (News news : allNews) {
        	System.out.println(news.toString());
        }
        
        // Delete news
        newsArchive.deleteNews("BlackRock assets hit record $10.5 trillion as markets surge");

        // Gets the specific category news
        List<News> categoryNews = newsArchive.getNewsByCategory(NewsCategory.BIOTECHNOLOGY);
        System.out.println("BIOTECHNOLOGY News:");
        for (News news : categoryNews) {
            System.out.println(news.getTitle());
        }
        
        // Search news by keywords
        List<News> keywordNews = newsArchive.searchByKeyword("SpaceX");
        System.out.println("\nNews with keyword 'SpaceX':");
        for (News news : keywordNews) {
            System.out.println(news.getContent());
        }

        // Counts keywords occurrences in specific category
        long occurrences = newsArchive.countKeywordOccurrences("SpaceX");
        System.out.println("\nNumber of SpaceX occurence: " + occurrences);

        // Map the keyword and related word
        newsArchive.mapKeywords(List.of("SpaceX","Starlink"), List.of("Elon Musk","rocket"));
        List<String> relatedWords1 = newsArchive.MappedKeyword("SpaceX");
        List<String> relatedWords2 = newsArchive.MappedKeyword("Starlink");
        System.out.println("\nRelated Words for SpaceX: " + relatedWords1);
        System.out.println("Related Words for Starlink: " + relatedWords2);

        // Search news by mapped keyword
        List<News> matchingNews = newsArchive.searchByMapped("SpaceX");
        System.out.println("\nRelated News for SpaceX:");
        for (News news : matchingNews) {
            System.out.println(news.getContent());
            System.out.println();
        }
        
        // Use Predicate to filter certain words in title
        Predicate<News> keywordPredicate = news -> news.getTitle().contains("Musk");
        List<News> filteredNewsList = newsArchive.getList(keywordPredicate);
        filteredNewsList.forEach(news -> System.out.println(news));
        
        // Get the news list with tile
        List<String> newsTitles = newsArchive.mapNewsTitles();
        System.out.println("News Titles:");
        newsTitles.forEach(System.out::println);
    } 
   
}