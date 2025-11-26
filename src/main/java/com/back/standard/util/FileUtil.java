package com.back.standard.util;

import com.back.domain.wiseSaying.entity.WiseSaying;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.*;

public class FileUtil {
    public static String mapToJson(Map<String, Object> w) {
        return """
                {
                    "id" : %s,
                    "content" : "%s",
                    "author" : "%s"
                }
                """.formatted(w.get("id"),w.get("content"),w.get("author")).stripIndent().trim();
    }

    public static Map<String, Object> jsonToMap(String in){
//        String in = """
//                    {
//                        "id" : 1,
//                        "content" : "현재를 사랑하라.",
//                        "author" : "작자미상"
//                    }
//                    """.stripIndent().trim();
        Map<String,Object> w = new HashMap<>();
        String trimString = in.trim();
        String[] pairs = in.trim().substring(1,in.length()-1).trim().split(",");
        for(String pair : pairs){
            String[] keyValue = pair.split(":",2);
            if(keyValue.length == 2){

                String key = keyValue[0].trim().replace("\"", ""); // 키에서 따옴표 제거
                String value = keyValue[1].trim().replace("\"", ""); // 값에서 따옴표 제거

                Object finalValue;
                String regex = "\\d+";
                if(value.matches(regex)){
                    finalValue = Integer.valueOf(value);
                }else{
                    finalValue = value;
                }

                w.put(key,finalValue);
            }
        }

        return w;
    }

    public static boolean exist(String path) {
        return Files.exists(Paths.get(path));
    }

    public static boolean notExist(String path) {
        return !Files.exists(Paths.get(path));
    }

    public static void write(String path,String content) {
        try{
            Files.writeString(Paths.get(path), content);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void delete(String path) {
        try{
            Files.delete(Paths.get(path));
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public static String read(String path) {
        String s ="";
        try{
            s = Files.readString(Paths.get(path));
        }catch (IOException e){
            throw new RuntimeException(e);
        }
        return s;
    }

    public static void mkdir(String tempPath) {
        try{
            Path path = Paths.get(tempPath);
            Files.createDirectories(path);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    //빈디렉토리 삭제
    public static void rmdir(String tempPath) {
        try{
            Path path = Paths.get(tempPath);
            deleteFiles(tempPath);
            Files.delete(path);
        } catch (IOException e) {
            return;
        }
    }

    public static void deleteFiles(String tempPath) {
        File directory = new File(tempPath);
        File[] files = directory.listFiles(); // 반환 타입: File[]

        if (files == null) {
            // 경로가 디렉토리가 아니거나 접근할 수 없을 때
            return;
        }

        for( File file : files){
            try{
                Files.delete(file.toPath());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static int getLastId(String path) {
        int rs = 0;
        if (Files.exists(Paths.get(path))){
            try{
                rs = Integer.parseInt(Files.readString(Paths.get(path)));
            }catch (IOException e){
                throw new RuntimeException(e);
            }
        }else{
            write(path,"0");
        }

        return rs;
    }

    public static List<WiseSaying> readDir(String path) {
        Path dirPath = Paths.get(path);
        File directory = dirPath.toFile();

        if (!directory.isDirectory()) {
            return List.of();
        }

        return  Arrays.stream(Objects.requireNonNull(directory.listFiles()))
                .filter(f->f.getName().endsWith(".json"))
                .map(File::getPath)
                .map(s-> new WiseSaying(FileUtil.jsonToMap(FileUtil.read(s))))
                .toList();
    }
}
