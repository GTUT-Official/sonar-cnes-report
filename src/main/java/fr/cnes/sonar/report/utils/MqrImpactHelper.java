/*
 * This file is part of cnesreport.
 *
 * cnesreport is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * cnesreport is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with cnesreport. If not, see.
 */

package fr.cnes.sonar.report.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import fr.cnes.sonar.report.model.Value;

/**
 * Map Standard Experience issue labels to MQR wording without changing counts.
 *
 * Used by: IssuesAdapter, XlsXTools, DocXTools（僅替換標籤字串）.
 */
public final class MqrImpactHelper {

    private static final String QUALITY_RELIABILITY = "RELIABILITY";
    private static final String QUALITY_SECURITY = "SECURITY";
    private static final String QUALITY_MAINTAINABILITY = "MAINTAINABILITY";
    private static final String SEVERITY_INFO = "INFO";
    private static final String SEVERITY_LOW = "LOW";
    private static final String SEVERITY_MEDIUM = "MEDIUM";
    private static final String SEVERITY_HIGH = "HIGH";
    private static final String SEVERITY_BLOCKER = "BLOCKER";

    private MqrImpactHelper() {
    }

    /**
     * Map Standard Experience issue type to MQR software quality label.
     *
     * @param type BUG / VULNERABILITY / CODE_SMELL（或已是 MQR 字串）
     * @return MQR software quality
     */
    public static String mapTypeToSoftwareQuality(final String type) {
        if (type == null || type.isEmpty()) {
            return type;
        }
        switch (type.toUpperCase(Locale.ROOT)) {
            case "BUG":
            case QUALITY_RELIABILITY:
                return QUALITY_RELIABILITY;
            case "VULNERABILITY":
            case QUALITY_SECURITY:
                return QUALITY_SECURITY;
            case "CODE_SMELL":
            case QUALITY_MAINTAINABILITY:
                return QUALITY_MAINTAINABILITY;
            default:
                return type;
        }
    }

    /**
     * Map Standard Experience severity to MQR severity label.
     *
     * @param severity BLOCKER / CRITICAL / MAJOR / MINOR / INFO（或已是 MQR 字串）
     * @return MQR severity
     */
    public static String mapSeverityToMqr(final String severity) {
        if (severity == null || severity.isEmpty()) {
            return severity;
        }
        switch (severity.toUpperCase(Locale.ROOT)) {
            case SEVERITY_BLOCKER:
                return SEVERITY_BLOCKER;
            case "CRITICAL":
            case SEVERITY_HIGH:
                return SEVERITY_HIGH;
            case "MAJOR":
            case SEVERITY_MEDIUM:
                return SEVERITY_MEDIUM;
            case "MINOR":
            case SEVERITY_LOW:
                return SEVERITY_LOW;
            case SEVERITY_INFO:
                return SEVERITY_INFO;
            default:
                return severity;
        }
    }

    /**
     * Copy facet values with MQR labels; counts stay unchanged.
     *
     * @param values facet values from SonarQube（type 或 severity）
     * @param severityFacet true 時對 severity 對照；false 時對 type 對照
     * @return new list with mapped labels
     */
    public static List<Value> mapFacetValues(final List<Value> values, final boolean severityFacet) {
        final List<Value> mapped = new ArrayList<>();
        if (values == null) {
            return mapped;
        }
        for (Value value : values) {
            final String label = severityFacet
                    ? mapSeverityToMqr(value.getVal())
                    : mapTypeToSoftwareQuality(value.getVal());
            mapped.add(new Value(label, value.getCount()));
        }
        return mapped;
    }
}
