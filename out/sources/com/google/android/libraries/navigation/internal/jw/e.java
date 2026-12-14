package com.google.android.libraries.navigation.internal.jw;

import java.text.DateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
abstract class e {
    public abstract int a();

    public abstract long b();

    public final String toString() {
        return "http://go/veat/" + a() + " @ " + DateFormat.getDateTimeInstance().format(new Date(b()));
    }
}
