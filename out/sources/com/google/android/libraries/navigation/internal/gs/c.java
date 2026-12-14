package com.google.android.libraries.navigation.internal.gs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nDelegatingCancellationHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegatingCancellationHandle.kt\ncom/google/android/apps/gmm/shared/net/v2/api/DelegatingCancellationHandle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f25148a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25149b;

    @Override // com.google.android.libraries.navigation.internal.gs.b
    public final boolean a() {
        boolean z6;
        synchronized (this) {
            try {
                this.f25149b = true;
                Iterator it = this.f25148a.iterator();
                while (true) {
                    z6 = false;
                    while (true) {
                        if (!it.hasNext()) {
                            this.f25148a.clear();
                            Unit unit = Unit.f48771a;
                        } else if (((b) it.next()).a() || z6) {
                            z6 = true;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    public final String toString() {
        boolean z6;
        StringBuilder sb = new StringBuilder();
        synchronized (this) {
            sb.append("numHandles=");
            sb.append(this.f25148a.size());
            sb.append("\n");
            sb.append("alreadyCancelled=");
            synchronized (this) {
                z6 = this.f25149b;
            }
            String string = sb.toString();
            Intrinsics.i(string, "toString(...)");
            return string;
        }
        sb.append(z6);
        sb.append("\n");
        String string2 = sb.toString();
        Intrinsics.i(string2, "toString(...)");
        return string2;
    }
}
