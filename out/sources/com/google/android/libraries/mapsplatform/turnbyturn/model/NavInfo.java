package com.google.android.libraries.mapsplatform.turnbyturn.model;

/* JADX INFO: loaded from: classes4.dex */
public class NavInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StepInfo f5520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StepInfo[] f5521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f5522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f5523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Integer f5524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f5525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Integer f5526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Integer f5527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Integer f5528j;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private StepInfo f5530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private StepInfo[] f5531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5532d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f5533e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Integer f5534f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f5535g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f5536h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Integer f5537i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Integer f5538j;

        public Builder() {
            this.f5529a = 0;
            this.f5531c = new StepInfo[0];
            this.f5532d = false;
        }

        public NavInfo build() {
            return new NavInfo(this.f5529a, this.f5530b, this.f5531c, this.f5532d, this.f5533e, this.f5534f, this.f5535g, this.f5536h, this.f5537i, this.f5538j);
        }

        public Builder setCurrentStep(StepInfo stepInfo) {
            this.f5530b = stepInfo;
            return this;
        }

        public Builder setDistanceToCurrentStepMeters(Integer num) {
            this.f5534f = num;
            return this;
        }

        public Builder setDistanceToFinalDestinationMeters(Integer num) {
            this.f5538j = num;
            return this;
        }

        public Builder setDistanceToNextDestinationMeters(Integer num) {
            this.f5536h = num;
            return this;
        }

        public Builder setNavState(int i7) {
            this.f5529a = i7;
            return this;
        }

        public Builder setRemainingSteps(StepInfo[] stepInfoArr) {
            this.f5531c = stepInfoArr;
            return this;
        }

        public Builder setRouteChanged(boolean z6) {
            this.f5532d = z6;
            return this;
        }

        public Builder setTimeToCurrentStepSeconds(Integer num) {
            this.f5533e = num;
            return this;
        }

        public Builder setTimeToFinalDestinationSeconds(Integer num) {
            this.f5537i = num;
            return this;
        }

        public Builder setTimeToNextDestinationSeconds(Integer num) {
            this.f5535g = num;
            return this;
        }

        public Builder(int i7, StepInfo stepInfo, StepInfo[] stepInfoArr, boolean z6, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
            this.f5529a = i7;
            this.f5530b = stepInfo;
            this.f5531c = stepInfoArr;
            this.f5532d = z6;
            this.f5533e = num;
            this.f5534f = num2;
            this.f5535g = num3;
            this.f5536h = num4;
            this.f5537i = num5;
            this.f5538j = num6;
        }
    }

    public NavInfo(int i7, StepInfo stepInfo, StepInfo[] stepInfoArr, boolean z6, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.f5519a = i7;
        this.f5520b = stepInfo;
        this.f5521c = stepInfoArr;
        this.f5522d = z6;
        this.f5523e = num;
        this.f5524f = num2;
        this.f5525g = num3;
        this.f5526h = num4;
        this.f5527i = num5;
        this.f5528j = num6;
    }

    public static Builder builder() {
        return new Builder();
    }

    public StepInfo getCurrentStep() {
        return this.f5520b;
    }

    public Integer getDistanceToCurrentStepMeters() {
        return this.f5524f;
    }

    @Deprecated
    public Integer getDistanceToDestinationMeters() {
        return getDistanceToFinalDestinationMeters();
    }

    public Integer getDistanceToFinalDestinationMeters() {
        return this.f5528j;
    }

    public Integer getDistanceToNextDestinationMeters() {
        return this.f5526h;
    }

    public int getNavState() {
        return this.f5519a;
    }

    public StepInfo[] getRemainingSteps() {
        return this.f5521c;
    }

    public boolean getRouteChanged() {
        return this.f5522d;
    }

    public Integer getTimeToCurrentStepSeconds() {
        return this.f5523e;
    }

    @Deprecated
    public Integer getTimeToDestinationSeconds() {
        return getTimeToFinalDestinationSeconds();
    }

    public Integer getTimeToFinalDestinationSeconds() {
        return this.f5527i;
    }

    public Integer getTimeToNextDestinationSeconds() {
        return this.f5525g;
    }

    public Builder toBuilder() {
        return new Builder(this.f5519a, this.f5520b, this.f5521c, this.f5522d, this.f5523e, this.f5524f, this.f5525g, this.f5526h, this.f5527i, this.f5528j);
    }
}
