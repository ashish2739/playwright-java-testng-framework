package com.automation.utils;

import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

public class JsonDataReader {

    public static <T> List<T> read(String file, Class<T[]> type) throws Exception {
        InputStream is = JsonDataReader.class.getClassLoader().getResourceAsStream(file);
        JsonMapper mapper = JsonMapper.builder().enable(JsonReadFeature.ALLOW_JAVA_COMMENTS)
        .enable(JsonReadFeature.ALLOW_TRAILING_COMMA)
        .build();
        return Arrays.asList(mapper.readValue(is, type));
    }
}
