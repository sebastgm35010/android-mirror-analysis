package com.liulishuo.filedownloader;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadSpeedMonitor implements IDownloadSpeed.Monitor, IDownloadSpeed.Lookup {
    private long mLastRefreshSofarBytes;
    private long mLastRefreshTime;
    private int mMinIntervalUpdateSpeed = 1000;
    private int mSpeed;
    private long mStartSofarBytes;
    private long mStartTime;
    private long mTotalBytes;

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.Monitor
    public void end(long j7) {
        if (this.mStartTime <= 0) {
            return;
        }
        long j8 = j7 - this.mStartSofarBytes;
        this.mLastRefreshTime = 0L;
        long jUptimeMillis = SystemClock.uptimeMillis() - this.mStartTime;
        if (jUptimeMillis <= 0) {
            this.mSpeed = (int) j8;
        } else {
            this.mSpeed = (int) (j8 / jUptimeMillis);
        }
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.Lookup
    public int getSpeed() {
        return this.mSpeed;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.Monitor
    public void reset() {
        this.mSpeed = 0;
        this.mLastRefreshTime = 0L;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.Lookup
    public void setMinIntervalUpdateSpeed(int i7) {
        this.mMinIntervalUpdateSpeed = i7;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.Monitor
    public void start(long j7) {
        this.mStartTime = SystemClock.uptimeMillis();
        this.mStartSofarBytes = j7;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.Monitor
    public void update(long j7) {
        if (this.mMinIntervalUpdateSpeed <= 0) {
            return;
        }
        if (this.mLastRefreshTime != 0) {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.mLastRefreshTime;
            if (jUptimeMillis < this.mMinIntervalUpdateSpeed && (this.mSpeed != 0 || jUptimeMillis <= 0)) {
                return;
            }
            int i7 = (int) ((j7 - this.mLastRefreshSofarBytes) / jUptimeMillis);
            this.mSpeed = i7;
            this.mSpeed = Math.max(0, i7);
        }
        this.mLastRefreshSofarBytes = j7;
        this.mLastRefreshTime = SystemClock.uptimeMillis();
    }
}
