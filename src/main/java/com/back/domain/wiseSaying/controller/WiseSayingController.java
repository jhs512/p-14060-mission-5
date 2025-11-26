package com.back.domain.wiseSaying.controller;

import com.back.AppContext;
import com.back.Rq;
import com.back.domain.Page;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.domain.wiseSaying.service.WiseSayingService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WiseSayingController {
    private final Scanner sc;
    private final WiseSayingService wiseSayingService;

    public  WiseSayingController () {
        sc = AppContext.scanner;
        wiseSayingService = AppContext.wiseSayingService;
    }

    public void create() {
        System.out.print("명언 :");
        String content = sc.nextLine();

        System.out.print("작가 :");
        String author = sc.nextLine();
        WiseSaying w = wiseSayingService.create(content,author);
        System.out.printf("%d번 명언이 등록되었습니다.\n",w.getId());
    }

    public void findAll(Rq rq) {
        String keywordType = rq.getParam("keywordType");
        String keyword = rq.getParam("keyword");
        //String pagesize = rq.getParam("pagesize");
        int pageNo = rq.getParamAsInt("page");
        Page page = new Page();
        if (pageNo != -1){
            page.setPageNo(pageNo);
        }

        List<WiseSaying> wiseSayings = new ArrayList<>();

        if(!keywordType.isEmpty() && !keyword.isEmpty()){
            wiseSayings = wiseSayingService.findKeywordList(keywordType,keyword,page);
            System.out.printf("검색타입 : %s\n",keywordType);
            System.out.printf("검색어 : %s\n",keyword);
        }else{
            wiseSayings = wiseSayingService.findAll(page);
        }

        System.out.println("번호 / 작가 / 명언");
        for (WiseSaying w : wiseSayings){
            System.out.printf("%s / %s / %s\n",w.getId(),w.getAuthor(),w.getContent());
        }

        int wiseSayingSize = wiseSayingService.findAll().size();
        System.out.printf("페이지 : [%s] / %s\n",
                page.getPageNo(),
                (int) Math.ceil((double) wiseSayingSize /page.getPageSize()));

    }

    public void delete(Rq rq) {
        int id = rq.getParamAsInt("id");
        boolean deleted = wiseSayingService.delete(id);
        if (!deleted){
            System.out.printf("%s번 명언은 존재하지 않습니다.\n",id);
            return;
        }
        System.out.printf("%s번 명언이 삭제되었습니다.\n",id);

    }

    public void update(Rq rq) {
        int id = rq.getParamAsInt("id");
        WiseSaying w = wiseSayingService.findById(id);
        if (w == null){
            System.out.printf("%s번 명언은 존재하지 않습니다.\n",id);
            return;
        }
        System.out.printf("명언(기존) : %s\n",w.getContent());
        System.out.print("명언 : ");
        String new_content = sc.nextLine();

        System.out.printf("작가(기존) : %s\n",w.getAuthor());
        System.out.print("작가 : ");
        String new_author = sc.nextLine();

        wiseSayingService.update(w,new_content,new_author);

    }
}
