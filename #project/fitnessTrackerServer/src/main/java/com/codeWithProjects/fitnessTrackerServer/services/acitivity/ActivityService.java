package com.codeWithProjects.fitnessTrackerServer.services.acitivity;

import com.codeWithProjects.fitnessTrackerServer.dto.ActivityDTO;

public interface ActivityService {

    ActivityDTO postActivity(ActivityDTO dto);
}
