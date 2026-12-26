package com.cjq.service.impl;

import com.cjq.pojo.DTO.InterviewSessionKeys;
import com.cjq.pojo.DTO.ScoreResult;
import com.cjq.pojo.Enum.InterviewAction;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InterviewStateMachineImplTest {

    private final InterviewStateMachineImpl stateMachine = new InterviewStateMachineImpl();

    // 分支1：需要追问 + 未达上限 → FOLLOW_UP
    @Test
    void 需要追问时返回FOLLOW_UP() {
        Map<Object, Object> session = new HashMap<>();
        session.put(InterviewSessionKeys.CURRENT_QUESTION_NUM, 1);
        session.put(InterviewSessionKeys.FOLLOW_UP_COUNT, 0);

        ScoreResult score = ScoreResult.builder().score(0).shouldFollowUp(true).build();

        assertEquals(InterviewAction.FOLLOW_UP, stateMachine.decide(session, score, 5, 2));
    }

    // 分支2：到最后一题 → INTERVIEW_END
    @Test
    void 到最后一题时返回INTERVIEW_END() {
        Map<Object, Object> session = new HashMap<>();
        session.put(InterviewSessionKeys.CURRENT_QUESTION_NUM, 5);
        session.put(InterviewSessionKeys.FOLLOW_UP_COUNT, 0);

        ScoreResult score = ScoreResult.builder().score(0).shouldFollowUp(false).build();

        assertEquals(InterviewAction.INTERVIEW_END, stateMachine.decide(session, score, 5, 2));
    }

    // 分支3：否则 → NEXT_QUESTION
    @Test
    void 否则返回NEXT_QUESTION() {
        Map<Object, Object> session = new HashMap<>();
        session.put(InterviewSessionKeys.CURRENT_QUESTION_NUM, 3);
        session.put(InterviewSessionKeys.FOLLOW_UP_COUNT, 0);

        ScoreResult score = ScoreResult.builder().score(0).shouldFollowUp(false).build();

        assertEquals(InterviewAction.NEXT_QUESTION, stateMachine.decide(session, score, 5, 2));
    }
}
