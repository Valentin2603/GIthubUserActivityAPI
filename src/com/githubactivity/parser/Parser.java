package com.githubactivity.parser;

import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.githubactivity.model.Event;


public class Parser {
    public static ObjectMapper mapper = new ObjectMapper();

    private Parser(){};

    public static List<Event> parseRepos(String json) throws Exception{
        return mapper.readValue(
                json,
                mapper.getTypeFactory().constructCollectionType(List.class, Event.class)
        );
    }
}
