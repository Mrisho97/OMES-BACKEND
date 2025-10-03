package com.omes.controller;

import com.omes.entity.News;
import com.omes.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")
public class NewsController {

    @Autowired
    private NewsService newsService;

    private static final DateTimeFormatter formatter = 
            DateTimeFormatter.ofPattern("EEEE MMMM d, yyyy hh:mm a", Locale.ENGLISH);

    @GetMapping("/news")
    public Map<String, Object> getAllNews() {
        Map<String, Object> response = new HashMap<>();
        try {
            List<News> newsList = newsService.getAllNews(); // fetch from DB

            List<Map<String, Object>> dataList = new ArrayList<>();
            for (News news : newsList) {
                Map<String, Object> newsItem = new HashMap<>();
                newsItem.put("id", news.getId());
                newsItem.put("photo", news.getPhoto());
                newsItem.put("heading", news.getHeading());
                newsItem.put("description", news.getDescription());
                newsItem.put("author", news.getAuthor());
                newsItem.put("positionOfAuthor", news.getPositionOfAuthor());
                newsItem.put("date_created", news.getDateCreated() != null ? news.getDateCreated().format(formatter) : null);
                newsItem.put("date_edited", news.getDateEdited() != null ? news.getDateEdited().format(formatter) : null);
                dataList.add(newsItem);
            }

            response.put("success", true);
            response.put("data", dataList);
            response.put("error", null);

        } catch (Exception e) {
            response.put("success", false);
            response.put("data", null);
            response.put("error", e.getMessage());
        }

        return response;
    }
}
