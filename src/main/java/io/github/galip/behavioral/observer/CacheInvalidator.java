package io.github.galip.behavioral.observer;

// CONCRETE OBSERVER: clears the cache left over from the previous version
public class CacheInvalidator implements  ReleaseListener {

    @Override
    public void onRelease(String version) {
        System.out.println("[CACHE]  cleared for the " + version + " version");
    }
}
