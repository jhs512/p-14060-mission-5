package com.back.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
public class Page {
    private int pageSize = 5;
    private int pageNo = 1;
    public Page(){

    }
    public Page(int pageNo){
        this.pageNo = pageNo;
    }
}
