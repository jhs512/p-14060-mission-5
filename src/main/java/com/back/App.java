package com.back;

import com.back.domain.system.controller.SystemController;
import com.back.domain.wiseSaying.controller.WiseSayingController;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.domain.wiseSaying.service.WiseSayingService;

import java.util.Scanner;

public class App {
    public void run() {
        Scanner sc = AppContext.scanner;
        SystemController systemController = AppContext.systemController;
        WiseSayingController wiseSayingController = AppContext.wiseSayingController;


        System.out.println("== 명언 앱 ==");
        while(true){
            System.out.print("명령) ");
            String cmd = sc.nextLine().trim();
            Rq rq= new Rq(cmd);
            switch (rq.getCmd()){
                case "등록"->wiseSayingController.create();
                case "목록"->wiseSayingController.findAll(rq);
                case "삭제"->wiseSayingController.delete(rq);
                case "수정"->wiseSayingController.update(rq);
                case "종료"->{
                    systemController.run();
                    return;
                }
            }
        }







    }
}
