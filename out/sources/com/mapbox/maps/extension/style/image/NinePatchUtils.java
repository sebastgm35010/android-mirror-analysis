package com.mapbox.maps.extension.style.image;

import android.graphics.Bitmap;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.maps.Image;
import com.mapbox.maps.ImageContent;
import com.mapbox.maps.ImageStretches;
import com.mapbox.maps.extension.style.StyleInterface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a<\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005*\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007\u001a\n\u0010\u000e\u001a\u00020\u0001*\u00020\u0003¨\u0006\u000f"}, d2 = {"decodeNinePatchChunk", "Lcom/mapbox/maps/extension/style/image/NinePatchImage;", "bitmap", "Landroid/graphics/Bitmap;", "addImage9Patch", "Lcom/mapbox/bindgen/Expected;", "", "Lcom/mapbox/bindgen/None;", "Lcom/mapbox/maps/extension/style/StyleInterface;", "imageId", "scale", "", "sdf", "", "parse9PatchBitmap", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "NinePatchUtils")
public final class NinePatchUtils {
    @JvmOverloads
    @NotNull
    public static final Expected<String, None> addImage9Patch(@NotNull StyleInterface styleInterface, @NotNull String imageId, @NotNull Bitmap bitmap) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(imageId, "imageId");
        Intrinsics.j(bitmap, "bitmap");
        return addImage9Patch$default(styleInterface, imageId, bitmap, 0.0f, false, 12, null);
    }

    public static /* synthetic */ Expected addImage9Patch$default(StyleInterface styleInterface, String str, Bitmap bitmap, float f7, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            f7 = styleInterface.getPixelRatio();
        }
        if ((i7 & 8) != 0) {
            z6 = false;
        }
        return addImage9Patch(styleInterface, str, bitmap, f7, z6);
    }

    private static final NinePatchImage decodeNinePatchChunk(Bitmap bitmap) {
        List listK;
        List listK2;
        byte[] ninePatchChunk = bitmap.getNinePatchChunk();
        if (ninePatchChunk == null) {
            throw new IllegalArgumentException("Given bitmap must be a 9-patch drawable (.9.png)!");
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(ninePatchChunk).order(ByteOrder.nativeOrder());
        byteBufferOrder.get();
        byte b7 = byteBufferOrder.get();
        byte b8 = byteBufferOrder.get();
        byteBufferOrder.get();
        byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        int i7 = byteBufferOrder.getInt();
        int i8 = byteBufferOrder.getInt();
        int i9 = byteBufferOrder.getInt();
        int i10 = byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (b7 > 0) {
            int i12 = 0;
            do {
                i12++;
                arrayList.add(Integer.valueOf(byteBufferOrder.getInt()));
            } while (i12 < b7);
        }
        ArrayList arrayList2 = new ArrayList();
        if (b8 > 0) {
            do {
                i11++;
                arrayList2.add(Integer.valueOf(byteBufferOrder.getInt()));
            } while (i11 < b8);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        Image image = new Image(bitmap.getWidth(), bitmap.getHeight(), byteBufferAllocate.array());
        ArrayList arrayList3 = new ArrayList(g.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(Float.valueOf(((Number) it.next()).intValue()));
        }
        Iterator it2 = arrayList3.iterator();
        if (it2.hasNext()) {
            ArrayList arrayList4 = new ArrayList();
            Object next = it2.next();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                arrayList4.add(new ImageStretches(((Number) next).floatValue(), ((Number) next2).floatValue()));
                next = next2;
            }
            listK = arrayList4;
        } else {
            listK = f.k();
        }
        ArrayList arrayList5 = new ArrayList(g.v(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList5.add(Float.valueOf(((Number) it3.next()).intValue()));
        }
        Iterator it4 = arrayList5.iterator();
        if (it4.hasNext()) {
            ArrayList arrayList6 = new ArrayList();
            Object next3 = it4.next();
            while (it4.hasNext()) {
                Object next4 = it4.next();
                arrayList6.add(new ImageStretches(((Number) next3).floatValue(), ((Number) next4).floatValue()));
                next3 = next4;
            }
            listK2 = arrayList6;
        } else {
            listK2 = f.k();
        }
        return new NinePatchImage(image, listK, listK2, new ImageContent(i7, i9, bitmap.getWidth() - i8, bitmap.getHeight() - i10));
    }

    @NotNull
    public static final NinePatchImage parse9PatchBitmap(@NotNull Bitmap bitmap) {
        Intrinsics.j(bitmap, "<this>");
        return decodeNinePatchChunk(bitmap);
    }

    @JvmOverloads
    @NotNull
    public static final Expected<String, None> addImage9Patch(@NotNull StyleInterface styleInterface, @NotNull String imageId, @NotNull Bitmap bitmap, float f7) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(imageId, "imageId");
        Intrinsics.j(bitmap, "bitmap");
        return addImage9Patch$default(styleInterface, imageId, bitmap, f7, false, 8, null);
    }

    @JvmOverloads
    @NotNull
    public static final Expected<String, None> addImage9Patch(@NotNull StyleInterface styleInterface, @NotNull String imageId, @NotNull Bitmap bitmap, float f7, boolean z6) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(imageId, "imageId");
        Intrinsics.j(bitmap, "bitmap");
        NinePatchImage ninePatchImageDecodeNinePatchChunk = decodeNinePatchChunk(bitmap);
        Expected<String, None> expectedAddStyleImage = styleInterface.addStyleImage(imageId, f7, ninePatchImageDecodeNinePatchChunk.getInternalImage(), z6, ninePatchImageDecodeNinePatchChunk.getStretchX(), ninePatchImageDecodeNinePatchChunk.getStretchY(), ninePatchImageDecodeNinePatchChunk.getImageContent());
        Intrinsics.i(expectedAddStyleImage, "addStyleImage(\n    image…tchImage.imageContent\n  )");
        return expectedAddStyleImage;
    }
}
