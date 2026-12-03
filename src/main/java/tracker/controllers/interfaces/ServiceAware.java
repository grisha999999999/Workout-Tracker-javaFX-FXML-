package tracker.controllers.interfaces;

import tracker.service.TrackerService;

public interface ServiceAware {
    void setService(TrackerService service);
}
