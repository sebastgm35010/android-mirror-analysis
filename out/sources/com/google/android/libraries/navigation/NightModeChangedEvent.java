package com.google.android.libraries.navigation;

/* JADX INFO: loaded from: classes4.dex */
public class NightModeChangedEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5643a;

    public NightModeChangedEvent(boolean z6) {
        try {
            this.f5643a = z6;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean equals(Object obj) {
        try {
            return (obj instanceof NightModeChangedEvent) && this.f5643a == ((NightModeChangedEvent) obj).inNightMode();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public int hashCode() {
        try {
            return this.f5643a ? 1231 : 1237;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean inNightMode() {
        try {
            return this.f5643a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
