package com.google.android.libraries.navigation;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationTrafficData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Status f5599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er f5600b;

    public enum Status {
        OK,
        UNAVAILABLE
    }

    public NavigationTrafficData() {
        try {
            this.f5599a = Status.UNAVAILABLE;
            int i7 = er.f39868d;
            this.f5600b = lr.f40142a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean equals(Object obj) {
        try {
            if (!(obj instanceof NavigationTrafficData) || ((NavigationTrafficData) obj).getRoadStretchRenderingDataList().size() != getRoadStretchRenderingDataList().size()) {
                return false;
            }
            for (int i7 = 0; i7 < getRoadStretchRenderingDataList().size(); i7++) {
                if (!((NavigationTrafficData) obj).getRoadStretchRenderingDataList().get(i7).equals(getRoadStretchRenderingDataList().get(i7))) {
                    return false;
                }
            }
            return true;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public List<NavigationRoadStretchRenderingData> getRoadStretchRenderingDataList() {
        try {
            return this.f5600b;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Status getStatus() {
        try {
            return this.f5599a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public int hashCode() {
        try {
            return Objects.hashCode(getRoadStretchRenderingDataList());
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public String toString() throws Throwable {
        try {
            StringBuilder sb = new StringBuilder(1024);
            sb.append("Road Stretch Rendering Data:");
            for (NavigationRoadStretchRenderingData navigationRoadStretchRenderingData : getRoadStretchRenderingDataList()) {
                sb.append("\n");
                sb.append(navigationRoadStretchRenderingData);
            }
            return sb.toString();
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    public NavigationTrafficData(List<NavigationRoadStretchRenderingData> list) {
        this.f5599a = Status.UNAVAILABLE;
        try {
            com.google.android.libraries.navigation.internal.ya.ar.b(list != null, "Road stretch rendering data list must be non-null.");
            this.f5599a = Status.OK;
            this.f5600b = er.o(list);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
