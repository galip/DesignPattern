package io.github.galip.behavioral.observer;

public interface ReleaseNotificationApp {
    public static void main(String[] args) {
        var deploymentService = new DeploymentService();
        var cacheInvalidator = new CacheInvalidator();
        var backendNotifier = new BackendTeamNotifier();
        var qaNotifier = new QaTeamNotifier();
        var supportNotifier = new SupportTeamNotifier();

        deploymentService.subscribe(cacheInvalidator);
        deploymentService.subscribe(backendNotifier);
        deploymentService.subscribe(qaNotifier);
        deploymentService.update("1.1");

        deploymentService.subscribe(supportNotifier);
        deploymentService.unsubscribe(qaNotifier);
        deploymentService.update("1.2");

    }
}
