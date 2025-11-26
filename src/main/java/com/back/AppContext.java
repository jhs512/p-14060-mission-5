package com.back;

import com.back.domain.system.controller.SystemController;
import com.back.domain.wiseSaying.controller.WiseSayingController;
import com.back.domain.wiseSaying.repository.WiseSayingDbRepository;
import com.back.domain.wiseSaying.repository.WiseSayingFileRepository;
import com.back.domain.wiseSaying.repository.WiseSayingRepository;
import com.back.domain.wiseSaying.service.WiseSayingService;

import java.util.Scanner;

public class AppContext {
    public static Scanner scanner;
    public static WiseSayingController wiseSayingController;
    public static WiseSayingService wiseSayingService;
    public static SystemController systemController;
    public static WiseSayingRepository wiseSayingRepository;

    public static void renew(){
        renew(new Scanner(System.in));

    }
    public static void renew(Scanner sc){
        scanner = sc;
        wiseSayingRepository = new WiseSayingDbRepository();
        wiseSayingService = new WiseSayingService();
        wiseSayingController = new WiseSayingController();
        systemController = new SystemController();
    }



}
