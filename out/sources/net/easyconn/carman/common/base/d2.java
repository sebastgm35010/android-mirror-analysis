package net.easyconn.carman.common.base;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d2 extends c2 {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f54232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f54233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f54234c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f54235d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f54236e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View.OnClickListener f54237f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private View.OnClickListener f54238g;

        /* JADX INFO: renamed from: net.easyconn.carman.common.base.d2$a$a, reason: collision with other inner class name */
        class DialogC0279a extends d2 {
            DialogC0279a(Context context) {
                super(context);
            }

            @Override // net.easyconn.carman.common.base.c2
            protected String c() {
                return a.this.f54236e;
            }

            @Override // net.easyconn.carman.common.base.c2
            protected String d() {
                return a.this.f54234c;
            }

            @Override // net.easyconn.carman.common.base.c2
            protected String e() {
                return a.this.f54235d;
            }

            @Override // net.easyconn.carman.common.base.c2
            protected String f() {
                return a.this.f54233b;
            }
        }

        public a(Context context) {
            this.f54232a = context;
        }

        public d2 e() {
            DialogC0279a dialogC0279a = new DialogC0279a(this.f54232a);
            dialogC0279a.l(this.f54237f);
            dialogC0279a.k(this.f54238g);
            return dialogC0279a;
        }

        public a f(int i7, View.OnClickListener onClickListener) {
            return g(this.f54232a.getString(i7), onClickListener);
        }

        public a g(String str, View.OnClickListener onClickListener) {
            this.f54236e = str;
            this.f54238g = onClickListener;
            return this;
        }

        public a h(int i7, View.OnClickListener onClickListener) {
            return i(this.f54232a.getString(i7), onClickListener);
        }

        public a i(String str, View.OnClickListener onClickListener) {
            this.f54235d = str;
            this.f54237f = onClickListener;
            return this;
        }

        public a j(String str) {
            this.f54234c = str;
            return this;
        }

        public a k(int i7) {
            return l(this.f54232a.getString(i7));
        }

        public a l(String str) {
            this.f54233b = str;
            return this;
        }
    }

    public d2(Context context) {
        super(context);
    }
}
