package net.easyconn.carman.common.entity;

/* JADX INFO: loaded from: classes7.dex */
public class AutoApp {
    private String appName;
    private String appPackage;

    public AutoApp() {
    }

    public boolean equals(Object obj) {
        return obj instanceof AutoApp ? this.appPackage.equalsIgnoreCase(((AutoApp) obj).getAppPackage()) : super.equals(obj);
    }

    public String getAppName() {
        return this.appName;
    }

    public String getAppPackage() {
        return this.appPackage;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppPackage(String str) {
        this.appPackage = str;
    }

    public AutoApp(String str, String str2) {
        this.appName = str;
        this.appPackage = str2;
    }
}
