package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements e {
    public static final av A;
    public static final av B;
    public static final av C;
    public static final av D;
    public static final av E;
    public static final av F;
    public static final av G;
    public static final av H;
    public static final av I;
    public static final av J;
    public static final av K;
    public static final av L;
    public static final av M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final av f18236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final av f18237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final av f18238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final av f18239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final av f18240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final av f18241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final av f18242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final av f18243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final av f18244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final av f18245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final av f18246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final av f18247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final av f18248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final av f18249o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final av f18250p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final av f18251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final av f18252r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final av f18253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final av f18254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final av f18255u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final av f18256v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final av f18257w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final av f18258x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final av f18259y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final av f18260z;

    static {
        lx lxVar = lx.f40159a;
        fu fuVarP = fu.p("MAPS_API", "GMM_REALTIME_COUNTERS");
        f18235a = bd.c("BugFixes__add_dds_listener_to_map_capabilities", true, "com.google.android.gms.maps", fuVarP, true);
        f18236b = bd.c("BugFixes__add_gmm_version_in_client_parameter_request", true, "com.google.android.gms.maps", fuVarP, true);
        f18237c = bd.c("BugFixes__check_for_null_points_in_polyline_options", false, "com.google.android.gms.maps", fuVarP, true);
        f18238d = bd.c("BugFixes__check_for_ui_thread_in_map_view_api_calls", true, "com.google.android.gms.maps", fuVarP, true);
        f18239e = bd.c("BugFixes__cloud_styling_styled_map_ready_logging_enabled", true, "com.google.android.gms.maps", fuVarP, true);
        f18240f = bd.c("BugFixes__cloud_styling_version_logging_enabled", true, "com.google.android.gms.maps", fuVarP, true);
        f18241g = bd.c("BugFixes__enable_auto_log_for_clearcut_counters_safe", false, "com.google.android.gms.maps", fuVarP, true);
        f18242h = bd.c("BugFixes__enable_process_name_in_clearcut_counters", true, "com.google.android.gms.maps", fuVarP, true);
        f18243i = bd.c("BugFixes__enable_zwieback_always", true, "com.google.android.gms.maps", fuVarP, true);
        f18244j = bd.c("BugFixes__enforce_per_event_sampling_rates_in_usagelog_for_gmm10", false, "com.google.android.gms.maps", fuVarP, true);
        f18245k = bd.c("BugFixes__fix_maps_api_version", true, "com.google.android.gms.maps", fuVarP, true);
        f18246l = bd.c("BugFixes__handle_info_window_as_marker_property", false, "com.google.android.gms.maps", fuVarP, true);
        f18247m = bd.c("BugFixes__indoor_overlay_loads_default_level_tiles", false, "com.google.android.gms.maps", fuVarP, true);
        f18248n = bd.c("BugFixes__log_on_low_memory_safe", false, "com.google.android.gms.maps", fuVarP, true);
        f18249o = bd.c("BugFixes__logging_with_metadata_allowed", true, "com.google.android.gms.maps", fuVarP, true);
        f18250p = bd.c("BugFixes__marker_renderer_off_ui_thread_nav_safe", false, "com.google.android.gms.maps", fuVarP, true);
        f18251q = bd.c("BugFixes__muted_color_logo_on_cloud_styling", true, "com.google.android.gms.maps", fuVarP, true);
        f18252r = bd.c("BugFixes__noop_on_compass_missing_from_map_bundle_enabled", false, "com.google.android.gms.maps", fuVarP, true);
        f18253s = bd.c("BugFixes__nullness_check_in_lite_marker_list_enabled", true, "com.google.android.gms.maps", fuVarP, true);
        f18254t = bd.c("BugFixes__on_camera_move_exhaustion_fix", true, "com.google.android.gms.maps", fuVarP, true);
        f18255u = bd.c("BugFixes__polygon_renderer_off_ui_thread_nav_safe", true, "com.google.android.gms.maps", fuVarP, true);
        f18256v = bd.c("BugFixes__propagate_marker_long_press_to_map_pick_handler", false, "com.google.android.gms.maps", fuVarP, true);
        f18257w = bd.c("BugFixes__reset_tilting_flag_when_tilt_disabled", false, "com.google.android.gms.maps", fuVarP, true);
        f18258x = bd.c("BugFixes__rotating_flag_respects_rotation_gesture_settings_enabled", false, "com.google.android.gms.maps", fuVarP, true);
        f18259y = bd.c("BugFixes__street_view_panorama_crash_logging_nesting_fix", true, "com.google.android.gms.maps", fuVarP, true);
        f18260z = bd.c("BugFixes__sync_ui_camera_and_render_camera_when_on_ui_thread_enabled", false, "com.google.android.gms.maps", fuVarP, true);
        A = bd.c("BugFixes__throw_illegal_state_exception_on_null_snapshot_bitmap", false, "com.google.android.gms.maps", fuVarP, true);
        B = bd.c("BugFixes__tilt_zoom_out_fix_enabled", false, "com.google.android.gms.maps", fuVarP, true);
        C = bd.c("BugFixes__trigger_on_camera_move_on_animation_interrupted", false, "com.google.android.gms.maps", fuVarP, true);
        D = bd.c("BugFixes__use_clientline_without_accumulated_distance_propagation", true, "com.google.android.gms.maps", fuVarP, true);
        E = bd.c("BugFixes__use_consolidated_camera", false, "com.google.android.gms.maps", fuVarP, true);
        F = bd.c("BugFixes__use_label_point_for_poi", false, "com.google.android.gms.maps", fuVarP, true);
        G = bd.c("BugFixes__use_locally_scoped_reference_for_camera_move_listener", false, "com.google.android.gms.maps", fuVarP, true);
        H = bd.c("BugFixes__use_null_checks_in_map_fragment_delegate", false, "com.google.android.gms.maps", fuVarP, true);
        I = bd.c("BugFixes__use_zwieback_cookie_manager", true, "com.google.android.gms.maps", fuVarP, true);
        J = bd.c("BugFixes__verbalize_info_window_content_only_for_accessibility_marker", true, "com.google.android.gms.maps", fuVarP, true);
        K = bd.c("BugFixes__zoom_buttons_use_api_reason", false, "com.google.android.gms.maps", fuVarP, true);
        L = bd.c("BugFixes__zoom_clamping_simplification_fix", true, "com.google.android.gms.maps", fuVarP, true);
        M = bd.c("BugFixes__zoom_rotate_smooth_exhaust_fix", true, "com.google.android.gms.maps", fuVarP, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean A() {
        return ((Boolean) L.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean B() {
        return ((Boolean) M.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final void C() {
        ((Boolean) f18238d.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final void D() {
        ((Boolean) f18241g.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final void E() {
        ((Boolean) f18248n.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final void F() {
        ((Boolean) f18252r.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final void G() {
        ((Boolean) f18254t.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final void H() {
        ((Boolean) f18256v.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final void I() {
        ((Boolean) f18258x.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final void J() {
        ((Boolean) A.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final void K() {
        ((Boolean) C.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final void L() {
        ((Boolean) F.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final void M() {
        ((Boolean) G.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean a() {
        return ((Boolean) f18235a.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean b() {
        return ((Boolean) f18236b.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean c() {
        return ((Boolean) f18237c.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean d() {
        return ((Boolean) f18239e.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean e() {
        return ((Boolean) f18240f.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean f() {
        return ((Boolean) f18242h.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean g() {
        return ((Boolean) f18243i.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean h() {
        return ((Boolean) f18244j.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean i() {
        return ((Boolean) f18245k.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean j() {
        return ((Boolean) f18246l.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean k() {
        return ((Boolean) f18247m.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean l() {
        return ((Boolean) f18249o.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean m() {
        return ((Boolean) f18250p.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean n() {
        return ((Boolean) f18251q.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean o() {
        return ((Boolean) f18253s.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean p() {
        return ((Boolean) f18255u.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean q() {
        return ((Boolean) f18257w.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean r() {
        return ((Boolean) f18259y.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean s() {
        return ((Boolean) f18260z.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean t() {
        return ((Boolean) B.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean u() {
        return ((Boolean) D.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean v() {
        return ((Boolean) E.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean w() {
        return ((Boolean) H.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean x() {
        return ((Boolean) I.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean y() {
        return ((Boolean) J.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.e
    public final boolean z() {
        return ((Boolean) K.a()).booleanValue();
    }
}
