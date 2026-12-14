package com.huawei.hms.scankit.p;

import android.hardware.Camera;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0583g implements Camera.AutoFocusCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f44378a;

    static {
        HashSet hashSet = new HashSet();
        f44378a = hashSet;
        hashSet.add(TtmlNode.TEXT_EMPHASIS_AUTO);
        hashSet.add("macro");
    }

    synchronized void a() {
        throw null;
    }
}
