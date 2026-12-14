package com.google.android.libraries.navigation;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public class StylingOptions implements Parcelable {
    public static final Parcelable.Creator<StylingOptions> CREATOR = new au();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.uj.b f5680a;

    public StylingOptions() {
        this.f5680a = new com.google.android.libraries.navigation.internal.uj.b();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getHeaderDistanceTypefacePath() {
        try {
            return this.f5680a.f37536n;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Integer getHeaderDistanceUnitsTextColor() {
        try {
            return this.f5680a.f37539q;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Float getHeaderDistanceUnitsTextSize() {
        try {
            return this.f5680a.f37540r;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Integer getHeaderDistanceValueTextColor() {
        try {
            return this.f5680a.f37537o;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Float getHeaderDistanceValueTextSize() {
        try {
            return this.f5680a.f37538p;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Integer getHeaderGuidanceRecommendedLaneColor() {
        try {
            return this.f5680a.f37541s;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Float getHeaderInstructionsFirstRowTextSize() {
        try {
            return this.f5680a.f37531i;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Float getHeaderInstructionsSecondRowTextSize() {
        try {
            return this.f5680a.f37532j;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Integer getHeaderInstructionsTextColor() {
        try {
            return this.f5680a.f37530h;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public String getHeaderInstructionsTypefacePath() {
        try {
            return this.f5680a.f37529g;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Integer getHeaderLargeManeuverIconColor() {
        try {
            return this.f5680a.f37527e;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Integer getHeaderNextStepTextColor() {
        try {
            return this.f5680a.f37534l;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Float getHeaderNextStepTextSize() {
        try {
            return this.f5680a.f37535m;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public String getHeaderNextStepTypefacePath() {
        try {
            return this.f5680a.f37533k;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Integer getHeaderSmallManeuverIconColor() {
        try {
            return this.f5680a.f37528f;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Integer getPrimaryDayModeThemeColor() {
        try {
            return this.f5680a.f37523a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Integer getPrimaryNightModeThemeColor() {
        try {
            return this.f5680a.f37525c;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Integer getSecondaryDayModeThemeColor() {
        try {
            return this.f5680a.f37524b;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Integer getSecondaryNightModeThemeColor() {
        try {
            return this.f5680a.f37526d;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerDistanceTypefacePath(String str) {
        try {
            this.f5680a.f37536n = str;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerDistanceUnitsTextColor(Integer num) {
        try {
            this.f5680a.f37539q = num;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerDistanceUnitsTextSize(Float f7) {
        try {
            this.f5680a.f37540r = f7;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerDistanceValueTextColor(Integer num) {
        try {
            this.f5680a.f37537o = num;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerDistanceValueTextSize(Float f7) {
        try {
            this.f5680a.f37538p = f7;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerGuidanceRecommendedLaneColor(Integer num) {
        try {
            this.f5680a.f37541s = num;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerInstructionsFirstRowTextSize(Float f7) {
        try {
            this.f5680a.f37531i = f7;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerInstructionsSecondRowTextSize(Float f7) {
        try {
            this.f5680a.f37532j = f7;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerInstructionsTextColor(Integer num) {
        try {
            this.f5680a.f37530h = num;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerInstructionsTypefacePath(String str) {
        try {
            this.f5680a.f37529g = str;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerLargeManeuverIconColor(Integer num) {
        try {
            this.f5680a.f37527e = num;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerNextStepTextColor(Integer num) {
        try {
            this.f5680a.f37534l = num;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerNextStepTextSize(Float f7) {
        try {
            this.f5680a.f37535m = f7;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerNextStepTypefacePath(String str) {
        try {
            this.f5680a.f37533k = str;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions headerSmallManeuverIconColor(Integer num) {
        try {
            this.f5680a.f37528f = num;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions primaryDayModeThemeColor(Integer num) {
        try {
            this.f5680a.f37523a = num;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions primaryNightModeThemeColor(Integer num) {
        try {
            this.f5680a.f37525c = num;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions secondaryDayModeThemeColor(Integer num) {
        try {
            this.f5680a.f37524b = num;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions secondaryNightModeThemeColor(Integer num) {
        try {
            this.f5680a.f37526d = num;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        try {
            this.f5680a.writeToParcel(parcel, i7);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public StylingOptions(com.google.android.libraries.navigation.internal.uj.b bVar) {
        this.f5680a = new com.google.android.libraries.navigation.internal.uj.b(bVar);
    }

    public StylingOptions(StylingOptions stylingOptions) {
        this.f5680a = new com.google.android.libraries.navigation.internal.uj.b();
        primaryDayModeThemeColor(stylingOptions.getPrimaryDayModeThemeColor());
        secondaryDayModeThemeColor(stylingOptions.getSecondaryDayModeThemeColor());
        primaryNightModeThemeColor(stylingOptions.getPrimaryNightModeThemeColor());
        secondaryNightModeThemeColor(stylingOptions.getSecondaryNightModeThemeColor());
        headerLargeManeuverIconColor(stylingOptions.getHeaderLargeManeuverIconColor());
        headerSmallManeuverIconColor(stylingOptions.getHeaderSmallManeuverIconColor());
        headerInstructionsTypefacePath(stylingOptions.getHeaderInstructionsTypefacePath());
        headerInstructionsTextColor(stylingOptions.getHeaderInstructionsTextColor());
        headerInstructionsFirstRowTextSize(stylingOptions.getHeaderInstructionsFirstRowTextSize());
        headerInstructionsSecondRowTextSize(stylingOptions.getHeaderInstructionsSecondRowTextSize());
        headerNextStepTypefacePath(stylingOptions.getHeaderNextStepTypefacePath());
        headerNextStepTextColor(stylingOptions.getHeaderNextStepTextColor());
        headerNextStepTextSize(stylingOptions.getHeaderNextStepTextSize());
        headerDistanceTypefacePath(stylingOptions.getHeaderDistanceTypefacePath());
        headerDistanceValueTextColor(stylingOptions.getHeaderDistanceValueTextColor());
        headerDistanceValueTextSize(stylingOptions.getHeaderDistanceValueTextSize());
        headerDistanceUnitsTextColor(stylingOptions.getHeaderDistanceUnitsTextColor());
        headerDistanceUnitsTextSize(stylingOptions.getHeaderDistanceUnitsTextSize());
        headerGuidanceRecommendedLaneColor(stylingOptions.getHeaderGuidanceRecommendedLaneColor());
    }
}
