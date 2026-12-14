package net.easyconn.carman.thirdapp.entity;

/* JADX INFO: loaded from: classes8.dex */
public class AppChangeData {
    public static final int CHANGE_TYPE_EDIT_STATE = 1;
    public static final int CHANGE_TYPE_EDIT_STATE_NORMAL = 0;
    public static final int CHANGE_TYPE_ORITATION = 2;
    private int changeType;

    public int getChangeType() {
        return this.changeType;
    }

    public void setChangeType(int i7) {
        this.changeType = i7;
    }
}
