package com.githubactivity;

import com.githubactivity.client.GithubClient;
import com.githubactivity.formatter.EventFormatter;
import com.githubactivity.model.Event;
import com.githubactivity.parser.Parser;

import java.util.List;

class Main {
    public static void main(String[] args) throws Exception {
        GithubClient githubClient = new GithubClient();
        List<Event> events = Parser.parseRepos(githubClient.getReposByUser("Valentin2603"));
        for (Event event : events){
            System.out.println(EventFormatter.format(event));
        }

    }
}