package java.nio.file;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class FileSystemException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f48589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f48590b;

    public FileSystemException(String str) {
        super((String) null);
        this.f48589a = str;
        this.f48590b = null;
    }

    public FileSystemException(String str, String str2, String str3) {
        super(str3);
        this.f48589a = str;
        this.f48590b = str2;
    }

    public String getFile() {
        return this.f48589a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.f48589a == null && this.f48590b == null) {
            return getReason();
        }
        StringBuilder sb = new StringBuilder();
        if (this.f48589a != null) {
            sb.append(this.f48589a);
        }
        if (this.f48590b != null) {
            sb.append(" -> ");
            sb.append(this.f48590b);
        }
        if (getReason() != null) {
            sb.append(": ");
            sb.append(getReason());
        }
        return sb.toString();
    }

    public String getOtherFile() {
        return this.f48590b;
    }

    public String getReason() {
        return super.getMessage();
    }
}
