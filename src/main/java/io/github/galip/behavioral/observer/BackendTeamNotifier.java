package io.github.galip.behavioral.observer;

// CONCRETE OBSERVER: notifies the backend team
public class BackendTeamNotifier implements ReleaseListener {

    @Override
    public void onRelease(String version) {
        System.out.println("[Backend] version is " + version);
    }
}
