package com.back.domain.wiseSaying.repository;

import com.back.domain.Page;
import com.back.domain.wiseSaying.entity.WiseSaying;

import java.util.List;

public class WiseSayingDbRepository implements WiseSayingRepository {
    @Override
    public void create(WiseSaying w) {

    }

    @Override
    public List<WiseSaying> findAll(Page page) {
        return List.of();
    }

    @Override
    public List<WiseSaying> findAll() {
        return List.of();
    }

    @Override
    public WiseSaying findWiseSayingById(int id) {
        return null;
    }

    @Override
    public void delete(WiseSaying w) {

    }

    @Override
    public List<WiseSaying> findKeywordList(String keywordType, String keyword, Page page) {
        return List.of();
    }

    @Override
    public void update(WiseSaying w, String newContent, String newAuthor) {

    }
}
