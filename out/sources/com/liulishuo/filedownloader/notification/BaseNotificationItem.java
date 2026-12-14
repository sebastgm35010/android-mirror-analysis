package com.liulishuo.filedownloader.notification;

import android.app.NotificationManager;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.mapbox.api.directions.v5.models.StepManeuver;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseNotificationItem {
    private String desc;
    private int id;
    private NotificationManager manager;
    private int sofar;
    private String title;
    private int total;
    private int status = 0;
    private int lastStatus = 0;

    public BaseNotificationItem(int i7, String str, String str2) {
        this.id = i7;
        this.title = str;
        this.desc = str2;
    }

    public void cancel() {
        getManager().cancel(this.id);
    }

    public String getDesc() {
        return this.desc;
    }

    public int getId() {
        return this.id;
    }

    public int getLastStatus() {
        return this.lastStatus;
    }

    protected NotificationManager getManager() {
        if (this.manager == null) {
            this.manager = (NotificationManager) FileDownloadHelper.getAppContext().getSystemService(StepManeuver.NOTIFICATION);
        }
        return this.manager;
    }

    public int getSofar() {
        return this.sofar;
    }

    public int getStatus() {
        int i7 = this.status;
        this.lastStatus = i7;
        return i7;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTotal() {
        return this.total;
    }

    public boolean isChanged() {
        return this.lastStatus != this.status;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setId(int i7) {
        this.id = i7;
    }

    public void setSofar(int i7) {
        this.sofar = i7;
    }

    public void setStatus(int i7) {
        this.status = i7;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTotal(int i7) {
        this.total = i7;
    }

    public void show(boolean z6) {
        show(isChanged(), getStatus(), z6);
    }

    public abstract void show(boolean z6, int i7, boolean z7);

    public void update(int i7, int i8) {
        this.sofar = i7;
        this.total = i8;
        show(true);
    }

    public void updateStatus(int i7) {
        this.status = i7;
    }
}
