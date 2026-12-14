package net.easyconn.carman.common.base.mirror;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.Vector;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f54511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Stack f54512b = new Stack();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f54513c = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f54514b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Bundle f54515f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ int f54516g0;

        /* JADX INFO: renamed from: net.easyconn.carman.common.base.mirror.q$a$a, reason: collision with other inner class name */
        class C0281a extends d {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f54518b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ Stack f54519f0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0281a(f fVar, Stack stack) {
                super(null);
                this.f54518b = fVar;
                this.f54519f0 = stack;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void b(f fVar, f fVar2, Stack stack) {
                if (fVar != null) {
                    if (fVar2.goneTop()) {
                        fVar.gone();
                        if (stack.size() > 0) {
                            Iterator it = stack.iterator();
                            while (it.hasNext()) {
                                ((f) it.next()).gone();
                            }
                        }
                    }
                    fVar.onPause();
                } else {
                    if (fVar2.goneTop()) {
                        q.this.f54511a.g();
                    }
                    q.this.f54511a.l(fVar2);
                }
                fVar2.onResume();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                a.this.f54514b.mView.removeOnAttachStateChangeListener(this);
                a.this.f54514b.onPostCreate();
                q.this.f54511a.i(a.this.f54514b);
                final f fVar = this.f54518b;
                final f fVar2 = a.this.f54514b;
                final Stack stack = this.f54519f0;
                Runnable runnable = new Runnable() { // from class: net.easyconn.carman.common.base.mirror.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54507b.b(fVar, fVar2, stack);
                    }
                };
                a.this.f54514b.getEnterAnim();
                runnable.run();
            }
        }

        a(f fVar, Bundle bundle, int i7) {
            this.f54514b = fVar;
            this.f54515f0 = bundle;
            this.f54516g0 = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (h.class) {
                try {
                    try {
                        L.cd("LayerManagerImpl", "[add] layer：" + this.f54514b.TAG() + " mHost:" + q.this.f54511a);
                        Stack stackQ = q.this.q();
                        f fVar = stackQ.size() > 0 ? (f) stackQ.pop() : null;
                        this.f54514b.mHost = q.this.f54511a;
                        this.f54514b.mContainer = q.this.f54511a.c(this.f54514b.containerId());
                        this.f54514b.onAttach();
                        f fVar2 = this.f54514b;
                        fVar2.arguments = this.f54515f0;
                        fVar2.requestCode = this.f54516g0;
                        fVar2.mView = fVar2.onCreateView(LayoutInflater.from(q.this.f54511a.d()), this.f54514b.mContainer);
                        this.f54514b.mView.setClickable(q.this.f54511a.b());
                        this.f54514b.mView.addOnAttachStateChangeListener(new C0281a(fVar, stackQ));
                        q.this.f54512b.push(this.f54514b);
                        f fVar3 = this.f54514b;
                        fVar3.onViewCreate(fVar3.mView);
                        f fVar4 = this.f54514b;
                        fVar4.mContainer.addView(fVar4.mView);
                    } catch (Exception e7) {
                        L.e("LayerManagerImpl", e7);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f54521b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Bundle f54522f0;

        class a extends d {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f54524b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f fVar) {
                super(null);
                this.f54524b = fVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void b(f fVar, f fVar2) {
                fVar.mView.setVisibility(8);
                q.this.f54512b.remove(fVar);
                fVar.onPause();
                fVar.onDestroy();
                fVar2.onResume();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                b.this.f54521b.mView.removeOnAttachStateChangeListener(this);
                b.this.f54521b.onPostCreate();
                q.this.f54511a.i(b.this.f54521b);
                final f fVar = this.f54524b;
                final f fVar2 = b.this.f54521b;
                Runnable runnable = new Runnable() { // from class: net.easyconn.carman.common.base.mirror.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54531b.b(fVar, fVar2);
                    }
                };
                b.this.f54521b.getEnterAnim();
                runnable.run();
            }
        }

        b(f fVar, Bundle bundle) {
            this.f54521b = fVar;
            this.f54522f0 = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVarS = q.this.s();
            if (fVarS == null) {
                q.this.l(this.f54521b, this.f54522f0);
                return;
            }
            L.cd("LayerManagerImpl", "[replace] layer：" + this.f54521b.TAG() + " mHost:" + q.this.f54511a);
            try {
                this.f54521b.mHost = q.this.f54511a;
                this.f54521b.mContainer = q.this.f54511a.c(this.f54521b.containerId());
                this.f54521b.onAttach();
                f fVar = this.f54521b;
                fVar.arguments = this.f54522f0;
                fVar.mView = fVar.onCreateView(LayoutInflater.from(q.this.f54511a.d()), this.f54521b.mContainer);
                this.f54521b.mView.setClickable(q.this.f54511a.b());
                this.f54521b.mView.addOnAttachStateChangeListener(new a(fVarS));
                q.this.f54512b.push(this.f54521b);
                f fVar2 = this.f54521b;
                fVar2.onViewCreate(fVar2.mView);
                f fVar3 = this.f54521b;
                fVar3.mContainer.addView(fVar3.mView);
            } catch (Exception e7) {
                L.e("LayerManagerImpl", e7);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f54526b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Bundle f54527f0;

        class a extends d {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Stack f54529b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Stack stack) {
                super(null);
                this.f54529b = stack;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void b(Stack stack, f fVar) {
                if (stack.size() > 0) {
                    do {
                        f fVar2 = (f) stack.pop();
                        fVar2.mView.setVisibility(8);
                        q.this.f54512b.remove(fVar2);
                        fVar2.onPause();
                        fVar2.onDestroy();
                    } while (stack.size() > 0);
                } else {
                    q.this.f54511a.l(fVar);
                }
                if (fVar.goneTop()) {
                    q.this.f54511a.g();
                } else {
                    q.this.f54511a.n();
                }
                fVar.onResume();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                c.this.f54526b.mView.removeOnAttachStateChangeListener(this);
                c.this.f54526b.onPostCreate();
                q.this.f54511a.i(c.this.f54526b);
                final Stack stack = this.f54529b;
                final f fVar = c.this.f54526b;
                Runnable runnable = new Runnable() { // from class: net.easyconn.carman.common.base.mirror.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54534b.b(stack, fVar);
                    }
                };
                c.this.f54526b.getEnterAnim();
                runnable.run();
            }
        }

        c(f fVar, Bundle bundle) {
            this.f54526b = fVar;
            this.f54527f0 = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (h.class) {
                try {
                    Stack stack = new Stack();
                    stack.addAll(q.this.f54512b);
                    L.cd("LayerManagerImpl", "[replaceAll] layer：" + this.f54526b.TAG() + " mHost:" + q.this.f54511a);
                    this.f54526b.mHost = q.this.f54511a;
                    this.f54526b.mContainer = q.this.f54511a.c(this.f54526b.containerId());
                    this.f54526b.onAttach();
                    f fVar = this.f54526b;
                    fVar.arguments = this.f54527f0;
                    fVar.mView = fVar.onCreateView(LayoutInflater.from(q.this.f54511a.d()), this.f54526b.mContainer);
                    this.f54526b.mView.setClickable(q.this.f54511a.b());
                    this.f54526b.mView.addOnAttachStateChangeListener(new a(stack));
                    q.this.f54512b.push(this.f54526b);
                    f fVar2 = this.f54526b;
                    fVar2.onViewCreate(fVar2.mView);
                    f fVar3 = this.f54526b;
                    fVar3.mContainer.addView(fVar3.mView);
                } catch (Exception e7) {
                    L.e("LayerManagerImpl", e7);
                }
            }
        }
    }

    private static class d implements View.OnAttachStateChangeListener {
        private d() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    public q(g gVar) {
        this.f54511a = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(String str) {
        for (f fVar : this.f54512b) {
            if ((fVar instanceof net.easyconn.carman.common.base.mirror.b) && str.equals(fVar.TAG())) {
                this.f54512b.remove(fVar);
                if (this.f54512b.size() <= 0) {
                    this.f54511a.n();
                }
                fVar.mView.setVisibility(8);
                fVar.onPause();
                fVar.onDestroy();
                f fVarS = s();
                if (fVarS != null) {
                    fVarS.onResume();
                } else {
                    this.f54511a.m(fVar);
                }
                f fVarT = t();
                if (fVarT != null) {
                    fVarT.visible();
                    return;
                } else {
                    this.f54511a.n();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void y(String str) {
        f fVarS = s();
        if (fVarS == null || TextUtils.equals(str, fVarS.TAG())) {
            return;
        }
        this.f54512b.pop();
        f fVarS2 = s();
        if (fVarS2 != null) {
            fVarS2.visible();
        } else {
            this.f54511a.n();
        }
        fVarS.mView.setVisibility(8);
        int i7 = fVarS.requestCode;
        int i8 = fVarS.resultCode;
        Bundle bundle = fVarS.result;
        fVarS.onPause();
        fVarS.onDestroy();
        this.f54511a.j(fVarS);
        if (fVarS2 == null) {
            if (i7 != Integer.MAX_VALUE && i8 != Integer.MAX_VALUE) {
                this.f54511a.k(i7, i8, bundle);
            }
            this.f54511a.m(fVarS);
        } else {
            if (i7 != Integer.MAX_VALUE && i8 != Integer.MAX_VALUE) {
                fVarS2.onLayerResult(i7, i8, bundle);
            }
            fVarS2.onResume();
        }
        y(str);
    }

    private void P(Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            this.f54513c.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Stack q() {
        Stack stack = new Stack();
        if (this.f54512b.size() > 0) {
            stack.addAll(this.f54512b);
        }
        return stack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(y1.a aVar, f fVar, f fVar2) {
        int i7 = fVar.requestCode;
        int i8 = fVar.resultCode;
        Bundle bundle = fVar.result;
        fVar.onPause();
        fVar.onDestroy();
        this.f54511a.j(fVar);
        L.d("LayerManagerImpl", "[pop] currentTop: " + fVar2 + " mHost: " + this.f54511a);
        if (fVar2 == null) {
            if (i7 != Integer.MAX_VALUE && i8 != Integer.MAX_VALUE) {
                this.f54511a.k(i7, i8, bundle);
            }
            this.f54511a.m(fVar);
            return;
        }
        if (i7 != Integer.MAX_VALUE && i8 != Integer.MAX_VALUE) {
            fVar2.onLayerResult(i7, i8, bundle);
        }
        fVar2.onResume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        synchronized (h.class) {
            try {
                final f fVarS = s();
                L.cd("LayerManagerImpl", "[pop] top: " + fVarS);
                if (fVarS != null) {
                    this.f54512b.pop();
                    Stack stackQ = q();
                    final y1.a aVar = null;
                    final f fVar = stackQ.size() > 0 ? (f) stackQ.pop() : null;
                    if (fVar != null) {
                        fVar.visible();
                        f fVar2 = fVar;
                        while (stackQ.size() > 0 && !fVar2.goneTop()) {
                            fVar2 = (f) stackQ.pop();
                            fVar2.visible();
                        }
                    } else {
                        this.f54511a.n();
                    }
                    fVarS.getExitAnim();
                    Runnable runnable = new Runnable(aVar, fVarS, fVar) { // from class: net.easyconn.carman.common.base.mirror.n

                        /* JADX INFO: renamed from: f0, reason: collision with root package name */
                        public final /* synthetic */ f f54504f0;

                        /* JADX INFO: renamed from: g0, reason: collision with root package name */
                        public final /* synthetic */ f f54505g0;

                        {
                            this.f54504f0 = fVarS;
                            this.f54505g0 = fVar;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f54503b.u(null, this.f54504f0, this.f54505g0);
                        }
                    };
                    fVarS.mView.setVisibility(8);
                    runnable.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        synchronized (h.class) {
            try {
                int size = this.f54512b.size();
                L.cd("LayerManagerImpl", "[popAll] size：" + size);
                if (size > 0) {
                    this.f54511a.n();
                    Vector vector = new Vector(this.f54512b);
                    this.f54512b.clear();
                    f fVar = (f) vector.get(0);
                    for (int size2 = vector.size() - 1; size2 >= 0; size2--) {
                        f fVar2 = (f) vector.get(size2);
                        fVar2.mView.setVisibility(8);
                        fVar2.onPause();
                        fVar2.onDestroy();
                        L.d("LayerManagerImpl", String.format("[popAll] %s mContainer.childCount: %s", fVar2.TAG(), Integer.valueOf(fVar2.mContainer.getChildCount())));
                    }
                    this.f54511a.j(fVar);
                    this.f54511a.m(fVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(f fVar) {
        this.f54512b.remove(fVar);
        if (this.f54512b.size() <= 0) {
            this.f54511a.n();
        }
        fVar.mView.setVisibility(8);
        fVar.onPause();
        fVar.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        if (this.f54512b.size() > 0) {
            for (f fVar : new Vector(this.f54512b)) {
                fVar.mView.setVisibility(8);
                fVar.onPause();
                fVar.onDestroy();
            }
            this.f54512b.clear();
        }
    }

    public boolean B() {
        f fVarS = s();
        L.cd("LayerManagerImpl", "[onBackPressed] top: " + fVarS);
        if (fVarS == null) {
            return false;
        }
        if (fVarS.onBackPressed()) {
            return true;
        }
        C();
        return true;
    }

    public void C() {
        P(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f54498b.v();
            }
        });
    }

    public void D() {
        P(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f54493b.w();
            }
        });
    }

    public void E(final f fVar) {
        if (fVar == null) {
            return;
        }
        P(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f54501b.x(fVar);
            }
        });
    }

    public void F(final String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        P(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f54491b.y(str);
            }
        });
    }

    public void G(f fVar) {
        F(fVar.TAG());
    }

    public void I() {
        this.f54511a.h();
    }

    public void J() {
        P(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f54506b.z();
            }
        });
    }

    public void K(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        P(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f54495b.A(str);
            }
        });
    }

    public void L(f fVar) {
        K(fVar.TAG());
    }

    public void M(f fVar, Bundle bundle) {
        P(new b(fVar, bundle));
    }

    public void N(f fVar) {
        O(fVar, null);
    }

    public void O(f fVar, Bundle bundle) {
        P(new c(fVar, bundle));
    }

    public void k(f fVar) {
        l(fVar, null);
    }

    public void l(f fVar, Bundle bundle) {
        m(fVar, bundle, Integer.MAX_VALUE);
    }

    public void m(f fVar, Bundle bundle, int i7) {
        P(new a(fVar, bundle, i7));
    }

    public void n() {
        this.f54511a.a();
    }

    public f o(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (f fVar : this.f54512b) {
            if ((fVar instanceof net.easyconn.carman.common.base.mirror.b) && str.equals(fVar.TAG())) {
                return fVar;
            }
        }
        return null;
    }

    public List p() {
        if (this.f54512b.size() > 0) {
            return new ArrayList(this.f54512b);
        }
        return null;
    }

    public int r() {
        return this.f54512b.size();
    }

    public f s() {
        if (this.f54512b.size() > 0) {
            return (f) this.f54512b.peek();
        }
        return null;
    }

    public f t() {
        if (this.f54512b.size() <= 0) {
            return null;
        }
        for (int size = this.f54512b.size() - 1; size >= 0; size--) {
            f fVar = (f) this.f54512b.get(size);
            if (!(fVar instanceof net.easyconn.carman.common.base.mirror.b) || (!"SlideSpeechLayer".equals(fVar.TAG()) && !"SpeechLayer".equals(fVar.TAG()))) {
                return fVar;
            }
        }
        return null;
    }
}
