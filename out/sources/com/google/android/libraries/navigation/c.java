package com.google.android.libraries.navigation;

import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends NavigationUpdatesOptions.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DisplayMetrics f5742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f5743d;

    @Override // com.google.android.libraries.navigation.NavigationUpdatesOptions.Builder
    public final NavigationUpdatesOptions build() {
        DisplayMetrics displayMetrics;
        if (this.f5743d == 3 && (displayMetrics = this.f5742c) != null) {
            return new d(this.f5740a, this.f5741b, displayMetrics);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f5743d & 1) == 0) {
            sb.append(" numNextStepsToPreview");
        }
        if ((this.f5743d & 2) == 0) {
            sb.append(" generatedStepImagesType");
        }
        if (this.f5742c == null) {
            sb.append(" displayMetrics");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.NavigationUpdatesOptions.Builder
    public final NavigationUpdatesOptions.Builder setDisplayMetrics(DisplayMetrics displayMetrics) {
        if (displayMetrics == null) {
            throw new NullPointerException("Null displayMetrics");
        }
        this.f5742c = displayMetrics;
        return this;
    }

    @Override // com.google.android.libraries.navigation.NavigationUpdatesOptions.Builder
    public final NavigationUpdatesOptions.Builder setGeneratedStepImagesType(int i7) {
        this.f5741b = i7;
        this.f5743d = (byte) (this.f5743d | 2);
        return this;
    }

    @Override // com.google.android.libraries.navigation.NavigationUpdatesOptions.Builder
    public final NavigationUpdatesOptions.Builder setNumNextStepsToPreview(int i7) {
        this.f5740a = i7;
        this.f5743d = (byte) (this.f5743d | 1);
        return this;
    }
}
