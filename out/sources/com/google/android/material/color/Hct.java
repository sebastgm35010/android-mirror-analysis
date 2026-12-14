package com.google.android.material.color;

/* JADX INFO: loaded from: classes5.dex */
final class Hct {
    private static final float CHROMA_SEARCH_ENDPOINT = 0.4f;
    private static final float DE_MAX = 1.0f;
    private static final float DE_MAX_ERROR = 1.0E-9f;
    private static final float DL_MAX = 0.2f;
    private static final float LIGHTNESS_SEARCH_ENDPOINT = 0.01f;
    private float chroma;
    private float hue;
    private float tone;

    private Hct(float f7, float f8, float f9) {
        setInternalState(gamutMap(f7, f8, f9));
    }

    private static Cam16 findCamByJ(float f7, float f8, float f9) {
        float f10 = 100.0f;
        float f11 = 1000.0f;
        float f12 = 0.0f;
        Cam16 cam16 = null;
        float f13 = 1000.0f;
        while (Math.abs(f12 - f10) > LIGHTNESS_SEARCH_ENDPOINT) {
            float f14 = ((f10 - f12) / 2.0f) + f12;
            int i7 = Cam16.fromJch(f14, f8, f7).getInt();
            float fLstarFromInt = ColorUtils.lstarFromInt(i7);
            float fAbs = Math.abs(f9 - fLstarFromInt);
            if (fAbs < 0.2f) {
                Cam16 cam16FromInt = Cam16.fromInt(i7);
                float fDistance = cam16FromInt.distance(Cam16.fromJch(cam16FromInt.getJ(), cam16FromInt.getChroma(), f7));
                if (fDistance <= 1.0f && fDistance <= f11) {
                    cam16 = cam16FromInt;
                    f13 = fAbs;
                    f11 = fDistance;
                }
            }
            if (f13 == 0.0f && f11 < DE_MAX_ERROR) {
                break;
            }
            if (fLstarFromInt < f9) {
                f12 = f14;
            } else {
                f10 = f14;
            }
        }
        return cam16;
    }

    public static Hct from(float f7, float f8, float f9) {
        return new Hct(f7, f8, f9);
    }

    public static Hct fromInt(int i7) {
        Cam16 cam16FromInt = Cam16.fromInt(i7);
        return new Hct(cam16FromInt.getHue(), cam16FromInt.getChroma(), ColorUtils.lstarFromInt(i7));
    }

    private static int gamutMap(float f7, float f8, float f9) {
        return gamutMapInViewingConditions(f7, f8, f9, ViewingConditions.DEFAULT);
    }

    static int gamutMapInViewingConditions(float f7, float f8, float f9, ViewingConditions viewingConditions) {
        if (f8 < 1.0d || Math.round(f9) <= 0.0d || Math.round(f9) >= 100.0d) {
            return ColorUtils.intFromLstar(f9);
        }
        float fSanitizeDegrees = MathUtils.sanitizeDegrees(f7);
        Cam16 cam16 = null;
        boolean z6 = true;
        float f10 = 0.0f;
        float f11 = f8;
        while (Math.abs(f10 - f8) >= CHROMA_SEARCH_ENDPOINT) {
            Cam16 cam16FindCamByJ = findCamByJ(fSanitizeDegrees, f11, f9);
            if (!z6) {
                if (cam16FindCamByJ == null) {
                    f8 = f11;
                } else {
                    f10 = f11;
                    cam16 = cam16FindCamByJ;
                }
                f11 = ((f8 - f10) / 2.0f) + f10;
            } else {
                if (cam16FindCamByJ != null) {
                    return cam16FindCamByJ.viewed(viewingConditions);
                }
                f11 = ((f8 - f10) / 2.0f) + f10;
                z6 = false;
            }
        }
        return cam16 == null ? ColorUtils.intFromLstar(f9) : cam16.viewed(viewingConditions);
    }

    private void setInternalState(int i7) {
        Cam16 cam16FromInt = Cam16.fromInt(i7);
        float fLstarFromInt = ColorUtils.lstarFromInt(i7);
        this.hue = cam16FromInt.getHue();
        this.chroma = cam16FromInt.getChroma();
        this.tone = fLstarFromInt;
    }

    public float getChroma() {
        return this.chroma;
    }

    public float getHue() {
        return this.hue;
    }

    public float getTone() {
        return this.tone;
    }

    public void setChroma(float f7) {
        setInternalState(gamutMap(this.hue, f7, this.tone));
    }

    public void setHue(float f7) {
        setInternalState(gamutMap(MathUtils.sanitizeDegrees(f7), this.chroma, this.tone));
    }

    public void setTone(float f7) {
        setInternalState(gamutMap(this.hue, this.chroma, f7));
    }

    public int toInt() {
        return gamutMap(this.hue, this.chroma, this.tone);
    }
}
