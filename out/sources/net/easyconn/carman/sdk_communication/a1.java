package net.easyconn.carman.sdk_communication;

/* JADX INFO: loaded from: classes8.dex */
public enum a1 {
    OK(0),
    TimeOut(-1),
    ReadHeadError(-2),
    MagicError(-3),
    ReadDataError(-4),
    LengthError(-5),
    NullReference(-6);

    int mVal;

    a1(int i7) {
        this.mVal = i7;
    }
}
