package com.template.sb.infrastructure.adapters.cache;

import java.util.Arrays;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class CacheUtilsService {
    
    private final String regex = "(\\\\d+)|([0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12})";

    public String getKey(String base, HttpServletRequest request) {

        String path = request.getRequestURI()
                .replaceFirst(request.getContextPath(), "");

        String parameters = Arrays.stream(path.split("/"))
                .filter(part -> !part.isBlank())
                .filter(part -> part.matches(this.regex))
                .collect(Collectors.joining("/"));

        String queryString = request.getQueryString();

        String queryPart = (queryString != null && !queryString.isBlank())
                ? "?" + Arrays.stream(queryString.split("&"))
                        .sorted()
                        .collect(Collectors.joining("&"))
                : "";

        return new String("cache::" + base
                + (!parameters.isBlank() ? ":" + parameters : "")
                + (!queryPart.isBlank() ? queryPart : "")).toLowerCase();
    }
}
