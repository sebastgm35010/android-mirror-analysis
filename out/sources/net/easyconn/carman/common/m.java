package net.easyconn.carman.common;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static m f55052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SimpleDateFormat f55053d = new SimpleDateFormat("HH:mm:ss:SSS", Locale.US);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    StringBuilder f55054a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f55055b;

    public static synchronized m a() {
        try {
            if (f55052c == null) {
                f55052c = new m();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f55052c;
    }

    public void b(String str) {
        if (this.f55055b) {
            StringBuilder sb = this.f55054a;
            sb.append(f55053d.format(new Date()));
            sb.append(':');
            sb.append("PauseMusicBy");
            sb.append('-');
            sb.append(str);
            sb.append("\n");
        }
    }

    public void c(String str) {
        if (this.f55055b) {
            StringBuilder sb = this.f55054a;
            sb.append(f55053d.format(new Date()));
            sb.append(':');
            sb.append("sendAcquireBtA2DP");
            sb.append('-');
            sb.append(str);
            sb.append("\n");
        }
    }

    public void d(boolean z6, String str) {
        if (this.f55055b) {
            StringBuilder sb = this.f55054a;
            sb.append(f55053d.format(new Date()));
            sb.append(':');
            sb.append("setOriginalPlaying");
            sb.append('-');
            sb.append(z6);
            sb.append('-');
            sb.append(str);
            sb.append("\n");
        }
    }

    public void e(String str) {
        if (this.f55055b) {
            StringBuilder sb = this.f55054a;
            sb.append(f55053d.format(new Date()));
            sb.append(':');
            sb.append("ResumeMusicBy");
            sb.append('-');
            sb.append(str);
            sb.append("\n");
        }
    }
}
