package org.chromium.net.impl;

import android.content.Context;
import android.util.Base64;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.IDN;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public abstract class CronetEngineBuilderImpl extends e6.h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pattern f59277o = Pattern.compile("^[0-9\\.]*$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f59278a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f59281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f59282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f59283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f59284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f59285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f59286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f59287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f59288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f59289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f59290m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f59279b = new LinkedList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f59280c = new LinkedList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f59291n = 20;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HttpCacheSetting {
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f59292a;

        static {
            int[] iArr = new int[b.values().length];
            f59292a = iArr;
            try {
                iArr[b.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59292a[b.DISK_NO_HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59292a[b.DISK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59292a[b.MEMORY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    enum b {
        DISABLED(0, false),
        DISK(1, true),
        DISK_NO_HTTP(1, false),
        MEMORY(2, true);

        private final boolean mContentCacheEnabled;
        private final int mType;

        b(int i7, boolean z6) {
            this.mContentCacheEnabled = z6;
            this.mType = i7;
        }

        static b g(int i7) {
            if (i7 == 0) {
                return DISABLED;
            }
            if (i7 == 1) {
                return MEMORY;
            }
            if (i7 == 2) {
                return DISK_NO_HTTP;
            }
            if (i7 == 3) {
                return DISK;
            }
            throw new IllegalArgumentException("Unknown public builder cache mode");
        }

        int k() {
            return this.mType;
        }

        int l() {
            int i7 = a.f59292a[ordinal()];
            if (i7 == 1) {
                return 0;
            }
            int i8 = 2;
            if (i7 != 2) {
                i8 = 3;
                if (i7 != 3) {
                    if (i7 == 4) {
                        return 1;
                    }
                    throw new IllegalArgumentException("Unknown internal builder cache mode");
                }
            }
            return i8;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f59293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final byte[][] f59294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f59295c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Date f59296d;

        c(String str, byte[][] bArr, boolean z6, Date date) {
            this.f59293a = str;
            this.f59294b = bArr;
            this.f59295c = z6;
            this.f59296d = date;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f59297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f59298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f59299c;

        d(String str, int i7, int i8) {
            this.f59297a = str;
            this.f59298b = i7;
            this.f59299c = i8;
        }
    }

    public CronetEngineBuilderImpl(Context context) {
        this.f59278a = context.getApplicationContext();
        t(true);
        p(true);
        o(false);
        q(0, 0L);
        r(false);
        s(true);
    }

    private static String J(String str) {
        if (f59277o.matcher(str).matches()) {
            throw new IllegalArgumentException("Hostname " + str + " is illegal. A hostname should not consist of digits and/or dots only.");
        }
        if (str.length() > 255) {
            throw new IllegalArgumentException("Hostname " + str + " is too long. The name of the host does not comply with RFC 1122 and RFC 1123.");
        }
        try {
            return IDN.toASCII(str, 2);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Hostname " + str + " is illegal. The name of the host does not comply with RFC 1122 and RFC 1123.");
        }
    }

    int A() {
        return this.f59287j.l();
    }

    boolean B() {
        return this.f59281d;
    }

    boolean C() {
        return this.f59284g;
    }

    public CronetEngineBuilderImpl D(String str) {
        this.f59289l = str;
        return this;
    }

    public CronetEngineBuilderImpl E(String str) {
        if (!new File(str).isDirectory()) {
            throw new IllegalArgumentException("Storage path must be set to existing directory");
        }
        this.f59283f = str;
        return this;
    }

    public CronetEngineBuilderImpl F(int i7) {
        if (i7 > 19 || i7 < -20) {
            throw new IllegalArgumentException("Thread priority invalid");
        }
        this.f59291n = i7;
        return this;
    }

    public CronetEngineBuilderImpl G(String str) {
        this.f59282e = str;
        return this;
    }

    String H() {
        return this.f59283f;
    }

    int I(int i7) {
        int i8 = this.f59291n;
        return i8 == 20 ? i7 : i8;
    }

    public CronetEngineBuilderImpl l(String str, Set set, boolean z6, Date date) {
        if (str == null) {
            throw new NullPointerException("The hostname cannot be null");
        }
        if (set == null) {
            throw new NullPointerException("The set of SHA256 pins cannot be null");
        }
        if (date == null) {
            throw new NullPointerException("The pin expiration date cannot be null");
        }
        String strJ = J(str);
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            if (bArr == null || bArr.length != 32) {
                throw new IllegalArgumentException("Public key pin is invalid");
            }
            map.put(Base64.encodeToString(bArr, 0), bArr);
        }
        this.f59280c.add(new c(strJ, (byte[][]) map.values().toArray(new byte[map.size()][]), z6, date));
        return this;
    }

    public CronetEngineBuilderImpl m(String str, int i7, int i8) {
        if (!str.contains("/")) {
            this.f59279b.add(new d(str, i7, i8));
            return this;
        }
        throw new IllegalArgumentException("Illegal QUIC Hint Host: " + str);
    }

    boolean n() {
        return this.f59286i;
    }

    public CronetEngineBuilderImpl o(boolean z6) {
        this.f59286i = z6;
        return this;
    }

    public CronetEngineBuilderImpl p(boolean z6) {
        this.f59285h = z6;
        return this;
    }

    public CronetEngineBuilderImpl q(int i7, long j7) {
        b bVarG = b.g(i7);
        if (bVarG.k() == 1 && H() == null) {
            throw new IllegalArgumentException("Storage path must be set");
        }
        this.f59287j = bVarG;
        this.f59288k = j7;
        return this;
    }

    public CronetEngineBuilderImpl r(boolean z6) {
        this.f59290m = z6;
        return this;
    }

    public CronetEngineBuilderImpl s(boolean z6) {
        this.f59281d = z6;
        return this;
    }

    public CronetEngineBuilderImpl t(boolean z6) {
        this.f59284g = z6;
        return this;
    }

    public String u() {
        return this.f59289l;
    }

    Context v() {
        return this.f59278a;
    }

    public String w() {
        return r.b(this.f59278a);
    }

    String x() {
        return this.f59282e;
    }

    boolean y() {
        return this.f59285h;
    }

    boolean z() {
        return this.f59290m;
    }
}
