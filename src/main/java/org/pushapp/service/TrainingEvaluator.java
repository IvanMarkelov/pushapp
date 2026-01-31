package org.pushapp.service;

import org.pushapp.model.TrainingResult;
import org.pushapp.model.TrainingSession;

public interface TrainingEvaluator {
    TrainingResult evaluateTraining(TrainingSession trainingSession);
}
