package com.grit.a4.acceptance;

import com.grit.a4.application.port.out.TeamRepository;
import com.grit.a4.domain.Team;
import java.util.HashMap;
import java.util.Map;

/** DB 대신 메모리에 팀을 보관한다. */
class InMemoryTeamRepository implements TeamRepository {

	private final Map<Long, Team> teams = new HashMap<>();

	void save(long teamId, Team team) {
		teams.put(teamId, team);
	}

	@Override
	public Team findById(long teamId) {
		return teams.get(teamId);
	}
}
