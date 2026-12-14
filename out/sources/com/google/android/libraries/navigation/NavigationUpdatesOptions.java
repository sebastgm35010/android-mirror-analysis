package com.google.android.libraries.navigation;

import android.util.DisplayMetrics;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NavigationUpdatesOptions {

    public static abstract class Builder {
        public abstract NavigationUpdatesOptions build();

        public abstract Builder setDisplayMetrics(DisplayMetrics displayMetrics);

        public abstract Builder setGeneratedStepImagesType(int i7);

        public abstract Builder setNumNextStepsToPreview(int i7);
    }

    @Target({ElementType.TYPE_USE})
    public @interface GeneratedStepImagesType {
        public static final int BITMAP = 1;
        public static final int NONE = 0;
    }

    public static Builder builder() {
        try {
            return new c();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public abstract DisplayMetrics displayMetrics();

    public abstract int generatedStepImagesType();

    public abstract int numNextStepsToPreview();
}
