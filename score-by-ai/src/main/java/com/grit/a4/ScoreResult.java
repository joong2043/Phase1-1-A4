package com.grit.a4;

/** 득점 직후의 점수를 담은 스냅샷. 이후 경기가 진행되어도 값이 바뀌지 않는다. */
public record ScoreResult(Team team, int points, int homeScore, int awayScore) {

    public String message() {
        return "%s %d점 득점! 현재 점수 %d:%d"
                .formatted(team.displayName(), points, homeScore, awayScore);
    }
}
