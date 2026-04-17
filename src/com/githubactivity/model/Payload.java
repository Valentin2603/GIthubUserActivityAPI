package com.githubactivity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)

public class Payload {
    public Integer size;
    public String ref_type;
}
