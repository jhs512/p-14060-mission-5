package com.back.domain.wiseSaying.repository;

import com.back.domain.Page;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.standard.util.FileUtil;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class WiseSayingMemoryRepository implements WiseSayingRepository {
    private final List<WiseSaying> wiseSayings = new ArrayList<>();
    private int lastId = 0;

    @Override
    public void create(WiseSaying w) {
        w.setId(++lastId);
        wiseSayings.add(w);

    }

    @Override
    public List<WiseSaying> findAll(Page page) {
        return wiseSayings
                .stream()
                .sorted(Comparator.comparing(WiseSaying::getId).reversed())
                .skip((long) (page.getPageNo() - 1) *page.getPageSize())
                .limit(page.getPageSize())
                .toList();
    }
    @Override
    public List<WiseSaying> findAll() {
        return wiseSayings
                .stream()
                .sorted(Comparator.comparing(WiseSaying::getId).reversed())
                .toList();
    }

    @Override
    public WiseSaying findWiseSayingById(int id) {
        return wiseSayings
                .stream()
                .filter(w->w.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void delete(WiseSaying w) {
        wiseSayings.removeIf(wiseSaying->wiseSaying.equals(w));
    }


    @Override
    public List<WiseSaying> findKeywordList(String keywordType, String keyword, Page page) {
        return wiseSayings
                .stream()
                .filter(w->{
                    if (keywordType.equals("content")) {
                        return w.getContent().contains(keyword);
                    }else if (keywordType.equals("author")) {
                        return w.getAuthor().contains(keyword);
                    }else{
                        return false;
                    }
                })
                .sorted(Comparator.comparing(WiseSaying::getId).reversed())
                .skip((long) (page.getPageNo() - 1) *page.getPageSize())
                .limit(page.getPageSize())
                .toList();
    }

    @Override
    public void update(WiseSaying w,String new_content,String new_author) {
        WiseSaying r = findWiseSayingById(w.getId());
        r.setContent(new_content);
        r.setAuthor(new_author);
    }

}
