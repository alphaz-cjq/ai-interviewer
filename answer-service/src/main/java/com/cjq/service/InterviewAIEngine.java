package com.cjq.service;

import com.cjq.pojo.DTO.ScoreResult;
import com.cjq.pojo.PO.JobPosition;
import com.cjq.pojo.PO.Resume;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import reactor.core.publisher.Flux;

import java.util.Map;
import java.util.function.Consumer;

public interface InterviewAIEngine {

    /**
     * 生成一道面试题（非流式）
     *
     * 【RAG 流程】
     *  1. 从简历向量库检索相关片段（query: "项目经验 技术栈 工作职责"）
     *  2. 从 JD 向量库检索相关片段（query: "技能要求 任职资格"）
     *  3. 拼接 Prompt 模板
     *  4. 调用 ChatClient 生成题目
     */
    String generateQuestion(Long interviewId, JobPosition job, Resume resume, int questionNum);

    Flux<String> generateQuestionStream(Long interviewId, JobPosition job, Resume resume, int questionNum);



    SseEmitter streamFlux(Flux<String> flux, Map<String, Object> doneMeta, Consumer<String> onCompleteCallback);

    /**
     * AI 评分 + 判断是否追问（非流式）
     *
     * 【返回 ScoreResult，不再返回 Map】
     *
     * 【JSON 解析容错】
     *  1. 清洗 Markdown 代码块（```json ... ```）
     *  2. 提取第一个 { 到最后一个 }（防止 AI 在 JSON 外说废话）
     *  3. ObjectMapper 解析
     *  4. 解析失败 → 返回 ScoreResult.fallback()
     */
    ScoreResult evaluateAnswer(String question, String answer);

    /**
     * 生成追问（非流式）
     */
    String generateFollowUp(String question, String answer);

    /**
     * 生成追问（流式）
     */
    Flux<String> generateFollowUpStream(String question, String answer);

}
