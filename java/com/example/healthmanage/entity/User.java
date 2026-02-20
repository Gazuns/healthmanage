package com.example.healthmanage.entity;

public class User {
    private static String zhanghao;
    private static String mima;
    public static String getZhanghao() {
        return zhanghao;
    }
    public void setZhanghao(String zhanghao) {
        this.zhanghao = zhanghao;
    }
    public static String getMima() {
        return mima;
    }
    public void setMima(String mima) {
        this.mima = mima;
    }
    public User(String zhanghao,String mima){
        super();
        this.zhanghao = zhanghao;
        this.mima = mima;
    }
}
