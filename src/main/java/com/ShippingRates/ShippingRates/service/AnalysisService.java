package com.ShippingRates.ShippingRates.service;

import org.springframework.stereotype.Service;

@Service
public class AnalysisService {

    public String getAdvice(int days, int freeDays) {

        if (days <= freeDays) {
            return "Gratuit";
        } else if (days <= freeDays + 3) {
            return "Coût faible";
        } else {
            return "⚠️ Coût élevé";
        }
    }
}
