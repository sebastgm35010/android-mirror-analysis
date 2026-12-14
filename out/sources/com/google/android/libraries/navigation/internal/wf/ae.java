package com.google.android.libraries.navigation.internal.wf;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.mapsplatform.turnbyturn.TurnByTurnManager;
import com.google.android.libraries.mapsplatform.turnbyturn.model.NavInfo;
import com.google.android.libraries.mapsplatform.turnbyturn.model.StepInfo;
import com.google.android.libraries.navigation.NavigationUpdatesOptions;
import com.google.android.libraries.navigation.Navigator;

/* JADX INFO: loaded from: classes4.dex */
public final class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Navigator f38240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f38241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.uu.d f38242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gd f38243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Messenger f38244e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public NavigationUpdatesOptions f38246g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public StepInfo[] f38249j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f38250k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TurnByTurnManager f38252m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Navigator.ReroutingListener f38247h = new Navigator.ReroutingListener() { // from class: com.google.android.libraries.navigation.internal.wf.aa
        @Override // com.google.android.libraries.navigation.Navigator.ReroutingListener
        public final void onReroutingRequestedByOffRoute() {
            ae aeVar = this.f38236a;
            if (aeVar.f38245f) {
                NavInfo.Builder builder = NavInfo.builder();
                builder.setNavState(2);
                aeVar.b(builder.build());
            }
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Navigator.RouteChangedListener f38248i = new Navigator.RouteChangedListener() { // from class: com.google.android.libraries.navigation.internal.wf.ab
        @Override // com.google.android.libraries.navigation.Navigator.RouteChangedListener
        public final void onRouteChanged() {
            this.f38237a.f38249j = null;
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ServiceConnection f38251l = new ad(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38245f = false;

    public ae(Navigator navigator, Context context, com.google.android.libraries.navigation.internal.uu.d dVar, gd gdVar) {
        this.f38240a = navigator;
        this.f38241b = context;
        this.f38242c = dVar;
        this.f38243d = gdVar;
    }

    @VisibleForTesting
    final void a() {
        this.f38244e = null;
        this.f38245f = false;
        this.f38250k = 0;
        this.f38249j = null;
        ((com.google.android.libraries.navigation.internal.rm.j) this.f38242c).f34167l = null;
        this.f38240a.removeReroutingListener(this.f38247h);
        this.f38240a.removeRouteChangedListener(this.f38248i);
        this.f38246g = null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(NavInfo navInfo) {
        if (this.f38244e == null || !this.f38245f) {
            return;
        }
        if (this.f38252m == null) {
            this.f38252m = TurnByTurnManager.createInstance();
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = TurnByTurnManager.MSG_NAV_INFO;
        Bundle bundle = new Bundle();
        com.google.android.libraries.navigation.internal.vz.a aVarA = com.google.android.libraries.navigation.internal.vz.a.a();
        bundle.putIntegerArrayList("ni_0", aVarA.f38128c.a(navInfo.getNavState()));
        if (navInfo.getCurrentStep() != null) {
            bundle.putBundle("ni_1", com.google.android.libraries.navigation.internal.vz.d.a(navInfo.getCurrentStep()));
        }
        Bundle[] bundleArr = new Bundle[navInfo.getRemainingSteps().length];
        for (int i7 = 0; i7 < navInfo.getRemainingSteps().length; i7++) {
            bundleArr[i7] = com.google.android.libraries.navigation.internal.vz.d.a(navInfo.getRemainingSteps()[i7]);
        }
        bundle.putParcelableArray("ni_2", bundleArr);
        bundle.putBoolean("ni_3", navInfo.getRouteChanged());
        com.google.android.libraries.navigation.internal.vz.d.c(bundle, "ni_4", navInfo.getTimeToCurrentStepSeconds());
        com.google.android.libraries.navigation.internal.vz.d.c(bundle, "ni_5", navInfo.getDistanceToCurrentStepMeters());
        com.google.android.libraries.navigation.internal.vz.d.c(bundle, "ni_8", navInfo.getTimeToNextDestinationSeconds());
        com.google.android.libraries.navigation.internal.vz.d.c(bundle, "ni_9", navInfo.getDistanceToNextDestinationMeters());
        com.google.android.libraries.navigation.internal.vz.d.c(bundle, "ni_6", navInfo.getTimeToFinalDestinationSeconds());
        com.google.android.libraries.navigation.internal.vz.d.c(bundle, "ni_7", navInfo.getDistanceToFinalDestinationMeters());
        messageObtain.setData(bundle);
        try {
            this.f38244e.send(messageObtain);
        } catch (RemoteException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1934)).p("Could not send nav info to the service.");
        }
    }

    final void c() {
        if (this.f38245f) {
            NavInfo.Builder builder = NavInfo.builder();
            builder.setNavState(3);
            b(builder.build());
        }
    }
}
