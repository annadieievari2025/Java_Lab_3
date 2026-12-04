
package org.example.mapper;

import org.example.Job;
import org.example.dto.request.JobRequest;
import org.example.dto.response.JobResponse;
import org.springframework.stereotype.Component;

@Component
public class JobMapper {

    public Job toEntity(JobRequest request) {
        return new Job(
                request.description(),
                request.cost()
        );
    }

    public JobResponse toResponse(Job job) {
        return new JobResponse(
                job.getId(),
                job.getDescription(),
                job.getCost(),
                job.isDone()
        );
    }
}
