package com.grit.a4.application.port.out;

import com.grit.a4.domain.Team;

public interface TeamRepository {

	Team findById(long teamId);
}
