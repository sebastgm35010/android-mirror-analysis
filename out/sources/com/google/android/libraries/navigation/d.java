package com.google.android.libraries.navigation;

import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends NavigationUpdatesOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DisplayMetrics f5746c;

    public d(int i7, int i8, DisplayMetrics displayMetrics) {
        this.f5744a = i7;
        this.f5745b = i8;
        this.f5746c = displayMetrics;
    }

    @Override // com.google.android.libraries.navigation.NavigationUpdatesOptions
    public final DisplayMetrics displayMetrics() {
        return this.f5746c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NavigationUpdatesOptions) {
            NavigationUpdatesOptions navigationUpdatesOptions = (NavigationUpdatesOptions) obj;
            if (this.f5744a == navigationUpdatesOptions.numNextStepsToPreview() && this.f5745b == navigationUpdatesOptions.generatedStepImagesType() && this.f5746c.equals(navigationUpdatesOptions.displayMetrics())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.NavigationUpdatesOptions
    public final int generatedStepImagesType() {
        return this.f5745b;
    }

    public final int hashCode() {
        return ((((this.f5744a ^ 1000003) * 1000003) ^ this.f5745b) * 1000003) ^ this.f5746c.hashCode();
    }

    @Override // com.google.android.libraries.navigation.NavigationUpdatesOptions
    public final int numNextStepsToPreview() {
        return this.f5744a;
    }

    public final String toString() {
        return "NavigationUpdatesOptions{numNextStepsToPreview=" + this.f5744a + ", generatedStepImagesType=" + this.f5745b + ", displayMetrics=" + String.valueOf(this.f5746c) + "}";
    }
}
