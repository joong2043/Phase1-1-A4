Feature: 팀 득점

  Scenario: 득점하면 바뀐 점수를 알린다
    Given 현재 3점인 팀이 있다
    When 팀이 2점을 득점한다
    Then 바뀐 점수 5점이 알려진다

  Scenario: 0점은 득점으로 인정하지 않는다
    Given 현재 3점인 팀이 있다
    When 팀이 0점을 득점한다
    Then 득점이 거부된다
    And 점수는 알려지지 않는다

  Scenario: 음수 점수는 득점으로 인정하지 않는다
    Given 현재 3점인 팀이 있다
    When 팀이 -1점을 득점한다
    Then 득점이 거부된다
    And 점수는 알려지지 않는다
