package io.github.galip.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

class DeploymentService implements ReleasePublisher {
    private final List<ReleaseListener> listeners = new ArrayList<>();
    private String currentVersion = "1.0";

    @Override
    public void subscribe(ReleaseListener listener) {
        listeners.add(listener);
    }

    @Override
    public void unsubscribe(ReleaseListener listener) {
        listeners.remove(listener);
    }

    @Override
    public void notifyListeners() {
        for(var listener : listeners) {
            listener.onRelease(currentVersion);
        }
    }

    public void update(String newVersion) {
        currentVersion = newVersion;
        System.out.println("Current version: " + currentVersion);
        notifyListeners();
    }

}
