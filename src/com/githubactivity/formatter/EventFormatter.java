package com.githubactivity.formatter;

import com.githubactivity.model.Event;

public class EventFormatter {

    private EventFormatter() {};

    public static String format(Event event) {


        String eventType = event.type;
        switch (eventType) {
            case ("PushEvent"): {
                if (event.payload != null && event.payload.size != null) {
                    return "- Pushed " + event.payload.size + " commits to " + event.repo.name;
                }
                return "- Pushed commits to " + event.repo.name;
            }

            case ("WatchEvent"): {
                return "- Starred " + event.repo.name;
            }

            case ("CreateEvent"): {
                if (event.payload.ref_type != null && event.payload.size != null) {
                    if (event.payload.ref_type.equals("repository")) {
                        return "- Create " + event.payload.size + " " + event.repo.name;
                    } else if (event.payload.ref_type.equals("branch")) {
                        return "- Create " + event.payload.size + " in " + event.repo.name;
                    }
                }
                return "- Create Event" + event.repo.name;
            }

            default: return "- Unknown event " + event.repo.name;

        }

    }
}
