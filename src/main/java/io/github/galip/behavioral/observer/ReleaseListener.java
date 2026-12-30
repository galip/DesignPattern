package io.github.galip.behavioral.observer;

// OBSERVER (interface): implemented by anyone interested in new releases
interface ReleaseListener {
    void onRelease(String version);
}
