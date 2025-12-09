package com.example.LatestNews.controller;

import com.example.LatestNews.dto.CustomerRequest;
import com.example.LatestNews.dto.CustomerResponse;
import com.example.LatestNews.dto.NewsResponse;
import com.example.LatestNews.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/news")
public class NewsController {

    @Autowired
    NewsService newsService;

    @GetMapping
    public ResponseEntity getNewsByCountry(@RequestParam(value = "country",
            required = false,
            defaultValue = "in") String countryCode){
        NewsResponse response =  newsService.getNewsByCountry(countryCode);
        return new ResponseEntity(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity addCustomer(@RequestBody  CustomerRequest customerRequest){
        CustomerResponse customerResponse = newsService.addCustomer(customerRequest);
        return new ResponseEntity(customerResponse,HttpStatus.CREATED);
    }
}
