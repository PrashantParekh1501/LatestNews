package com.example.LatestNews.service;

import com.example.LatestNews.dto.CustomerRequest;
import com.example.LatestNews.dto.CustomerResponse;
import com.example.LatestNews.dto.NewsResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NewsService {

    RestTemplate restTemplate = new RestTemplate();

    private final String BASE_URL = "https://newsapi.org/v2";
    private final String API_KEY = "6602cd7e209da4a80a4f5ec2e072ccd37";

    private final String ECOMMERSE_BASE_URL = "http://localhost:9999/api/v1";

    public NewsResponse getNewsByCountry(String countryCode) {
        String url = BASE_URL + "/top-headlines?country="+countryCode+"&apiKey="+API_KEY;
        NewsResponse response = restTemplate.getForObject(url, NewsResponse.class);
        return response;
    }

    //take from prev ecommerse project
    public CustomerResponse addCustomer(CustomerRequest customerRequest) {
        String url = ECOMMERSE_BASE_URL+"/customer";
//        HttpHeaders httpHeaders = new HttpHeaders();
        HttpEntity<CustomerRequest> httpEntity = new HttpEntity<>(customerRequest);
       CustomerResponse customerResponse =  restTemplate.postForObject(url, httpEntity, CustomerResponse.class);
       return customerResponse;
    }
}
