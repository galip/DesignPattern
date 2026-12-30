package io.github.galip.behavioral.observer;

// CONCRETE OBSERVER: notifies the QA team
public class QaTeamNotifier implements  ReleaseListener {
    @Override
    public void onRelease(String version) {
        System.out.println("[QA] version is " + version);
    }
}
