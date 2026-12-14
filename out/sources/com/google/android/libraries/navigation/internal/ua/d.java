package com.google.android.libraries.navigation.internal.ua;

import android.view.View;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.t;
import com.google.android.libraries.navigation.internal.sn.s;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface d extends cs {

    public interface a {
        int a();
    }

    public interface b extends cs {

        public enum a {
            ACCEPT,
            DISMISS,
            EDIT,
            EXIT,
            NAVIGATE,
            REPLACE_STOP,
            ADD_STOP,
            REMOVE_STOP,
            SEARCH,
            REROUTE,
            ADD_PARKING,
            SHARE,
            CONFIRM,
            DENY,
            NAV_CORE_ARRIVAL,
            EXIT_NAV_AND_ETA_SHARING,
            WHY_THIS_AD_DISMISS,
            REPLACE_EV_CHARGING_STATION,
            MAPS_SUGGEST_CHARGING_STATION_SEARCH
        }

        cs.a c();

        ab d();

        com.google.android.libraries.navigation.internal.jz.a e();

        com.google.android.libraries.navigation.internal.mk.c f();

        t h();

        t i();

        com.google.android.libraries.navigation.internal.ua.b j();

        a k();

        Boolean l();

        @Deprecated
        Boolean m();

        Boolean n();

        Boolean o();

        Boolean p();

        String q();
    }

    public enum c {
        DEFAULT,
        CHEVRON_PICKER,
        PROMPT_WITH_CHOICE,
        NAVIGATION_POPUP,
        JRNY_PENDING,
        JRNY_PEOPLE_PICKER,
        REPORT_INCIDENT,
        VOTABLE_INCIDENT,
        WAYPOINT_ALERT,
        ENROUTE_SEARCH_RESULT_LIST,
        AD_POI,
        NAVATARS_PICKER
    }

    /* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.ua.d$d, reason: collision with other inner class name */
    public interface InterfaceC0118d extends b, com.google.android.libraries.navigation.internal.al.a.InterfaceC0110a {
        com.google.android.libraries.navigation.internal.al.a b();
    }

    CharSequence A();

    Integer B();

    Integer C();

    Integer D();

    Integer E();

    String F();

    List<b> G();

    List<com.google.android.libraries.navigation.internal.am.c> H();

    void L(int i7, int i8, int i9);

    void N();

    void O(boolean z6);

    void P(int i7);

    void b();

    void c();

    c f();

    View.AccessibilityDelegate i();

    ab j();

    ah k();

    s l();

    b n();

    b o();

    InterfaceC0118d p();

    Boolean r();

    Boolean s();

    Boolean t();

    Boolean u();

    Boolean v();

    Boolean w();

    CharSequence x();

    CharSequence y();

    CharSequence z();
}
