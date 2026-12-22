abstract class RobotModule {
    final String moduleId;
    RobotModule(String moduleId) { this.moduleId = moduleId; }
    void initialize() { System.out.println("Module " + moduleId + " initialized"); }
    abstract void executeOperation();
}
class NavigationModule extends RobotModule {
    NavigationModule(String id) { super(id); }
    void executeOperation() { System.out.println("Navigation module plans a route"); }
}
class ObjectDetectionModule extends RobotModule {
    ObjectDetectionModule(String id) { super(id); }
    void executeOperation() { System.out.println("Object detection module identifies objects"); }
}
class ObstacleAvoidanceModule extends RobotModule {
    ObstacleAvoidanceModule(String id) { super(id); }
    void executeOperation() { System.out.println("Obstacle avoidance module changes the path"); }
}
public class Q10RobotControl {
    public static void main(String[] args) {
        RobotModule[] modules = { new NavigationModule("NAV-1"), new ObjectDetectionModule("DET-1"), new ObstacleAvoidanceModule("OBS-1") };
        for (RobotModule module : modules) { module.initialize(); module.executeOperation(); }
    }
}
