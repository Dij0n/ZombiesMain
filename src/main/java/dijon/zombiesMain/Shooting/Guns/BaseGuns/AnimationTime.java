package dijon.zombiesMain.Shooting.Guns.BaseGuns;

public enum AnimationTime {

    COLT(2.15, 3.8, 0.5, 0.25, 0.25),
    AK19(2.25, 3.15, 1, 0.5, 0.5),
    OLYMPIA(1.95, 3.1, 0.5, 0.25, 0.25),
    RAYGUN(4.5, 4, 0.5, 0.15, 0.15),
    REVOLVER(3, 3, 1, 0.5, 0.5);

    public final double reloadTime;
    public final double inspectTime;
    public final double unholsterTime;
    public final double scopeInTime;
    public final double scopeOutTime;

    AnimationTime(double reloadTime, double inspectTime , double unholsterTime, double scopeInTime, double scopeOutTime) {
        this.reloadTime = reloadTime;
        this.inspectTime = inspectTime;
        this.unholsterTime = unholsterTime;
        this.scopeInTime = scopeInTime;
        this.scopeOutTime = scopeOutTime;
    }

    public double getInspectTime() {
        return inspectTime;
    }

    public double getReloadTime() {
        return reloadTime;
    }

    public double getUnholsterTime() {
        return unholsterTime;
    }

    public double getScopeInTime() {
        return scopeInTime;
    }

    public double getScopeOutTime() {
        return scopeOutTime;
    }
}
