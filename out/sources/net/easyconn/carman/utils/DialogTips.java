package net.easyconn.carman.utils;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class DialogTips {
    public static final int SHOW_OPERATE_WHEN_FLOAT_WINDOW = 4;
    public static final int SHOW_OPERATE_WHEN_TO_MIRROR = 8;

    @Nullable
    Runnable cancelRunnable;

    @Nullable
    Runnable denyRunnable;
    Runnable sureRunnable;
    private boolean showLandScape = false;
    private boolean showSafeDrive = false;
    private boolean showToMirror = false;
    private boolean showPostNotificationBar = false;
    private boolean showReadNotification = false;
    private int showOperateOnPhone = 0;
    private boolean isLand = false;
    private int openSource = -1;
    private boolean switchFront = true;
    private boolean isOpenApp = false;

    public int getOpenSource() {
        return this.openSource;
    }

    public int getShowOperateOnPhone() {
        return this.showOperateOnPhone;
    }

    public boolean isLand() {
        return this.isLand;
    }

    public boolean isOpenApp() {
        return this.isOpenApp;
    }

    public boolean isShowLandScape() {
        return this.showLandScape;
    }

    public boolean isShowPostNotificationBar() {
        return this.showPostNotificationBar;
    }

    public boolean isShowReadNotification() {
        return this.showReadNotification;
    }

    public boolean isShowSafeDrive() {
        return this.showSafeDrive;
    }

    public boolean isShowToMirror() {
        return this.showToMirror;
    }

    public boolean isSwitchFront() {
        return this.switchFront;
    }

    public void setCancelRunnable(@Nullable Runnable runnable) {
        this.cancelRunnable = runnable;
    }

    public void setDenyRunnable(@Nullable Runnable runnable) {
        this.denyRunnable = runnable;
    }

    public void setLand(boolean z6) {
        this.isLand = z6;
    }

    public void setOpenApp(boolean z6) {
        this.isOpenApp = z6;
    }

    public void setOpenSource(int i7) {
        this.openSource = i7;
    }

    public void setShowLandScape(boolean z6) {
        this.showLandScape = z6;
    }

    public void setShowOperateOnPhone(int i7) {
        this.showOperateOnPhone = i7;
    }

    public void setShowPostNotificationBar(boolean z6) {
        this.showPostNotificationBar = z6;
    }

    public void setShowReadNotification(boolean z6) {
        this.showReadNotification = z6;
    }

    public void setShowSafeDrive(boolean z6) {
        this.showSafeDrive = z6;
    }

    public void setShowToMirror(boolean z6) {
        this.showToMirror = z6;
    }

    public void setSureRunnable(@Nullable Runnable runnable) {
        this.sureRunnable = runnable;
    }

    public void setSwitchFront(boolean z6) {
        this.switchFront = z6;
    }

    public String toString() {
        return "DialogTips{showLandScape=" + this.showLandScape + ", showSafeDrive=" + this.showSafeDrive + ", showToMirror=" + this.showToMirror + ", showOperateOnPhone=" + this.showOperateOnPhone + ", isLand=" + this.isLand + ", openSource=" + this.openSource + '}';
    }
}
