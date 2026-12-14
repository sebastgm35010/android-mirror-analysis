package com.google.android.libraries.navigation.internal.aag;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.google.android.libraries.navigation.internal.aad.s;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected h f7038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j f7040c;

    public final void a(Context context, h hVar, boolean z6) {
        this.f7038a = hVar;
        this.f7040c = new j(context, this, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.i
    public final void b(j jVar, boolean z6) {
        this.f7038a.a();
        if (z6) {
            this.f7038a.c(new b(3, jVar));
        } else {
            this.f7038a.c(new b(2, jVar));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aag.i
    public final boolean c(j jVar, boolean z6) {
        if (z6) {
            return true;
        }
        return this.f7038a.c(new b(0, jVar));
    }

    @Override // com.google.android.libraries.navigation.internal.aag.i
    public final boolean d(j jVar, boolean z6) {
        if (z6) {
            return true;
        }
        boolean zC = this.f7038a.c(new b(1, jVar));
        if (zC) {
            this.f7038a.b();
        }
        return zC;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:113:0x0209  */
    /* JADX WARN: Code duplicated, block: B:214:0x044a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4 A[PHI: r3
  0x00b4: PHI (r3v4 int) = (r3v3 int), (r3v3 int), (r3v5 int) binds: [B:43:0x00ad, B:44:0x00af, B:46:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
    public final void e(MotionEvent motionEvent) {
        int pointerCount;
        MotionEvent motionEvent2;
        int pointerCount2;
        j jVar = this.f7040c;
        int action = motionEvent.getAction();
        int i7 = (action >> 8) & 255;
        if (jVar.f7086s) {
            if (jVar.f7071d.isEmpty()) {
                jVar.f(MotionEvent.obtain(motionEvent));
            } else if (action == 1) {
                jVar.e(motionEvent);
                if (i7 == 0) {
                    pointerCount = motionEvent.getPointerCount() - 1;
                } else {
                    pointerCount = 0;
                }
                jVar.f7072e = motionEvent.getX(pointerCount);
                jVar.f7073f = motionEvent.getY(pointerCount);
                if (!jVar.f7085r) {
                    jVar.c();
                }
                jVar.d();
            } else if (action == 2) {
                jVar.e(motionEvent);
                jVar.f(jVar.f7070c);
                if (jVar.f7080m / jVar.f7081n > 0.67f) {
                    boolean zH = false;
                    for (c cVar : jVar.f7071d) {
                        s.c(cVar.f7037b);
                        if (!cVar.f7037b) {
                            throw new IllegalStateException("Gesture is not active: ".concat(cVar.getClass().getName()));
                        }
                        zH |= cVar.h(jVar);
                    }
                    if (zH) {
                        jVar.f7069b = MotionEvent.obtain(motionEvent);
                    }
                }
            } else if (action == 3) {
                if (!jVar.f7085r) {
                    jVar.c();
                }
                jVar.d();
            } else if (action == 6 || action == 262) {
                jVar.e(motionEvent);
                if (i7 == 0) {
                    pointerCount = motionEvent.getPointerCount() - 1;
                } else {
                    pointerCount = 0;
                }
                jVar.f7072e = motionEvent.getX(pointerCount);
                jVar.f7073f = motionEvent.getY(pointerCount);
                if (!jVar.f7085r) {
                    jVar.c();
                }
                jVar.d();
            }
        } else if (action == 5 || action == 261 || action == 0) {
            DisplayMetrics displayMetrics = jVar.f7068a.getResources().getDisplayMetrics();
            float f7 = displayMetrics.widthPixels;
            float f8 = jVar.f7082o;
            jVar.f7083p = f7 - f8;
            jVar.f7084q = displayMetrics.heightPixels - f8;
            jVar.d();
            jVar.f7069b = MotionEvent.obtain(motionEvent);
            jVar.e(motionEvent);
            float f9 = jVar.f7082o;
            float f10 = jVar.f7083p;
            float f11 = jVar.f7084q;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float fA = j.a(motionEvent, motionEvent.getPointerCount() - 1);
            float fB = j.b(motionEvent, motionEvent.getPointerCount() - 1);
            boolean z6 = rawX < f9 || rawY < f9 || rawX > f10 || rawY > f11;
            boolean z7 = fA < f9 || fB < f9 || fA > f10 || fB > f11;
            if (z6 && z7) {
                jVar.f7072e = -1.0f;
                jVar.f7073f = -1.0f;
                jVar.f7085r = true;
            } else if (z6) {
                jVar.f7072e = motionEvent.getX(motionEvent.getPointerCount() - 1);
                jVar.f7073f = motionEvent.getY(motionEvent.getPointerCount() - 1);
                jVar.f7085r = true;
            } else if (z7) {
                jVar.f7072e = motionEvent.getX(0);
                jVar.f7073f = motionEvent.getY(0);
                jVar.f7085r = true;
            } else {
                jVar.f7086s = true;
            }
        } else if (action != 2) {
            if (action != 6 || action == 262) {
                if (jVar.f7085r) {
                    if (i7 == 0) {
                        pointerCount2 = motionEvent.getPointerCount() - 1;
                    } else {
                        pointerCount2 = 0;
                    }
                    jVar.f7072e = motionEvent.getX(pointerCount2);
                    jVar.f7073f = motionEvent.getY(pointerCount2);
                }
            } else if (action == 1) {
                action = 1;
                if (jVar.f7085r) {
                    if (i7 == 0) {
                        pointerCount2 = motionEvent.getPointerCount() - 1;
                    } else {
                        pointerCount2 = 0;
                    }
                    jVar.f7072e = motionEvent.getX(pointerCount2);
                    jVar.f7073f = motionEvent.getY(pointerCount2);
                }
            }
        } else if (jVar.f7085r) {
            float f12 = jVar.f7082o;
            float f13 = jVar.f7083p;
            float f14 = jVar.f7084q;
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            float fA2 = j.a(motionEvent, motionEvent.getPointerCount() - 1);
            float fB2 = j.b(motionEvent, motionEvent.getPointerCount() - 1);
            boolean z8 = rawX2 < f12 || rawY2 < f12 || rawX2 > f13 || rawY2 > f14;
            boolean z9 = fA2 < f12 || fB2 < f12 || fA2 > f13 || fB2 > f14;
            if (z8 && z9) {
                jVar.f7072e = -1.0f;
                jVar.f7073f = -1.0f;
            } else if (z8) {
                jVar.f7072e = motionEvent.getX(motionEvent.getPointerCount() - 1);
                jVar.f7073f = motionEvent.getY(motionEvent.getPointerCount() - 1);
            } else if (z9) {
                jVar.f7072e = motionEvent.getX(0);
                jVar.f7073f = motionEvent.getY(0);
            } else {
                jVar.f7085r = false;
                jVar.f7086s = true;
            }
            action = 2;
        } else {
            action = 2;
            if (action != 6) {
                if (jVar.f7085r) {
                    if (i7 == 0) {
                        pointerCount2 = motionEvent.getPointerCount() - 1;
                    } else {
                        pointerCount2 = 0;
                    }
                    jVar.f7072e = motionEvent.getX(pointerCount2);
                    jVar.f7073f = motionEvent.getY(pointerCount2);
                }
            } else if (jVar.f7085r) {
                if (i7 == 0) {
                    pointerCount2 = motionEvent.getPointerCount() - 1;
                } else {
                    pointerCount2 = 0;
                }
                jVar.f7072e = motionEvent.getX(pointerCount2);
                jVar.f7073f = motionEvent.getY(pointerCount2);
            }
        }
        f fVar = jVar.f7087t;
        int action2 = motionEvent.getAction();
        if (fVar.f7065x == null) {
            fVar.f7065x = VelocityTracker.obtain();
        }
        fVar.f7065x.addMovement(motionEvent);
        int i8 = action2 & 255;
        boolean z10 = i8 == 6;
        int actionIndex = z10 ? motionEvent.getActionIndex() : -1;
        int pointerCount3 = motionEvent.getPointerCount();
        float x6 = 0.0f;
        float y6 = 0.0f;
        for (int i9 = 0; i9 < pointerCount3; i9++) {
            if (actionIndex != i9) {
                x6 += motionEvent.getX(i9);
                y6 += motionEvent.getY(i9);
            }
        }
        float f15 = z10 ? pointerCount3 - 1 : pointerCount3;
        float f16 = x6 / f15;
        float f17 = y6 / f15;
        if (i8 == 0) {
            if (fVar.f7052k != null) {
                boolean zHasMessages = fVar.f7050i.hasMessages(3);
                if (zHasMessages) {
                    fVar.f7050i.removeMessages(3);
                }
                MotionEvent motionEvent3 = fVar.f7057p;
                if (motionEvent3 == null || (motionEvent2 = fVar.f7058q) == null || !zHasMessages || !fVar.f7056o || motionEvent.getEventTime() - motionEvent2.getEventTime() > f.f7044c) {
                    fVar.f7050i.sendEmptyMessageDelayed(3, f.f7044c);
                } else {
                    int x7 = (int) motionEvent3.getX();
                    int x8 = (int) motionEvent.getX();
                    int y7 = ((int) motionEvent3.getY()) - ((int) motionEvent.getY());
                    int i10 = x7 - x8;
                    if ((i10 * i10) + (y7 * y7) < fVar.f7047f) {
                        fVar.f7059r = true;
                        fVar.f7052k.onDoubleTap(fVar.f7057p);
                        fVar.f7052k.onDoubleTapEvent(motionEvent);
                    } else {
                        fVar.f7050i.sendEmptyMessageDelayed(3, f.f7044c);
                    }
                }
            }
            fVar.f7060s = f16;
            fVar.f7062u = f16;
            fVar.f7061t = f17;
            fVar.f7063v = f17;
            MotionEvent motionEvent4 = fVar.f7057p;
            if (motionEvent4 != null) {
                motionEvent4.recycle();
            }
            fVar.f7057p = MotionEvent.obtain(motionEvent);
            fVar.f7055n = true;
            fVar.f7056o = true;
            fVar.f7053l = true;
            fVar.f7054m = false;
            if (fVar.f7064w) {
                fVar.f7050i.removeMessages(2);
                fVar.f7050i.sendEmptyMessageAtTime(2, fVar.f7057p.getDownTime() + ((long) f.f7043b) + ((long) f.f7042a));
            }
            fVar.f7050i.sendEmptyMessageAtTime(1, fVar.f7057p.getDownTime() + ((long) f.f7043b));
            fVar.f7051j.onDown(motionEvent);
        } else if (i8 == 1) {
            fVar.f7053l = false;
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            if (fVar.f7059r) {
                fVar.f7052k.onDoubleTapEvent(motionEvent);
            } else if (fVar.f7054m) {
                fVar.f7050i.removeMessages(3);
                fVar.f7054m = false;
                fVar.f7051j.onSingleTapUp(motionEvent);
            } else if (fVar.f7055n) {
                fVar.f7051j.onSingleTapUp(motionEvent);
            } else {
                VelocityTracker velocityTracker = fVar.f7065x;
                int pointerId = motionEvent.getPointerId(0);
                velocityTracker.computeCurrentVelocity(1000, fVar.f7049h);
                float yVelocity = velocityTracker.getYVelocity(pointerId);
                float xVelocity = velocityTracker.getXVelocity(pointerId);
                float fAbs = Math.abs(yVelocity);
                float f18 = fVar.f7048g;
                if (fAbs > f18 || Math.abs(xVelocity) > f18) {
                    fVar.f7051j.onFling(fVar.f7057p, motionEvent, xVelocity, yVelocity);
                }
            }
            MotionEvent motionEvent5 = fVar.f7058q;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            fVar.f7058q = motionEventObtain;
            VelocityTracker velocityTracker2 = fVar.f7065x;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                fVar.f7065x = null;
            }
            fVar.f7059r = false;
            fVar.f7050i.removeMessages(1);
            fVar.f7050i.removeMessages(2);
        } else if (i8 == 2) {
            float f19 = fVar.f7060s - f16;
            float f20 = fVar.f7061t - f17;
            if (fVar.f7059r) {
                fVar.f7052k.onDoubleTapEvent(motionEvent);
            } else if (fVar.f7055n) {
                float f21 = f16 - fVar.f7062u;
                int i11 = (int) (f17 - fVar.f7063v);
                int i12 = (int) f21;
                int i13 = (i12 * i12) + (i11 * i11);
                if (i13 > fVar.f7045d) {
                    fVar.f7051j.onScroll(fVar.f7057p, motionEvent, f19, f20);
                    fVar.f7060s = f16;
                    fVar.f7061t = f17;
                    fVar.f7055n = false;
                    fVar.f7050i.removeMessages(3);
                    fVar.f7050i.removeMessages(1);
                    fVar.f7050i.removeMessages(2);
                }
                if (i13 > fVar.f7046e) {
                    fVar.f7056o = false;
                }
            } else if (Math.abs(f19) >= 1.0f || Math.abs(f20) >= 1.0f) {
                fVar.f7051j.onScroll(fVar.f7057p, motionEvent, f19, f20);
                fVar.f7060s = f16;
                fVar.f7061t = f17;
            }
        } else if (i8 == 3) {
            fVar.f7050i.removeMessages(1);
            fVar.f7050i.removeMessages(2);
            fVar.f7050i.removeMessages(3);
            fVar.f7065x.recycle();
            fVar.f7065x = null;
            fVar.f7059r = false;
            fVar.f7053l = false;
            fVar.f7055n = false;
            fVar.f7056o = false;
            if (fVar.f7054m) {
                fVar.f7054m = false;
            }
        } else if (i8 == 5) {
            fVar.f7060s = f16;
            fVar.f7062u = f16;
            fVar.f7061t = f17;
            fVar.f7063v = f17;
            fVar.f7050i.removeMessages(1);
            fVar.f7050i.removeMessages(2);
            fVar.f7050i.removeMessages(3);
            fVar.f7059r = false;
            fVar.f7055n = false;
            fVar.f7056o = false;
            if (fVar.f7054m) {
                fVar.f7054m = false;
            }
        } else if (i8 == 6) {
            fVar.f7060s = f16;
            fVar.f7062u = f16;
            fVar.f7061t = f17;
            fVar.f7063v = f17;
            fVar.f7065x.computeCurrentVelocity(1000, fVar.f7049h);
            int actionIndex2 = motionEvent.getActionIndex();
            int pointerId2 = motionEvent.getPointerId(actionIndex2);
            float xVelocity2 = fVar.f7065x.getXVelocity(pointerId2);
            float yVelocity2 = fVar.f7065x.getYVelocity(pointerId2);
            for (int i14 = 0; i14 < pointerCount3; i14++) {
                if (i14 != actionIndex2) {
                    int pointerId3 = motionEvent.getPointerId(i14);
                    if ((fVar.f7065x.getXVelocity(pointerId3) * xVelocity2) + (fVar.f7065x.getYVelocity(pointerId3) * yVelocity2) < 0.0f) {
                        fVar.f7065x.clear();
                        break;
                    }
                }
            }
        }
        if (action == 3 || action == 1) {
            ((d) jVar.f7088u).f7038a.f();
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        return this.f7038a.onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return this.f7038a.onDoubleTapEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f7038a.onDown(motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f7, float f8) {
        return this.f7038a.onFling(motionEvent, motionEvent2, f7, f8);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        this.f7038a.onLongPress(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f7, float f8) {
        return !this.f7039b && this.f7038a.onScroll(motionEvent, motionEvent2, f7, f8);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        this.f7038a.onShowPress(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return this.f7038a.onSingleTapConfirmed(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f7038a.onSingleTapUp(motionEvent);
    }
}
