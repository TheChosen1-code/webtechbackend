package com.piyush.codolio.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String username;
    private String password;
    private String college;
    private String branch;
    private int totalScore;
    private int leetcodeSolved;
    private int codechefSolved;
    private int codeforcesSolved;

    private String leetcodeHandle;
    private String codeforcesHandle;
    private String codechefHandle;

    // Default Constructor
    public User() {
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(int totalScore) {
        this.totalScore = totalScore;
    }

    public int getLeetcodeSolved() {
        return leetcodeSolved;
    }

    public void setLeetcodeSolved(int leetcodeSolved) {
        this.leetcodeSolved = leetcodeSolved;
    }

    public int getCodechefSolved() {
        return codechefSolved;
    }

    public void setCodechefSolved(int codechefSolved) {
        this.codechefSolved = codechefSolved;
    }

    public int getCodeforcesSolved() {
        return codeforcesSolved;
    }

    public void setCodeforcesSolved(int codeforcesSolved) {
        this.codeforcesSolved = codeforcesSolved;
    }

    public String getLeetcodeHandle() {
        return leetcodeHandle;
    }

    public void setLeetcodeHandle(String leetcodeHandle) {
        this.leetcodeHandle = leetcodeHandle;
    }

    public String getCodeforcesHandle() {
        return codeforcesHandle;
    }

    public void setCodeforcesHandle(String codeforcesHandle) {
        this.codeforcesHandle = codeforcesHandle;
    }

    public String getCodechefHandle() {
        return codechefHandle;
    }

    public void setCodechefHandle(String codechefHandle) {
        this.codechefHandle = codechefHandle;
    }
}