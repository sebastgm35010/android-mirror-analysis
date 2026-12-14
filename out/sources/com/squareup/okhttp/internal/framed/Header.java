package com.squareup.okhttp.internal.framed;

import okio.i;

/* JADX INFO: loaded from: classes7.dex */
public final class Header {
    final int hpackSize;
    public final i name;
    public final i value;
    public static final i RESPONSE_STATUS = i.k(okhttp3.internal.http2.Header.RESPONSE_STATUS_UTF8);
    public static final i TARGET_METHOD = i.k(okhttp3.internal.http2.Header.TARGET_METHOD_UTF8);
    public static final i TARGET_PATH = i.k(okhttp3.internal.http2.Header.TARGET_PATH_UTF8);
    public static final i TARGET_SCHEME = i.k(okhttp3.internal.http2.Header.TARGET_SCHEME_UTF8);
    public static final i TARGET_AUTHORITY = i.k(okhttp3.internal.http2.Header.TARGET_AUTHORITY_UTF8);
    public static final i TARGET_HOST = i.k(":host");
    public static final i VERSION = i.k(":version");

    public Header(String str, String str2) {
        this(i.k(str), i.k(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return this.name.equals(header.name) && this.value.equals(header.value);
    }

    public int hashCode() {
        return ((527 + this.name.hashCode()) * 31) + this.value.hashCode();
    }

    public String toString() {
        return String.format("%s: %s", this.name.U(), this.value.U());
    }

    public Header(i iVar, String str) {
        this(iVar, i.k(str));
    }

    public Header(i iVar, i iVar2) {
        this.name = iVar;
        this.value = iVar2;
        this.hpackSize = iVar.Q() + 32 + iVar2.Q();
    }
}
