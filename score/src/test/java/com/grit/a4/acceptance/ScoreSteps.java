package com.grit.a4.acceptance;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import com.grit.a4.application.ScoreService;
import com.grit.a4.domain.Team;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ScoreSteps {

	private static final long TEAM_ID = 1L;

	private final InMemoryTeamRepository teamRepository = new InMemoryTeamRepository();
	private final RecordingScorePublisher scorePublisher = new RecordingScorePublisher();
	private final ScoreService scoreService = new ScoreService(teamRepository, scorePublisher);

	private Throwable thrown;

	@Given("현재 {int}점인 팀이 있다")
	public void teamWithScore(int score) {
		Team team = new Team();
		team.addScore(score);
		teamRepository.save(TEAM_ID, team);
	}

	@When("팀이 {int}점을 득점한다")
	public void teamScores(int points) {
		// 거부되는 시나리오도 Then까지 이어지도록 예외를 잡아 둔다
		thrown = catchThrowable(() -> scoreService.score(TEAM_ID, points));
	}

	@Then("바뀐 점수 {int}점이 알려진다")
	public void changedScoreIsPublished(int expectedScore) {
		assertThat(thrown).isNull();
		assertThat(scorePublisher.publishedScores()).containsExactly(expectedScore);
	}

	@Then("득점이 거부된다")
	public void scoringIsRejected() {
		assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
	}

	@Then("점수는 알려지지 않는다")
	public void scoreIsNotPublished() {
		assertThat(scorePublisher.publishedScores()).isEmpty();
	}
}
