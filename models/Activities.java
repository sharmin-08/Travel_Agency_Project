package bd.edu.seu.finalproject.models;

public class Activities {


    private int id;
    private String packageName;
    private String activities;


    public Activities() {
    }


    public Activities(int id, String packageName, String activities) {
        this.id = id;
        this.packageName = packageName;
        this.activities = activities;
    }





    public int getPackageId() {
        return id;
    }

    public void setPackageId(int packageId) {
        this.id = packageId;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getActivities() {
        return activities;
    }

    public void setActivities(String activities) {
        this.activities = activities;
    }
}
