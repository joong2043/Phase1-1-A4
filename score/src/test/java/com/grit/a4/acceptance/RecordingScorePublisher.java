package com.grit.a4.acceptance;

import com.grit.a4.application.port.out.ScorePublisher;
import java.util.ArrayList;
import java.util.List;

/** 알림을 실제로 보내지 않고, 무엇을 알렸는지 확인할 수 있게 기록한다. */
class RecordingScorePublisher implements ScorePublisher {

	private final List<Integer> publishedScores = new ArrayList<>();

	@Override
	public void publish(long teamId, int score) {
		publishedScores.add(score);
	}

	List<Integer> publishedScores() {
		return publishedScores;
	}
}
