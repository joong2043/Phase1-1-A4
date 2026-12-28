package com.grit.a4.domain;

public class Team {

	private static final int MIN_POINTS = 1;

	private int score;

	public void addScore(int points) {
		validatePoints(points);
		score += points;
	}

	public int getScore() {
		return score;
	}

	private void validatePoints(int points) {
		if (points < MIN_POINTS) {
			throw new IllegalArgumentException("득점은 0점보다 커야 합니다.");
		}
	}
}
