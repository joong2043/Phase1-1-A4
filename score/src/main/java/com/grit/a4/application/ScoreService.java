package com.grit.a4.application;

import com.grit.a4.application.port.out.ScorePublisher;
import com.grit.a4.application.port.out.TeamRepository;
import com.grit.a4.domain.Team;

public class ScoreService {

	private final TeamRepository teamRepository;
	private final ScorePublisher scorePublisher;

	public ScoreService(TeamRepository teamRepository, ScorePublisher scorePublisher) {
		this.teamRepository = teamRepository;
		this.scorePublisher = scorePublisher;
	}

	public void score(long teamId, int points) {
		Team team = teamRepository.findById(teamId);
		team.addScore(points);
		scorePublisher.publish(teamId, team.getScore());
	}
}
