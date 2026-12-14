package net.easyconn.carman.common.database.model;

/* JADX INFO: loaded from: classes7.dex */
public class Interconnect {
    private long _id;
    private long end;
    private long start;

    public long getSendEnd() {
        return this.end / 1000;
    }

    public long getSendStart() {
        return this.start / 1000;
    }

    public long get_id() {
        return this._id;
    }

    public void setEnd(long j7) {
        this.end = j7;
    }

    public void setStart(long j7) {
        this.start = j7;
    }

    public void set_id(long j7) {
        this._id = j7;
    }
}
