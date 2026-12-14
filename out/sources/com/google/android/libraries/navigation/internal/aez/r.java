package com.google.android.libraries.navigation.internal.aez;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r {
    public static s a(final s sVar, final s sVar2) {
        Objects.requireNonNull(sVar2);
        return new s() { // from class: com.google.android.libraries.navigation.internal.aez.q
            @Override // com.google.android.libraries.navigation.internal.aez.s
            public final /* synthetic */ s a(s sVar3) {
                return r.a(this, sVar3);
            }

            @Override // java.util.function.DoubleConsumer
            public final /* synthetic */ void accept(double d7) {
                r.d(this, d7);
            }

            @Override // java.util.function.Consumer
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                r.g();
                return null;
            }

            @Override // com.google.android.libraries.navigation.internal.aez.s
            public final /* synthetic */ s b(DoubleConsumer doubleConsumer) {
                return r.b(this, doubleConsumer);
            }

            @Override // com.google.android.libraries.navigation.internal.aez.s
            public final void c(float f7) {
                sVar.c(f7);
                sVar2.c(f7);
            }

            @Override // com.google.android.libraries.navigation.internal.aez.s
            public final /* synthetic */ void d(Float f7) {
                r.e(this, f7);
            }

            @Override // java.util.function.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
                d((Float) obj);
            }

            @Override // java.util.function.DoubleConsumer
            public final /* bridge */ /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
                return b(doubleConsumer);
            }
        };
    }

    public static s b(s sVar, final DoubleConsumer doubleConsumer) {
        s sVar2;
        if (doubleConsumer instanceof s) {
            sVar2 = (s) doubleConsumer;
        } else {
            Objects.requireNonNull(doubleConsumer);
            sVar2 = new s() { // from class: com.google.android.libraries.navigation.internal.aez.p
                @Override // com.google.android.libraries.navigation.internal.aez.s
                public final /* synthetic */ s a(s sVar3) {
                    return r.a(this, sVar3);
                }

                @Override // java.util.function.DoubleConsumer
                public final /* synthetic */ void accept(double d7) {
                    r.d(this, d7);
                }

                @Override // java.util.function.Consumer
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    r.g();
                    return null;
                }

                @Override // com.google.android.libraries.navigation.internal.aez.s
                public final /* synthetic */ s b(DoubleConsumer doubleConsumer2) {
                    return r.b(this, doubleConsumer2);
                }

                @Override // com.google.android.libraries.navigation.internal.aez.s
                public final void c(float f7) {
                    doubleConsumer.accept(f7);
                }

                @Override // com.google.android.libraries.navigation.internal.aez.s
                public final /* synthetic */ void d(Float f7) {
                    r.e(this, f7);
                }

                @Override // java.util.function.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj) {
                    d((Float) obj);
                }

                @Override // java.util.function.DoubleConsumer
                public final /* bridge */ /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer2) {
                    return b(doubleConsumer2);
                }
            };
        }
        return sVar.a(sVar2);
    }

    @Deprecated
    public static void d(s sVar, double d7) {
        sVar.c(com.google.android.libraries.navigation.internal.aew.f.b(d7));
    }

    @Deprecated
    public static void e(s sVar, Float f7) {
        sVar.c(f7.floatValue());
    }

    @Deprecated
    public static void g() {
        throw new NoSuchMethodError();
    }
}
