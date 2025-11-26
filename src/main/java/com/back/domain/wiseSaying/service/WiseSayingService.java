package com.back.domain.wiseSaying.service;

import com.back.AppContext;
import com.back.domain.Page;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.domain.wiseSaying.repository.WiseSayingRepository;

import java.util.List;

public class WiseSayingService {
    WiseSayingRepository wiseSayingRepository;
    public WiseSayingService () {
        wiseSayingRepository = AppContext.wiseSayingRepository;
    }
    public WiseSaying create(String content,String author) {
        WiseSaying w = new WiseSaying(content,author);
        wiseSayingRepository.create(w);
        return w;
    }

    public List<WiseSaying> findAll(Page page) {
        return wiseSayingRepository.findAll(page);
    }
    public List<WiseSaying> findAll() {
        return wiseSayingRepository.findAll();
    }

    public boolean delete(int id) {
        WiseSaying w = wiseSayingRepository.findWiseSayingById(id);
        if(w == null){
            return false;
        }
        wiseSayingRepository.delete(w);
        return true;
    }

    public WiseSaying findById(int id) {
        return wiseSayingRepository.findWiseSayingById(id);
    }

    public void update(WiseSaying w, String new_content, String new_author) {
        wiseSayingRepository.update(w,new_content,new_author);
    }

    public List<WiseSaying> findKeywordList(String keywordType, String keyword,Page page) {
        return wiseSayingRepository.findKeywordList(keywordType,keyword,page);
    }
}
