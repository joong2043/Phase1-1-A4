package com.grit.a4;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public class BasketballGame {

    private static final int MIN_POINTS = 1;
    private static final int MAX_POINTS = 3;

    private final Map<Team, Integer> scores = new EnumMap<>(Team.class);

    public ScoreResult score(Team team, int points) {
        Objects.requireNonNull(team, "team");
        validatePoints(points);
        scores.merge(team, points, Integer::sum);
        return new ScoreResult(team, points, scoreOf(Team.HOME), scoreOf(Team.AWAY));
    }

    public int scoreOf(Team team) {
        return scores.getOrDefault(team, 0);
    }

    private void validatePoints(int points) {
        if (points < MIN_POINTS || points > MAX_POINTS) {
            throw new IllegalArgumentException(
                    "득점은 %d~%d점만 가능합니다: %d".formatted(MIN_POINTS, MAX_POINTS, points));
        }
    }
}
