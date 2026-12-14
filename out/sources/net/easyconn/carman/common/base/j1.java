package net.easyconn.carman.common.base;

import android.media.MediaFormat;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Locale;
import net.easyconn.carman.utils.ByteUtils;

/* JADX INFO: loaded from: classes7.dex */
public class j1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f54288d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f54290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f54291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f54292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f54293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f54294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f54295k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MediaFormat f54296l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f54297m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f54298n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f54299o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f54300p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f54301q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f54302r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f54303s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f54304t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f54305u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f54306v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f54307w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f54309y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final StringBuilder f54284z = new StringBuilder();
    private static final StringBuilder A = new StringBuilder();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54285a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f54286b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54289e = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f54308x = true;

    public void a() {
        f54284z.setLength(0);
        A.setLength(0);
        this.f54285a = 0;
        this.f54287c = 0;
        this.f54288d = null;
        this.f54289e = -1;
        this.f54290f = null;
        this.f54291g = null;
        this.f54292h = 0L;
        this.f54293i = -1;
        this.f54294j = 0L;
        this.f54295k = 0L;
        this.f54296l = null;
        this.f54297m = null;
        this.f54299o = 0L;
        this.f54300p = 0L;
        this.f54302r = -1L;
        this.f54303s = 0L;
        this.f54304t = 0L;
        this.f54301q = 0L;
        this.f54305u = 0L;
        this.f54306v = 0L;
        this.f54307w = 0L;
        this.f54308x = true;
        this.f54309y = 0;
    }

    public String b() {
        StringBuilder sb = A;
        sb.setLength(0);
        sb.append(this.f54286b);
        sb.append(",");
        sb.append(this.f54285a);
        sb.append(",");
        sb.append(this.f54299o);
        sb.append(",");
        sb.append(this.f54292h);
        sb.append(",");
        sb.append(this.f54295k);
        sb.append(",");
        sb.append(this.f54304t);
        sb.append(",");
        sb.append(this.f54306v);
        sb.append(",");
        sb.append(this.f54307w);
        sb.append(",");
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = f54284z;
        sb.setLength(0);
        sb.append("rec ");
        String str = this.f54288d;
        if (str != null && str.length() > 0) {
            sb.append(this.f54288d);
        }
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb.append(this.f54286b);
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        byte[] bArr = this.f54290f;
        if (bArr != null && bArr.length > 0) {
            sb.append("[");
            sb.append(ByteUtils.join(",", this.f54290f));
            sb.append("]");
        }
        byte[] bArr2 = this.f54291g;
        if (bArr2 != null && bArr2.length >= 3) {
            sb.append(" [");
            sb.append((int) this.f54291g[0]);
            sb.append(",");
            sb.append((int) this.f54291g[1]);
            sb.append(",");
            sb.append((int) this.f54291g[2]);
            sb.append("]");
        }
        sb.append(" receiveCost:");
        sb.append(String.format(Locale.getDefault(), "%4d", Long.valueOf(this.f54292h)));
        if (this.f54289e == 3) {
            sb.append(" dqIdx:");
            sb.append(this.f54293i);
            sb.append(" dequeueCost:");
            sb.append(String.format(Locale.getDefault(), "%4d", Long.valueOf(this.f54294j)));
            if (this.f54296l != null) {
                sb.append(" mediaFormat:");
                sb.append(this.f54296l);
            }
            String str2 = this.f54297m;
            if (str2 != null && str2.length() > 0) {
                sb.append(" spspps:");
                sb.append(this.f54297m);
            }
            sb.append(" frameType:");
            sb.append(this.f54298n);
            sb.append(" write:");
            sb.append(String.format(Locale.getDefault(), "%8d", Long.valueOf(this.f54299o)));
            sb.append(" writeCost:");
            sb.append(String.format(Locale.getDefault(), "%4d", Long.valueOf(this.f54300p)));
            sb.append(" qIdx:");
            sb.append(this.f54302r);
            sb.append(" cache:");
            sb.append(this.f54301q);
            sb.append(" queueCost:");
            sb.append(String.format(Locale.getDefault(), "%4d", Long.valueOf(this.f54303s)));
        } else {
            sb.append(" encodeCost:");
            sb.append(String.format(Locale.getDefault(), "%4d", Long.valueOf(this.f54295k)));
            sb.append(" write:");
            sb.append(String.format(Locale.getDefault(), "%8d", Long.valueOf(this.f54299o)));
            sb.append(" writeCost:");
            sb.append(String.format(Locale.getDefault(), "%4d", Long.valueOf(this.f54300p)));
        }
        sb.append(" waitCost:");
        sb.append(String.format(Locale.getDefault(), "%4d", Long.valueOf(this.f54304t)));
        sb.append(" sleepTime:");
        sb.append(String.format(Locale.getDefault(), "%4d", Long.valueOf(this.f54305u)));
        sb.append(" frameCost:");
        sb.append(String.format(Locale.getDefault(), "%4d", Long.valueOf(this.f54306v)));
        sb.append(" totalCost:");
        sb.append(String.format(Locale.getDefault(), "%4d", Long.valueOf(this.f54307w)));
        sb.append(" fIdx:");
        sb.append(String.format(Locale.getDefault(), "%8d", Integer.valueOf(this.f54285a)));
        if (this.f54309y > 0) {
            sb.append(" fps:");
            sb.append(this.f54309y);
        }
        return sb.toString();
    }
}
