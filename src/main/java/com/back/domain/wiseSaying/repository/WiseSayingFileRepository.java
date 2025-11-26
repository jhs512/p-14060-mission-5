package com.back.domain.wiseSaying.repository;

import com.back.domain.Page;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.standard.util.FileUtil;

import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.*;

public class WiseSayingFileRepository implements  WiseSayingRepository{
    private final String dbPath = "db/wiseSaying";

    private int getLastId(){
        return FileUtil.getLastId(dbPath + "/lastId.txt");
    }

    @Override
    public void create(WiseSaying w) {
        int lastId = getLastId();
        w.setId(lastId+1);
        FileUtil.write(dbPath + "/%s.json".formatted(lastId+1)
                ,FileUtil.mapToJson(w.toMap()));
        FileUtil.write(dbPath + "/lastId.txt",String.valueOf(lastId+1));
    }

    @Override
    public List<WiseSaying> findAll(Page page) {

        return findAll()
                .stream()
                .sorted(Comparator.comparing(WiseSaying::getId).reversed())
                .skip((long) (page.getPageNo() - 1) *page.getPageSize())
                .limit(page.getPageSize())
                .toList();
    }

    @Override
    public List<WiseSaying> findAll() {
        return FileUtil.readDir(dbPath);
    }

    @Override
    public WiseSaying findWiseSayingById(int id) {
        if (!FileUtil.exist(dbPath + "/%s.json".formatted(id))) return null;
        String s = FileUtil.read(dbPath + "/%s.json".formatted(id));
        Map<String,Object> map = FileUtil.jsonToMap(s);
        if (map.containsKey("id") && map.containsKey("content") && map.containsKey("author")){
            return new WiseSaying(map);
        }else{
            return null;
        }
    }

    @Override
    public void delete(WiseSaying w) {
        FileUtil.delete(dbPath+"/%s.json".formatted(w.getId()));
    }

    @Override
    public List<WiseSaying> findKeywordList(String keywordType, String keyword, Page page) {
        return findAll()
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
    public void update(WiseSaying w,String new_content, String new_author) {
        WiseSaying rs = findWiseSayingById(w.getId());
        rs.setAuthor(new_author);
        rs.setContent(new_content);
        FileUtil.write(
                dbPath+"/%s.json".formatted(rs.getId()),
                FileUtil.mapToJson(rs.toMap())
                );
    }
}
