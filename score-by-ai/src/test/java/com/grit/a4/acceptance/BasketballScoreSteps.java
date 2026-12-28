package com.grit.a4.acceptance;

import static org.assertj.core.api.Assertions.assertThat;

import com.grit.a4.BasketballGame;
import com.grit.a4.ScoreResult;
import com.grit.a4.Team;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BasketballScoreSteps {

    /** feature가 홈/원정을 구분하지 않으므로 한 팀으로 고정한다. */
    private static final Team TEAM = Team.HOME;

    private final BasketballGame game = new BasketballGame();
    private ScoreResult announced;
    private IllegalArgumentException rejection;

    @Given("현재 {int}점인 팀이 있다")
    public void teamWithScore(int currentScore) {
        // 초기 점수를 직접 넣는 API가 없어, 어떤 점수든 만들 수 있게 1점씩 쌓는다
        for (int i = 0; i < currentScore; i++) {
            game.score(TEAM, 1);
        }
        assertThat(game.scoreOf(TEAM)).isEqualTo(currentScore);
    }

    @When("팀이 {int}점을 득점한다")
    public void score(int points) {
        // 거부 여부는 Then에서 검증하므로 여기서는 예외를 보관만 한다
        try {
            announced = game.score(TEAM, points);
        } catch (IllegalArgumentException e) {
            rejection = e;
        }
    }

    @Then("바뀐 점수 {int}점이 알려진다")
    public void verifyAnnounced(int expectedScore) {
        assertThat(announced).isNotNull();
        assertThat(announced.homeScore()).isEqualTo(expectedScore);
    }

    @Then("득점이 거부된다")
    public void verifyRejected() {
        assertThat(rejection).isNotNull();
    }

    @Then("점수는 알려지지 않는다")
    public void verifyNotAnnounced() {
        assertThat(announced).isNull();
    }
}
