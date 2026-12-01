package tracker.controllers;

import tracker.service.TrackerService;

public interface ServiceAware {
    void setService(TrackerService service);
}
