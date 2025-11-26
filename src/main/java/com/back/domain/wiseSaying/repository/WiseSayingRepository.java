package com.back.domain.wiseSaying.repository;

import com.back.domain.Page;
import com.back.domain.wiseSaying.entity.WiseSaying;

import java.util.List;

public interface WiseSayingRepository {
    void create(WiseSaying w);

    List<WiseSaying> findAll(Page page);

    List<WiseSaying> findAll();

    WiseSaying findWiseSayingById(int id);

    void delete(WiseSaying w);

    List<WiseSaying> findKeywordList(String keywordType, String keyword, Page page);

    void update(WiseSaying w, String newContent, String newAuthor);

}
