package org.chromium.net.impl;

/* JADX INFO: loaded from: classes8.dex */
public class m extends e6.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f59436b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    protected final int f59437f0;

    public m(String str, int i7, int i8) {
        super(str, null);
        this.f59436b = i7;
        this.f59437f0 = i8;
    }

    @Override // e6.j
    public int f() {
        return this.f59436b;
    }

    public boolean g() {
        int i7 = this.f59436b;
        return i7 == 3 || i7 == 4 || i7 == 5 || i7 == 6 || i7 == 8;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder(super.getMessage());
        sb.append(", ErrorCode=");
        sb.append(this.f59436b);
        if (this.f59437f0 != 0) {
            sb.append(", InternalErrorCode=");
            sb.append(this.f59437f0);
        }
        sb.append(", Retryable=");
        sb.append(g());
        return sb.toString();
    }
}
