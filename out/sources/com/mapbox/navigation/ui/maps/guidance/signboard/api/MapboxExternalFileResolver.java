package com.mapbox.navigation.ui.maps.guidance.signboard.api;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import com.caverock.androidsvg.SVGExternalFileResolver;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J,\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\bH\u0002J&\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/api/MapboxExternalFileResolver;", "Lcom/caverock/androidsvg/SVGExternalFileResolver;", "assetManager", "Landroid/content/res/AssetManager;", "(Landroid/content/res/AssetManager;)V", "getTypeface", "Landroid/graphics/Typeface;", TtmlNode.ATTR_TTS_FONT_FAMILY, "", TtmlNode.ATTR_TTS_FONT_WEIGHT, "", TtmlNode.ATTR_TTS_FONT_STYLE, "typefaceType", "resolveFont", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class MapboxExternalFileResolver extends SVGExternalFileResolver {

    @Deprecated
    @NotNull
    private static final String BOLD = "Bold";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String ITALIC = "Italic";

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "MapboxExternalFileResolver";

    @Deprecated
    @NotNull
    private static final String OBLIQUE = "Oblique";

    @NotNull
    private final AssetManager assetManager;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/api/MapboxExternalFileResolver$Companion;", "", "()V", "BOLD", "", "ITALIC", "LOG_CATEGORY", "OBLIQUE", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public MapboxExternalFileResolver(@NotNull AssetManager assetManager) {
        Intrinsics.j(assetManager, "assetManager");
        this.assetManager = assetManager;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004  */
    private final Typeface getTypeface(String fontFamily, int fontWeight, String fontStyle, String typefaceType) {
        String str;
        String strValueOf;
        if (fontStyle == null) {
            str = "";
        } else {
            str = ITALIC;
            if (!StringsKt__StringsKt.N(fontStyle, ITALIC, false, 2, null)) {
                str = OBLIQUE;
                if (!StringsKt__StringsKt.N(fontStyle, OBLIQUE, false, 2, null)) {
                    str = "";
                }
            }
        }
        String str2 = fontWeight == 700 ? BOLD : "";
        if (str.length() > 0 && str2.length() == 0) {
            strValueOf = ((Object) fontFamily) + '-' + str;
        } else if (str.length() == 0 && str2.length() > 0) {
            strValueOf = ((Object) fontFamily) + '-' + str2;
        } else if (str.length() <= 0 || str2.length() <= 0) {
            strValueOf = String.valueOf(fontFamily);
        } else {
            strValueOf = ((Object) fontFamily) + '-' + str + str2;
        }
        if (Intrinsics.e(typefaceType, ".ttf")) {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.assetManager, Intrinsics.s(strValueOf, ".ttf"));
            Intrinsics.i(typefaceCreateFromAsset, "createFromAsset(assetManager, \"$fileName.ttf\")");
            return typefaceCreateFromAsset;
        }
        if (Intrinsics.e(typefaceType, ".otf")) {
            Typeface typefaceCreateFromAsset2 = Typeface.createFromAsset(this.assetManager, Intrinsics.s(strValueOf, ".otf"));
            Intrinsics.i(typefaceCreateFromAsset2, "createFromAsset(assetManager, \"$fileName.otf\")");
            return typefaceCreateFromAsset2;
        }
        Typeface typefaceCreateFromAsset3 = Typeface.createFromAsset(this.assetManager, Intrinsics.s(strValueOf, ".ttf"));
        Intrinsics.i(typefaceCreateFromAsset3, "createFromAsset(assetManager, \"$fileName.ttf\")");
        return typefaceCreateFromAsset3;
    }

    @Override // com.caverock.androidsvg.SVGExternalFileResolver
    @Nullable
    public Typeface resolveFont(@Nullable String fontFamily, int fontWeight, @Nullable String fontStyle) {
        try {
            return getTypeface(fontFamily, fontWeight, fontStyle, ".ttf");
        } catch (RuntimeException e7) {
            LoggerProviderKt.logE(Intrinsics.s("exception: ", e7), LOG_CATEGORY);
            try {
                return getTypeface(fontFamily, fontWeight, fontStyle, ".otf");
            } catch (RuntimeException e8) {
                LoggerProviderKt.logE(Intrinsics.s("exception: ", e8), LOG_CATEGORY);
                return null;
            }
        }
    }
}
