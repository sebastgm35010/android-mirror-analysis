package com.google.android.libraries.navigation.internal.aaf;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends com.google.android.libraries.navigation.internal.lq.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ab f6256a = new ai();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ab f6257b = new aj();

    @Override // com.google.android.libraries.navigation.internal.lq.e
    public final com.google.android.libraries.navigation.internal.lg.l a(CameraPosition cameraPosition) {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(new ao(cameraPosition));
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.e
    public final com.google.android.libraries.navigation.internal.lg.l b(LatLng latLng) {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(new ap(latLng));
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.e
    public final com.google.android.libraries.navigation.internal.lg.l c(LatLngBounds latLngBounds, int i7) {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(new ag(latLngBounds, i7));
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.e
    public final com.google.android.libraries.navigation.internal.lg.l d(LatLngBounds latLngBounds, int i7, int i8, int i9) {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(new ah(latLngBounds, i7, i8, i9));
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.e
    public final com.google.android.libraries.navigation.internal.lg.l e(LatLng latLng, float f7) {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(new aq(latLng, f7));
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.e
    public final com.google.android.libraries.navigation.internal.lg.l f(float f7, float f8) {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(new an(f7, f8));
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.e
    public final com.google.android.libraries.navigation.internal.lg.l g(float f7) {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(new al(f7));
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.e
    public final com.google.android.libraries.navigation.internal.lg.l h(float f7, int i7, int i8) {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(new am(f7, i7, i8));
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.e
    public final com.google.android.libraries.navigation.internal.lg.l i() {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(f6256a);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.e
    public final com.google.android.libraries.navigation.internal.lg.l j() {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(f6257b);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.e
    public final com.google.android.libraries.navigation.internal.lg.l k(float f7) {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(new ak(f7));
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }
}
