package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.aaf.bi;
import com.google.android.libraries.navigation.internal.aaf.ch;
import com.google.android.libraries.navigation.internal.aaf.cl;
import com.google.android.libraries.navigation.internal.lq.cp;

/* JADX INFO: loaded from: classes3.dex */
public final class UiSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cp f3306a;

    public UiSettings(cp cpVar) {
        this.f3306a = cpVar;
    }

    public boolean isCompassEnabled() {
        try {
            try {
                return ((ch) this.f3306a).f6401a.f6423m;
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
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isIndoorLevelPickerEnabled() {
        try {
            cl clVar = ((ch) this.f3306a).f6401a;
            try {
                clVar.f6417g.a();
                return clVar.f6424n;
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
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isMapToolbarEnabled() {
        try {
            cl clVar = ((ch) this.f3306a).f6401a;
            try {
                clVar.f6417g.a();
                return clVar.f6416f.f6220j.f6603b;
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
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isMyLocationButtonEnabled() {
        try {
            try {
                return ((ch) this.f3306a).f6401a.f6414d.f6693g;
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
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isRotateGesturesEnabled() {
        try {
            try {
                return ((ch) this.f3306a).f6401a.f6412b.M();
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
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isScrollGesturesEnabled() {
        try {
            return this.f3306a.au();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isScrollGesturesEnabledDuringRotateOrZoom() {
        try {
            return this.f3306a.au();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isTiltGesturesEnabled() {
        try {
            try {
                return ((ch) this.f3306a).f6401a.f6412b.O();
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
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isZoomControlsEnabled() {
        try {
            try {
                return ((ch) this.f3306a).f6401a.f6422l;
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
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isZoomGesturesEnabled() {
        try {
            try {
                return ((ch) this.f3306a).f6401a.f6412b.P();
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
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setAllGesturesEnabled(boolean z6) {
        try {
            this.f3306a.as(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setCompassEnabled(boolean z6) {
        try {
            ((ch) this.f3306a).f6401a.aO(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setIndoorLevelPickerEnabled(boolean z6) {
        try {
            cl clVar = ((ch) this.f3306a).f6401a;
            try {
                clVar.f6417g.a();
                clVar.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_INDOOR_LEVEL_PICKER : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_INDOOR_LEVEL_PICKER);
                boolean z7 = z6 & (!clVar.f6420j) & (!com.google.android.libraries.navigation.internal.aad.e.f6098h);
                if (clVar.f6425o) {
                    clVar.f6416f.f6219i.f6500b.setVisibility(true != z7 ? 8 : 0);
                }
                clVar.f6424n = z7;
            } catch (Throwable th) {
                bi.a(th);
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                if (!(th instanceof Error)) {
                    throw new RuntimeException(th);
                }
                throw ((Error) th);
            }
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setMapToolbarEnabled(boolean z6) {
        try {
            ((ch) this.f3306a).f6401a.aQ(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setMyLocationButtonEnabled(boolean z6) {
        try {
            this.f3306a.at(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setRotateGesturesEnabled(boolean z6) {
        try {
            ((ch) this.f3306a).f6401a.aV(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setScrollGesturesEnabled(boolean z6) {
        try {
            ((ch) this.f3306a).f6401a.aW(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setScrollGesturesEnabledDuringRotateOrZoom(boolean z6) {
        try {
            ((ch) this.f3306a).f6401a.aX(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setTiltGesturesEnabled(boolean z6) {
        try {
            ((ch) this.f3306a).f6401a.aY(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setZoomControlsEnabled(boolean z6) {
        try {
            ((ch) this.f3306a).f6401a.aZ(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setZoomGesturesEnabled(boolean z6) {
        try {
            ((ch) this.f3306a).f6401a.ba(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
