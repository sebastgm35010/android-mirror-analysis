package net.easyconn.carman.thirdapp.entity;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class ThreadInfo {
    private long end;
    private int id;
    private long progress;
    private long start;
    private int status;
    private String url;

    public ThreadInfo() {
    }

    public long getEnd() {
        return this.end;
    }

    public int getId() {
        return this.id;
    }

    public long getProgress() {
        return this.progress;
    }

    public long getStart() {
        return this.start;
    }

    public int getStatus() {
        return this.status;
    }

    public String getUrl() {
        return this.url;
    }

    public void setEnd(long j7) {
        this.end = j7;
    }

    public void setId(int i7) {
        this.id = i7;
    }

    public void setProgress(long j7) {
        this.progress = j7;
    }

    public void setStart(long j7) {
        this.start = j7;
    }

    public void setStatus(int i7) {
        this.status = i7;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    @NonNull
    public String toString() {
        return "ThreadInfo{end=" + this.end + ", id=" + this.id + ", url='" + this.url + "', start=" + this.start + ", progress=" + this.progress + ", status=" + this.status + '}';
    }

    public ThreadInfo(int i7, String str, long j7, long j8, long j9) {
        this.id = i7;
        this.url = str;
        this.start = j7;
        this.end = j8;
        this.progress = j9;
    }
}
