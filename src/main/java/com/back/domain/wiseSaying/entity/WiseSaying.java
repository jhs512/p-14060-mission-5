package com.back.domain.wiseSaying.entity;

import lombok.*;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class WiseSaying {
    private int id;
    private String content;
    private String author;

    public WiseSaying(int id, String content, String author) {
        this.id = id;
        this.content = content;
        this.author = author;
    }

    public WiseSaying(String content, String author) {
        this.content = content;
        this.author = author;
    }

    public WiseSaying(Map<String, Object> map) {
        this.id = (int) map.get("id");
        this.content = String.valueOf(map.get("content"));
        this.author = String.valueOf(map.get("author"));
    }


    public Map<String, Object> toMap() {
        Map<String, Object> w = new HashMap<>();
        w.put("id", id);
        w.put("author", author);
        w.put("content", content);
        return w;
    }
}
