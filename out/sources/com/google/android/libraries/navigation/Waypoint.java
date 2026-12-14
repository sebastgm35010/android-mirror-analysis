package com.google.android.libraries.navigation;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.navigation.internal.aco.lh;
import com.google.android.libraries.navigation.internal.aco.lk;
import com.google.android.libraries.navigation.internal.aco.ll;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.bs.cf;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.maps.api.android.lib6.common.apiexception.ApiExpectedException;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalArgumentException;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalStateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class Waypoint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f5710a = Pattern.compile("0x[0-9a-fA-F]{16}");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ll f5711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cg f5712c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f5713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.libraries.geo.mapcore.api.model.r f5715c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5716d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5717e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f5718f;

        public Builder() {
            this.f5716d = false;
            this.f5717e = -1;
        }

        public Waypoint build() throws Throwable {
            try {
                cf cfVarL = cg.L();
                com.google.android.libraries.geo.mapcore.api.model.r rVar = this.f5715c;
                if (rVar == null && this.f5714b == null) {
                    throw new ApiIllegalStateException("Either a latLng position or a placeIdString must be specified.");
                }
                if (rVar != null) {
                    cfVarL.h(rVar);
                }
                String str = this.f5714b;
                if (str != null) {
                    if (Waypoint.f5710a.matcher(str).matches()) {
                        com.google.android.libraries.navigation.internal.yn.e eVarI = new com.google.android.libraries.navigation.internal.yn.d(com.google.android.libraries.navigation.internal.za.p.c(this.f5714b.substring(2), 16)).i();
                        cfVarL.h(new com.google.android.libraries.geo.mapcore.api.model.r(eVarI.a(), eVarI.b()));
                    } else {
                        cfVarL.u(this.f5714b);
                    }
                }
                cfVarL.z(this.f5713a);
                if (!com.google.android.libraries.navigation.internal.ya.aq.c(this.f5713a)) {
                    cfVarL.c(lh.ENTITY_TYPE_NICKNAME);
                }
                if (this.f5717e != -1) {
                    cfVarL.v(true);
                    cfVarL.w(this.f5717e);
                } else {
                    cfVarL.v(this.f5716d);
                }
                cfVarL.y();
                if (this.f5718f) {
                    cfVarL.s(com.google.android.libraries.navigation.internal.ht.b.a(Waypoint.f5711b));
                }
                return new Waypoint(cfVarL.I());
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

        public Builder setLatLng(double d7, double d8) throws Throwable {
            try {
                if (this.f5714b != null) {
                    throw new ApiIllegalArgumentException("A placeId has already been set.");
                }
                this.f5715c = new com.google.android.libraries.geo.mapcore.api.model.r(d7, d8);
                return this;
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

        public Builder setPlaceIdString(String str) throws Throwable {
            try {
                if (this.f5715c != null) {
                    throw new ApiIllegalArgumentException("A lat/lng position has already been set.");
                }
                if (str.isEmpty()) {
                    throw new UnsupportedPlaceIdException();
                }
                this.f5714b = str;
                return this;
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

        public Builder setPreferSameSideOfRoad(boolean z6) {
            try {
                this.f5716d = z6;
                this.f5717e = -1;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setPreferredHeading(int i7) throws Throwable {
            try {
                if (i7 < 0 || i7 >= 360) {
                    throw new InvalidSegmentHeadingException();
                }
                this.f5717e = i7;
                return this;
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

        public Builder setTitle(String str) {
            try {
                this.f5713a = str;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setVehicleStopover(boolean z6) {
            try {
                this.f5718f = z6;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder(Waypoint waypoint) {
            this.f5716d = false;
            this.f5717e = -1;
            this.f5713a = waypoint.getTitle();
            if (waypoint.getPlaceId() != null && !waypoint.getPlaceId().isEmpty()) {
                this.f5714b = waypoint.getPlaceId();
            }
            if (waypoint.getPosition() != null) {
                this.f5715c = new com.google.android.libraries.geo.mapcore.api.model.r(waypoint.getPosition().latitude, waypoint.getPosition().longitude);
            }
            this.f5716d = waypoint.getPreferSameSideOfRoad();
            this.f5717e = waypoint.getPreferredHeading();
            this.f5718f = waypoint.getVehicleStopover();
        }
    }

    public static class InvalidSegmentHeadingException extends Exception implements ApiExpectedException {
        public InvalidSegmentHeadingException() {
            super("ERROR: Unable to create waypoint. Invalid segment heading. Segment heading should be a degree in [0,360)");
        }
    }

    public static class UnsupportedPlaceIdException extends Exception implements ApiExpectedException {
        public UnsupportedPlaceIdException() {
            super("ERROR: Unable to create waypoint. Unsupported place ID.");
        }
    }

    static {
        lk lkVar = (lk) ll.f14445a.q();
        if (!lkVar.f15117b.G()) {
            lkVar.x();
        }
        bi biVar = lkVar.f15117b;
        ll llVar = (ll) biVar;
        llVar.f14447b |= 1;
        llVar.f14448c = true;
        if (!biVar.G()) {
            lkVar.x();
        }
        bi biVar2 = lkVar.f15117b;
        ll llVar2 = (ll) biVar2;
        llVar2.f14447b |= 2;
        llVar2.f14449d = true;
        if (!biVar2.G()) {
            lkVar.x();
        }
        bi biVar3 = lkVar.f15117b;
        ll llVar3 = (ll) biVar3;
        llVar3.f14447b |= 4;
        llVar3.f14450e = true;
        if (!biVar3.G()) {
            lkVar.x();
        }
        ll llVar4 = (ll) lkVar.f15117b;
        llVar4.f14447b |= 8;
        llVar4.f14451f = true;
        f5711b = (ll) lkVar.v();
    }

    public Waypoint(cg cgVar) {
        try {
            this.f5712c = cgVar;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Deprecated
    public static Waypoint b(double d7, double d8, String str) throws Throwable {
        try {
            cf cfVarL = cg.L();
            cfVarL.h(new com.google.android.libraries.geo.mapcore.api.model.r(d7, d8));
            cfVarL.z(str);
            if (!com.google.android.libraries.navigation.internal.ya.aq.c(str)) {
                cfVarL.c(lh.ENTITY_TYPE_NICKNAME);
            }
            cfVarL.y();
            return new Waypoint(cfVarL.I());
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

    public static Builder builder() {
        try {
            return new Builder();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Deprecated
    public static Waypoint c(String str, String str2) throws Throwable {
        try {
            if (str.isEmpty()) {
                throw new UnsupportedPlaceIdException();
            }
            if (f5710a.matcher(str).matches()) {
                com.google.android.libraries.navigation.internal.yn.e eVarI = new com.google.android.libraries.navigation.internal.yn.d(com.google.android.libraries.navigation.internal.za.n.a(str.substring(2)).f42224b).i();
                cf cfVarH = cg.L().h(new com.google.android.libraries.geo.mapcore.api.model.r(eVarI.a(), eVarI.b()));
                ((com.google.android.libraries.navigation.internal.bs.q) cfVarH).f21146e = str2;
                cfVarH.y();
                return new Waypoint(cfVarH.I());
            }
            cf cfVarL = cg.L();
            cfVarL.u(str);
            cfVarL.z(str2);
            if (!com.google.android.libraries.navigation.internal.ya.aq.c(str2)) {
                cfVarL.c(lh.ENTITY_TYPE_NICKNAME);
            }
            cfVarL.y();
            return new Waypoint(cfVarL.I());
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

    public static er d(List list) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Waypoint) it.next()).a());
            }
            return er.o(arrayList);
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

    public static Builder toBuilder(Waypoint waypoint) {
        try {
            return new Builder(waypoint);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public final cg a() {
        try {
            return this.f5712c;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean equals(Object obj) {
        try {
            if (!(obj instanceof Waypoint)) {
                return false;
            }
            cg cgVarA = a();
            cg cgVarA2 = ((Waypoint) obj).a();
            return com.google.android.libraries.navigation.internal.ya.am.a(cgVarA.y(), cgVarA2.y()) && com.google.android.libraries.navigation.internal.ya.am.a(cgVarA.n(), cgVarA2.n()) && com.google.android.libraries.navigation.internal.ya.am.a(cgVarA.w(), cgVarA2.w());
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public String getPlaceId() {
        try {
            return this.f5712c.w();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public LatLng getPosition() {
        try {
            if (this.f5712c.n() != null) {
                return new LatLng(this.f5712c.n().f3765a, this.f5712c.n().f3766b);
            }
            return null;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean getPreferSameSideOfRoad() {
        try {
            return this.f5712c.B();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public int getPreferredHeading() {
        try {
            return this.f5712c.b();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public String getTitle() {
        try {
            return this.f5712c.T();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean getVehicleStopover() {
        try {
            ll llVarR = this.f5712c.R();
            if (llVarR == null) {
                return false;
            }
            ll llVar = f5711b;
            if (llVar.f14448c == llVarR.f14448c) {
                boolean z6 = llVar.f14449d;
                boolean z7 = llVarR.f14449d;
                if (z6 == z7 && llVar.f14450e == z7 && llVar.f14451f == llVarR.f14451f) {
                    return true;
                }
            }
            return false;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public int hashCode() {
        try {
            return Arrays.hashCode(new Object[]{this.f5712c.n(), this.f5712c.w(), this.f5712c.y()});
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public String toString() throws Throwable {
        try {
            return String.format(Locale.US, "Title: %s; PlaceId: %s; %s", getTitle(), getPlaceId(), getPosition() == null ? "Position: null" : String.format(Locale.US, "Position(Lat/Lng): (%f, %f)", Double.valueOf(getPosition().latitude), Double.valueOf(getPosition().longitude)));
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
}
