package com.back;

import lombok.Getter;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;


public class Rq {
    @Getter
    String cmd;
    Map<String,String> params;

    public Rq(String input){
        String[] cmdBits = input.split("\\?",2);

        cmd = cmdBits[0];
        String queryString = cmdBits.length > 1 ? cmdBits[1].trim() : "";
        params = Arrays.stream(queryString.split("&"))
                .filter(part->!part.isEmpty())
                .map(part -> part.split("="))
                .collect(Collectors.toMap(
                        bits->bits[0].trim(),
                        bits->bits[1].trim()
                ));
    }
    public int getParamAsInt(String key) {
        return Integer.parseInt(params.getOrDefault(key,"-1"));
    }
    public String getParam(String key){
        return params.getOrDefault(key,"");
    }

}
