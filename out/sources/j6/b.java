package j6;

import com.google.api.client.http.HttpMethods;

/* JADX INFO: loaded from: classes8.dex */
public enum b {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, HttpMethods.TRACE);

    private int levelInt;
    private String levelStr;

    b(int i7, String str) {
        this.levelInt = i7;
        this.levelStr = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.levelStr;
    }
}
