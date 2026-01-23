package com.zpark.test;

import com.zpark.utils.MD5Utils;

public class Test {
    public static void main(String[] args){

        String str = MD5Utils.encrypt("123456");
        System.out.println(str);
    }
}
