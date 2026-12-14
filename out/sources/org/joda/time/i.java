package org.joda.time;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes8.dex */
public class i extends IllegalArgumentException {
    private static final long serialVersionUID = 6305711765985447737L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f59719b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final h f59720f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final String f59721g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Number f59722h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final String f59723i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Number f59724j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Number f59725k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private String f59726l0;

    public i(d dVar, Number number, Number number2, Number number3) {
        super(a(dVar.L(), number, number2, number3, null));
        this.f59719b = dVar;
        this.f59720f0 = null;
        this.f59721g0 = dVar.L();
        this.f59722h0 = number;
        this.f59723i0 = null;
        this.f59724j0 = number2;
        this.f59725k0 = number3;
        this.f59726l0 = super.getMessage();
    }

    private static String a(String str, Number number, Number number2, Number number3, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("Value ");
        sb.append(number);
        sb.append(" for ");
        sb.append(str);
        sb.append(' ');
        if (number2 == null) {
            if (number3 == null) {
                sb.append("is not supported");
            } else {
                sb.append("must not be larger than ");
                sb.append(number3);
            }
        } else if (number3 == null) {
            sb.append("must not be smaller than ");
            sb.append(number2);
        } else {
            sb.append("must be in the range [");
            sb.append(number2);
            sb.append(',');
            sb.append(number3);
            sb.append(']');
        }
        if (str2 != null) {
            sb.append(": ");
            sb.append(str2);
        }
        return sb.toString();
    }

    private static String b(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Value ");
        if (str2 == null) {
            stringBuffer.append(BuildConfig.TRAVIS);
        } else {
            stringBuffer.append('\"');
            stringBuffer.append(str2);
            stringBuffer.append('\"');
        }
        stringBuffer.append(" for ");
        stringBuffer.append(str);
        stringBuffer.append(' ');
        stringBuffer.append("is not supported");
        return stringBuffer.toString();
    }

    public void c(String str) {
        if (this.f59726l0 == null) {
            this.f59726l0 = str;
            return;
        }
        if (str != null) {
            this.f59726l0 = str + ": " + this.f59726l0;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f59726l0;
    }

    public i(d dVar, Number number, String str) {
        super(a(dVar.L(), number, null, null, str));
        this.f59719b = dVar;
        this.f59720f0 = null;
        this.f59721g0 = dVar.L();
        this.f59722h0 = number;
        this.f59723i0 = null;
        this.f59724j0 = null;
        this.f59725k0 = null;
        this.f59726l0 = super.getMessage();
    }

    public i(d dVar, String str) {
        super(b(dVar.L(), str));
        this.f59719b = dVar;
        this.f59720f0 = null;
        this.f59721g0 = dVar.L();
        this.f59723i0 = str;
        this.f59722h0 = null;
        this.f59724j0 = null;
        this.f59725k0 = null;
        this.f59726l0 = super.getMessage();
    }
}
