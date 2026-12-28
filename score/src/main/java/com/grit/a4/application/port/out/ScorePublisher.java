package com.grit.a4.application.port.out;

public interface ScorePublisher {

	void publish(long teamId, int score);
}
