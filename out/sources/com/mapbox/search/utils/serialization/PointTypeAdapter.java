package com.mapbox.search.utils.serialization;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.Point;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"Lcom/mapbox/search/utils/serialization/PointTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/mapbox/geojson/Point;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", EasyDriveProp.VALUE, "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PointTypeAdapter extends TypeAdapter<Point> {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u0004*\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00040\u0007¢\u0006\u0002\b\b¢\u0006\u0002\u0010\tJ#\u0010\n\u001a\u00020\u000b*\u00020\f2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0002\b\b¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/utils/serialization/PointTypeAdapter$Companion;", "", "()V", "readFromArray", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/google/gson/stream/JsonReader;", "reader", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Lcom/google/gson/stream/JsonReader;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "writeArray", "", "Lcom/google/gson/stream/JsonWriter;", "writer", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T> T readFromArray(@NotNull JsonReader jsonReader, @NotNull Function1<? super JsonReader, ? extends T> reader) throws IOException {
            Intrinsics.j(jsonReader, "<this>");
            Intrinsics.j(reader, "reader");
            jsonReader.beginArray();
            T t6 = (T) reader.invoke(jsonReader);
            jsonReader.endArray();
            return t6;
        }

        public final void writeArray(@NotNull JsonWriter jsonWriter, @NotNull Function1<? super JsonWriter, Unit> writer) throws IOException {
            Intrinsics.j(jsonWriter, "<this>");
            Intrinsics.j(writer, "writer");
            jsonWriter.beginArray();
            writer.invoke(jsonWriter);
            jsonWriter.endArray();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    @Nullable
    /* JADX INFO: renamed from: read */
    public Point read2(@NotNull JsonReader reader) {
        Intrinsics.j(reader, "reader");
        return (Point) Companion.readFromArray(reader, new Function1<JsonReader, Point>() { // from class: com.mapbox.search.utils.serialization.PointTypeAdapter.read.1
            @Override // kotlin.jvm.functions.Function1
            public final Point invoke(@NotNull JsonReader readFromArray) {
                Intrinsics.j(readFromArray, "$this$readFromArray");
                return Point.fromLngLat(readFromArray.nextDouble(), readFromArray.nextDouble());
            }
        });
    }

    @Override // com.google.gson.TypeAdapter
    public void write(@NotNull JsonWriter writer, @Nullable final Point value) throws IOException {
        Intrinsics.j(writer, "writer");
        if (value == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        Companion.writeArray(writer, new Function1<JsonWriter, Unit>() { // from class: com.mapbox.search.utils.serialization.PointTypeAdapter.write.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IOException {
                invoke((JsonWriter) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull JsonWriter writeArray) throws IOException {
                Intrinsics.j(writeArray, "$this$writeArray");
                writeArray.value(value.longitude());
                writeArray.value(value.latitude());
            }
        });
    }
}
