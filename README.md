# Phase1 TASK A4 - 인수 테스트와 BDD

팀 득점 규칙을 Gherkin 시나리오로 적고, Cucumber-JVM으로 실행한다.

| 모듈 | 내용 |
|---|---|
| `score` | 팀 득점 인수 테스트. A-3에서 TDD로 만든 도메인 코드를 검증한다 |
| `score-by-ai` | 구현을 AI에게 맡기고 인수 테스트로 판정한 실험 |

## 파일 위치

| 제출 항목 | 위치 |
|---|---|
| Gherkin 시나리오 | [`score.feature`](score/src/test/resources/features/score.feature) |
| Step Definition | [`ScoreSteps.java`](score/src/test/java/com/grit/a4/acceptance/ScoreSteps.java) |
| 실행 통과 로그 | [`docs/test-log.txt`](docs/test-log.txt) |
| AI가 작성한 구현 | [`BasketballGame.java`](score-by-ai/src/main/java/com/grit/a4/BasketballGame.java) |

## 시나리오

- 득점하면 바뀐 점수를 알린다 (정상)
- 0점은 득점으로 인정하지 않는다 (실패)
- 음수 점수는 득점으로 인정하지 않는다 (실패, `score-by-ai`에만 있음)

DB와 알림은 테스트용 객체(`InMemoryTeamRepository`, `RecordingScorePublisher`)로 대신하고, 점수 계산은 실제 코드로 확인한다.

## AI 구현을 판정한 결과

- 시나리오 3개를 모두 통과했다.
- 득점 검증을 일부러 지우면 0점, 음수 시나리오가 실패한다. 통과가 우연이 아니라는 뜻이다.
- AI는 시나리오에 없는 규칙(한 번에 최대 3점, 홈팀/원정팀 구분, 알림 문구)도 만들었다. 인수 테스트는 적어 둔 규칙만 판정하므로 이런 추가는 걸러내지 못한다.
- `score-by-ai`의 Step Definition도 AI가 작성했다.

## 실행

```bash
./gradlew test
```

Java 25를 쓴다. 없으면 Gradle이 자동으로 내려받는다. HTML 리포트는 `<모듈>/build/reports/cucumber.html`에 생긴다.
