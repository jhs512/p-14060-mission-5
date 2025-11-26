package com.back.standard.util;

import org.junit.jupiter.api.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class FileUtilTest {
    private static final String tempPath = "temp";

    @BeforeAll
    static void setFileDir(){
        FileUtil.mkdir(tempPath);
    }

    @AfterAll
    static void rmFileDIr(){
        FileUtil.rmdir(tempPath);
    }

//    @AfterEach
//    void rmFile(){
//        FileUtil.deleteFiles(tempPath);
//    }
    @Test
    @DisplayName("mkdir")
    void t0_1 (){
        Path path = Paths.get(tempPath);
        assertThat(Files.exists(path)).isTrue();
    }
//    @Test
//    @DisplayName("rmdir")
//    void t0_2 (){
//        FileUtil.rmdir(tempPath);
//        Path path = Paths.get(tempPath);
//        assertThat(Files.notExists(path)).isTrue();
//    }

    @Test
    @DisplayName("mapToJson")
    void t1 (){
        Map<String,Object> w = new HashMap<>();
        w.put("id",1);
        w.put("content","현재를 사랑하라.");
        w.put("author","작자미상");

        String out = FileUtil.mapToJson(w);

        assertThat(out).contains(
                """
                {
                    "id" : 1,
                    "content" : "현재를 사랑하라.",
                    "author" : "작자미상"
                }
                """.stripIndent().trim());

    }

    @Test
    @DisplayName("jsonToMap")
    void t2 (){
        String in = """
                {
                    "id" : 1,
                    "content" : "현재를 사랑하라.",
                    "author" : "작자미상"
                }
                """.stripIndent().trim();
        Map<String,Object> out = FileUtil.jsonToMap(in);

        assertThat(out).containsEntry("id",1)
                .containsEntry("content","현재를 사랑하라.")
                .containsEntry("author","작자미상");
    }

    @Test
    @DisplayName("파일생성")
    void t3 (){
        String path = tempPath + "/test.txt";
        FileUtil.write(path,"");
        assertThat(FileUtil.exist(path)).isTrue();
    }

    @Test
    @DisplayName("파일삭제")
    void t4 (){
        String path = tempPath + "/test.txt";
        FileUtil.delete(path);
        assertThat(FileUtil.notExist(path)).isTrue();
    }

    @Test
    @DisplayName("파일생성2")
    void t5 (){
        String path = tempPath + "/test.txt";
        Map<String,Object> w = new HashMap<>();
        w.put("id",1);
        w.put("content","현재를 사랑하라.");
        w.put("author","작자미상");

        String in = FileUtil.mapToJson(w);
        FileUtil.write(path,in);

        assertThat(FileUtil.exist(path)).isTrue();

        String out = FileUtil.read(path);
        assertThat(out).contains("""
                {
                    "id" : 1,
                    "content" : "현재를 사랑하라.",
                    "author" : "작자미상"
                }
                """.stripIndent().trim());
    }

    @Test
    @DisplayName("getLastId")
    void t6 (){
        String idPath = tempPath+"/lastId.txt";
        FileUtil.write(idPath,"0");

        int lastId = FileUtil.getLastId(idPath);
        assertThat(lastId).isEqualTo(0);
    }

}