package com.google.android.libraries.navigation.internal.mu;

/* JADX INFO: loaded from: classes4.dex */
final class r extends aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f29093a;

    public r(float f7) {
        this.f29093a = f7;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.aq
    public final float a() {
        return this.f29093a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof aq) && Float.floatToIntBits(this.f29093a) == Float.floatToIntBits(((aq) obj).a());
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f29093a) ^ 1000003;
    }

    public final String toString() {
        return "FixedFloatDimensionViewPropertyValue{value=" + this.f29093a + "}";
    }
}
