package io.github.galip.behavioral.observer;

// SUBJECT (interface): adds, removes and notifies listeners
interface ReleasePublisher {
    void subscribe(ReleaseListener listener);
    void unsubscribe(ReleaseListener listener);
    void notifyListeners();
}
