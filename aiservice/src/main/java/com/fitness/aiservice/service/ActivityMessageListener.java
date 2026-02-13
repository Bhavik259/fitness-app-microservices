package com.fitness.aiservice.service;

import com.fitness.aiservice.model.Activity;
import com.fitness.aiservice.model.Recommendation;
import com.fitness.aiservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ActivityMessageListener {

private final ActivityAiService aiService;
private final RecommendationRepository recommendationRepository;



    @RabbitListener(queues = "activity.queue")
    @RabbitListener(queues = "activity.queue")
    public void processActivity(Activity activity){

        log.info("Received activity for processing: {}", activity.getId());

        try {
            Recommendation recommendation = aiService.generateRecommendation(activity);
            log.info("FINAL STORAGE PART (before save): {}", recommendation);

            try {
                Recommendation saved = recommendationRepository.save(recommendation);
                log.info("AFTER SAVE (SUCCESS): {}", saved);
            } catch (Exception saveEx) {
                log.error("FAILED TO SAVE RECOMMENDATION: {}", saveEx.getMessage(), saveEx);
            }

        } catch (Exception ex) {
            log.error("ERROR GENERATING RECOMMENDATION: {}", ex.getMessage(), ex);
        }
    }



}
