package com.umeng.analytics.filter;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f45879b = "Ă";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MessageDigest f45881c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f45883e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45880a = "MD5";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set<Object> f45882d = new HashSet();

    public d(boolean z6, String str) {
        this.f45883e = z6;
        try {
            this.f45881c = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e7) {
            e7.printStackTrace();
        }
        if (str != null) {
            int i7 = 0;
            if (!z6) {
                String[] strArrSplit = str.split(f45879b);
                int length = strArrSplit.length;
                while (i7 < length) {
                    this.f45882d.add(strArrSplit[i7]);
                    i7++;
                }
                return;
            }
            try {
                byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
                while (i7 < bArrDecode.length / 4) {
                    int i8 = i7 * 4;
                    this.f45882d.add(Integer.valueOf(((bArrDecode[i8] & 255) << 24) + ((bArrDecode[i8 + 1] & 255) << 16) + ((bArrDecode[i8 + 2] & 255) << 8) + (bArrDecode[i8 + 3] & 255)));
                    i7++;
                }
            } catch (IllegalArgumentException e8) {
                e8.printStackTrace();
            }
        }
    }

    private Integer c(String str) {
        try {
            this.f45881c.update(str.getBytes());
            byte[] bArrDigest = this.f45881c.digest();
            return Integer.valueOf(((bArrDigest[0] & 255) << 24) + ((bArrDigest[1] & 255) << 16) + ((bArrDigest[2] & 255) << 8) + (bArrDigest[3] & 255));
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public boolean a(String str) {
        return this.f45883e ? this.f45882d.contains(c(str)) : this.f45882d.contains(str);
    }

    public void b(String str) {
        if (this.f45883e) {
            this.f45882d.add(c(str));
        } else {
            this.f45882d.add(str);
        }
    }

    public String toString() {
        if (!this.f45883e) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : this.f45882d) {
                if (sb.length() > 0) {
                    sb.append(f45879b);
                }
                sb.append(obj.toString());
            }
            return sb.toString();
        }
        byte[] bArr = new byte[this.f45882d.size() * 4];
        Iterator<Object> it = this.f45882d.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            bArr[i7] = (byte) (((-16777216) & iIntValue) >> 24);
            bArr[i7 + 1] = (byte) ((16711680 & iIntValue) >> 16);
            int i8 = i7 + 3;
            bArr[i7 + 2] = (byte) ((65280 & iIntValue) >> 8);
            i7 += 4;
            bArr[i8] = (byte) (iIntValue & 255);
        }
        return new String(Base64.encode(bArr, 0));
    }

    public void a() {
        StringBuilder sb = new StringBuilder();
        Iterator<Object> it = this.f45882d.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (sb.length() > 0) {
                sb.append(",");
            }
        }
        System.out.println(sb.toString());
    }
}
