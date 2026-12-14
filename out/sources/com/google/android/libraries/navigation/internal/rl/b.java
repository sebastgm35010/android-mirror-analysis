package com.google.android.libraries.navigation.internal.rl;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34119a;

    public b(boolean z6) {
        this.f34119a = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.rl.d
    public final boolean a() {
        return this.f34119a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof d) && this.f34119a == ((d) obj).a();
    }

    public final int hashCode() {
        return (true != this.f34119a ? 1237 : 1231) ^ 1000003;
    }

    public final String toString() {
        return "DisplayOptions{hideDestinationPins=" + this.f34119a + "}";
    }
}
