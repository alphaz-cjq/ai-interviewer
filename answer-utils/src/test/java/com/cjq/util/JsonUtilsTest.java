package com.cjq.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonUtilsTest {
    // 用例1：正常 JSON，原样返回
    @Test
    void 正常JSON_原样返回() {
        String result = JsonUtils.cleanJsonResponse("{\"score\": 8, \"comment\": \"不错\"}");
        assertEquals("{\"score\": 8, \"comment\": \"不错\"}", result);
    }

    // 用例2：null 输入，返回空对象，不崩
    @Test
    void null输入_返回空对象() {
        assertEquals("{}", JsonUtils.cleanJsonResponse(null));
    }

    // 用例3：Markdown 代码块包裹，去掉 ```json 和 ```
    @Test
    void markdown代码块_去掉包裹标记() {
        String raw = "```json\n{\"score\": 8}\n```";
        assertEquals("{\"score\": 8}", JsonUtils.cleanJsonResponse(raw));
    }

    // 用例4：JSON 前后有废话，只提取花括号内容
    @Test
    void 前后有废话_只提取花括号() {
        String raw = "好的，评分如下：{\"score\": 8, \"comment\": \"不错\"}\n以上就是我的评价。";
        assertEquals("{\"score\": 8, \"comment\": \"不错\"}", JsonUtils.cleanJsonResponse(raw));
    }
}
