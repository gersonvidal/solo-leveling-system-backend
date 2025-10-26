package com.gerson.solo_leveling_system.services.policies;

import org.springframework.stereotype.Component;

@Component
public class DefaultStatRulePolicy implements StatRulePolicy {

    @Override
    public int getHpPerVitalityPoint() {
        return 10;
    }

}