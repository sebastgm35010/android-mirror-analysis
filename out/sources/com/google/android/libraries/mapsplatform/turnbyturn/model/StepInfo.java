package com.google.android.libraries.mapsplatform.turnbyturn.model;

import android.graphics.Bitmap;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class StepInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f5545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Integer f5546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Integer f5547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Integer f5548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f5549k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Bitmap f5550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Bitmap f5551m;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f5554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f5555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f5556e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f5557f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f5558g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f5559h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Integer f5560i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Integer f5561j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List f5562k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Bitmap f5563l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Bitmap f5564m;

        public Builder() {
            this.f5552a = 0;
            this.f5553b = 0;
        }

        public StepInfo build() {
            return new StepInfo(this.f5552a, this.f5554c, this.f5555d, this.f5556e, this.f5557f, this.f5553b, this.f5558g, this.f5559h, this.f5560i, this.f5561j, this.f5562k, this.f5563l, this.f5564m);
        }

        public Builder setDistanceFromPrevStepMeters(Integer num) {
            this.f5560i = num;
            return this;
        }

        public Builder setDrivingSide(int i7) {
            this.f5553b = i7;
            return this;
        }

        public Builder setExitNumber(String str) {
            this.f5557f = str;
            return this;
        }

        public Builder setFullInstructionText(String str) {
            this.f5556e = str;
            return this;
        }

        public Builder setFullRoadName(String str) {
            this.f5554c = str;
            return this;
        }

        public Builder setLanes(er<Lane> erVar) {
            this.f5562k = erVar;
            return this;
        }

        public Builder setLanesBitmap(Bitmap bitmap) {
            this.f5564m = bitmap;
            return this;
        }

        public Builder setManeuver(int i7) {
            this.f5552a = i7;
            return this;
        }

        public Builder setManeuverBitmap(Bitmap bitmap) {
            this.f5563l = bitmap;
            return this;
        }

        public Builder setRoundaboutTurnNumber(Integer num) {
            this.f5558g = num;
            return this;
        }

        public Builder setSimpleRoadName(String str) {
            this.f5555d = str;
            return this;
        }

        public Builder setStepNumber(Integer num) {
            this.f5559h = num;
            return this;
        }

        public Builder setTimeFromPrevStepSeconds(Integer num) {
            this.f5561j = num;
            return this;
        }

        public Builder(int i7, String str, String str2, String str3, String str4, int i8, Integer num, Integer num2, Integer num3, Integer num4, List list, Bitmap bitmap, Bitmap bitmap2) {
            this.f5552a = i7;
            this.f5554c = str;
            this.f5555d = str2;
            this.f5556e = str3;
            this.f5557f = str4;
            this.f5553b = i8;
            this.f5558g = num;
            this.f5559h = num2;
            this.f5560i = num3;
            this.f5561j = num4;
            this.f5562k = list;
            this.f5563l = bitmap;
            this.f5564m = bitmap2;
        }
    }

    public StepInfo(int i7, String str, String str2, String str3, String str4, int i8, Integer num, Integer num2, Integer num3, Integer num4, List list, Bitmap bitmap, Bitmap bitmap2) {
        this.f5539a = i7;
        this.f5540b = str;
        this.f5541c = str2;
        this.f5542d = str3;
        this.f5543e = str4;
        this.f5544f = i8;
        this.f5545g = num;
        this.f5546h = num2;
        this.f5547i = num3;
        this.f5548j = num4;
        this.f5549k = list;
        this.f5550l = bitmap;
        this.f5551m = bitmap2;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Integer getDistanceFromPrevStepMeters() {
        return this.f5547i;
    }

    public int getDrivingSide() {
        return this.f5544f;
    }

    public String getExitNumber() {
        return this.f5543e;
    }

    public String getFullInstructionText() {
        return this.f5542d;
    }

    public String getFullRoadName() {
        return this.f5540b;
    }

    public List<Lane> getLanes() {
        return this.f5549k;
    }

    public Bitmap getLanesBitmap() {
        return this.f5551m;
    }

    public int getManeuver() {
        return this.f5539a;
    }

    public Bitmap getManeuverBitmap() {
        return this.f5550l;
    }

    public Integer getRoundaboutTurnNumber() {
        return this.f5545g;
    }

    public String getSimpleRoadName() {
        return this.f5541c;
    }

    public Integer getStepNumber() {
        return this.f5546h;
    }

    public Integer getTimeFromPrevStepSeconds() {
        return this.f5548j;
    }

    public Builder toBuilder() {
        return new Builder(this.f5539a, this.f5540b, this.f5541c, this.f5542d, this.f5543e, this.f5544f, this.f5545g, this.f5546h, this.f5547i, this.f5548j, this.f5549k, this.f5550l, this.f5551m);
    }
}
