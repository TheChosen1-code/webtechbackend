package com.piyush.codolio.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class PlatformSyncService {

    private final RestTemplate restTemplate;

    public PlatformSyncService() {
        this.restTemplate = new RestTemplate();
    }

    public int syncLeetCode(String handle) {
        try {
            String url = "https://alfa-leetcode-api.onrender.com/" + handle + "/solved";
            HttpHeaders headers = new HttpHeaders();
            headers.set("User-Agent", "Mozilla/5.0");
            HttpEntity<String> entity = new HttpEntity<>("parameters", headers);
            
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                String json = response.getBody();
                Pattern pattern = Pattern.compile("\"solvedProblem\"\\s*:\\s*(\\d+)");
                Matcher matcher = pattern.matcher(json);
                if (matcher.find()) {
                    return Integer.parseInt(matcher.group(1));
                }
            }
        } catch (Exception e) {
            System.err.println("Error syncing LeetCode: " + e.getMessage());
        }
        return -1;
    }

    public int syncCodeforces(String handle) {
        try {
            String url = "https://codeforces.com/api/user.info?handles=" + handle;
            HttpHeaders headers = new HttpHeaders();
            headers.set("User-Agent", "Mozilla/5.0");
            HttpEntity<String> entity = new HttpEntity<>("parameters", headers);
            
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                String json = response.getBody();
                Pattern pattern = Pattern.compile("\"rating\"\\s*:\\s*(\\d+)");
                Matcher matcher = pattern.matcher(json);
                if (matcher.find()) {
                    return Integer.parseInt(matcher.group(1));
                }
            }
        } catch (Exception e) {
            System.err.println("Error syncing Codeforces: " + e.getMessage());
        }
        return -1;
    }

    public int syncCodeChef(String handle) {
        try {
            String url = "https://www.codechef.com/users/" + handle;
            HttpHeaders headers = new HttpHeaders();
            headers.set("User-Agent", "Mozilla/5.0");
            HttpEntity<String> entity = new HttpEntity<>("parameters", headers);
            
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                String html = response.getBody();
                Pattern pattern = Pattern.compile("class=\"rating-number\">(\\d+?)</div>");
                Matcher matcher = pattern.matcher(html);
                if (matcher.find()) {
                    return Integer.parseInt(matcher.group(1));
                }
            }
        } catch (Exception e) {
            System.err.println("Error syncing CodeChef: " + e.getMessage());
        }
        return -1;
    }
}
