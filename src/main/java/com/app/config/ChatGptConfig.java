package com.app.config;

public class ChatGptConfig {

    public static final String AUTHORIZATION = "Authorization";
    public static final String BEARER = "Bearer ";
    public static final String API_KEY = "";
    public static final String MODEL = "openai/gpt-oss-20b";
    public static final Integer MAX_TOKEN = 1500;
    public static final Double TEMPERATURE = 0.7;
    public static final Double TOP_P = 1.0;
    public static final String MEDIA_TYPE = "application/json; charset=UTF-8";
    public static final String URL = "http://192.168.1.131:1234/v1/chat/completions";
}
