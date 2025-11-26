package com.back;

import com.back.standard.util.TestUtil;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;


public class AppTestRunner {

    public static String run(String s) {
        Scanner scanner = TestUtil.genScanner(s + "\n종료");
        ByteArrayOutputStream output = TestUtil.setOutToByteArray();

        AppContext.renew(scanner);
        new App().run();
        return output.toString();
    }
}
