package io.github.galip.behavioral.observer;

// CONCRETE OBSERVER: notifies the support team
public class SupportTeamNotifier implements ReleaseListener {
    @Override
    public void onRelease(String version) {
        System.out.println("[SUPPORT] version is " + version);
    }
}
