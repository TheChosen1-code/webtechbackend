package com.piyush.codolio.controller;

import com.piyush.codolio.model.User;
import com.piyush.codolio.repository.UserRepository;
import com.piyush.codolio.service.PlatformSyncService;
import com.piyush.codolio.dto.SyncRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PlatformSyncService platformSyncService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user) {
        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username is required");
        }
        
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username already exists");
        }
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginReq) {
        if (loginReq.getUsername() == null || loginReq.getPassword() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username and password are required");
        }

        Optional<User> userOpt = userRepository.findByUsername(loginReq.getUsername());
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // In a real application, passwords should be hashed and compared using a PasswordEncoder
            if (user.getPassword().equals(loginReq.getPassword())) {
                return ResponseEntity.ok(user);
            }
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
    }

    @GetMapping("/leaderboard/{college}")
    public ResponseEntity<List<User>> getLeaderboardByCollege(@PathVariable String college) {
        List<User> users = userRepository.findByCollegeOrderByTotalScoreDesc(college);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/test")
    public String test() {
        return "Backend working";
    }

    // --- BONUS FEATURES ---

    @GetMapping("/leaderboard")
    public ResponseEntity<List<User>> getGlobalLeaderboard() {
        List<User> users = userRepository.findAllByOrderByTotalScoreDesc();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/user/{username}")
    public ResponseEntity<?> getUserProfile(@PathVariable String username) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent()) {
            return ResponseEntity.ok(userOpt.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }

    @DeleteMapping("/user/{username}")
    public ResponseEntity<?> deleteUser(@PathVariable String username) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent()) {
            userRepository.delete(userOpt.get());
            // Return JSON-like response so frontend parsing succeeds
            return ResponseEntity.ok("{\"message\": \"Deleted successfully\"}");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }

    @PostMapping("/user/{username}/sync")
    public ResponseEntity<?> syncUserPlatform(@PathVariable String username, @RequestBody SyncRequest syncReq) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        User user = userOpt.get();
        String platform = syncReq.getPlatform();
        String handle = syncReq.getHandle();

        if (platform == null || handle == null || handle.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Platform and handle are required");
        }

        int score = 0;
        platform = platform.toLowerCase();

        if ("leetcode".equals(platform)) {
            score = platformSyncService.syncLeetCode(handle);
            if (score == -1) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid handle or user not found on LeetCode");
            user.setLeetcodeHandle(handle);
            user.setLeetcodeSolved(score);
        } else if ("codeforces".equals(platform)) {
            score = platformSyncService.syncCodeforces(handle);
            if (score == -1) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid handle or user not found on Codeforces");
            user.setCodeforcesHandle(handle);
            user.setCodeforcesSolved(score);
        } else if ("codechef".equals(platform)) {
            score = platformSyncService.syncCodeChef(handle);
            if (score == -1) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid handle or user not found on CodeChef");
            user.setCodechefHandle(handle);
            user.setCodechefSolved(score);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid platform. Use 'leetcode', 'codeforces', or 'codechef'.");
        }

        user.setTotalScore(user.getLeetcodeSolved() + user.getCodeforcesSolved() + user.getCodechefSolved());
        userRepository.save(user);

        return ResponseEntity.ok(user);
    }
}