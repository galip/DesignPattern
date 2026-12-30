# Observer Pattern: Release Notifications

A small Java example of the Observer pattern. When a new version is deployed, the cache is cleared and every subscribed team is notified.

`DeploymentService` does not know who is listening. It only knows the `ReleaseListener` interface, so teams can join or leave at runtime without any change to the service.

## Roles

| Role | Type | Responsibility |
| --- | --- | --- |
| Subject | `ReleasePublisher` | Defines `subscribe`, `unsubscribe` and `notifyListeners` |
| Concrete Subject | `DeploymentService` | Owns the current version and notifies listeners when it changes |
| Observer | `ReleaseListener` | Defines `onRelease(String version)` |
| Concrete Observer | `CacheInvalidator` | Clears the cache |
| Concrete Observer | `BackendTeamNotifier` | Notifies the backend team |
| Concrete Observer | `QaTeamNotifier` | Notifies the QA team |
| Concrete Observer | `SupportTeamNotifier` | Notifies the support team |

```mermaid
classDiagram
    class ReleasePublisher {
        <<interface>>
        subscribe(ReleaseListener)
        unsubscribe(ReleaseListener)
        notifyListeners()
    }
    class ReleaseListener {
        <<interface>>
        onRelease(String version)
    }
    ReleasePublisher <|.. DeploymentService
    ReleaseListener <|.. CacheInvalidator
    ReleaseListener <|.. BackendTeamNotifier
    ReleaseListener <|.. QaTeamNotifier
    ReleaseListener <|.. SupportTeamNotifier
    DeploymentService --> "*" ReleaseListener : notifies
```

## Run

Requires Java 11 or later.

```bash
java ReleaseNotificationApp.java
```

## Output

```text
Current version: 1.1
[CACHE]  cleared.
[Backend] version is 1.1
[QA] version is 1.1
Current version: 1.2
[CACHE]  cleared.
[Backend] version is 1.2
[SUPPORT] version is 1.2
```

Between the two releases the support team subscribes and the QA team unsubscribes. That is why QA is missing from the second release and support appears only there.

## Adding a new listener

Implement `ReleaseListener` and subscribe it. `DeploymentService` stays the same.

```java
class SecurityTeamNotifier implements ReleaseListener {
    @Override
    public void onRelease(String version) {
        System.out.println("[SECURITY] version is " + version);
    }
}
```

```java
deploymentService.subscribe(new SecurityTeamNotifier());
```