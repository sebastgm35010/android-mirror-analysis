package com.mapbox.search.analytics;

import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.mapbox.search.analytics.events.SearchFeedbackEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/search/analytics/AnalyticsEventJsonParser;", "", "()V", "gson", "Lcom/google/gson/Gson;", "parse", "Lcom/mapbox/search/analytics/events/SearchFeedbackEvent;", "jsonEvent", "", "serialize", NotificationCompat.CATEGORY_EVENT, "serializeAny", "obj", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AnalyticsEventJsonParser {

    @NotNull
    private final Gson gson = new Gson();

    @NotNull
    public final SearchFeedbackEvent parse(@NotNull String jsonEvent) throws JSONException {
        Intrinsics.j(jsonEvent, "jsonEvent");
        String string = new JSONObject(jsonEvent).getString(NotificationCompat.CATEGORY_EVENT);
        if (!Intrinsics.e(string, SearchFeedbackEvent.EVENT_NAME)) {
            throw new IllegalArgumentException(Intrinsics.s("Unknown event type ", string));
        }
        Object objFromJson = this.gson.fromJson(jsonEvent, (Class<Object>) SearchFeedbackEvent.class);
        Intrinsics.i(objFromJson, "gson.fromJson(jsonEvent,…eedbackEvent::class.java)");
        return (SearchFeedbackEvent) objFromJson;
    }

    @NotNull
    public final String serialize(@NotNull SearchFeedbackEvent event) {
        Intrinsics.j(event, "event");
        if (Intrinsics.e(event.getEvent(), SearchFeedbackEvent.EVENT_NAME)) {
            String json = this.gson.toJson(event);
            Intrinsics.i(json, "gson.toJson(event)");
            return json;
        }
        throw new IllegalArgumentException((event + " is not valid").toString());
    }

    @NotNull
    public final String serializeAny(@NotNull Object obj) {
        Intrinsics.j(obj, "obj");
        String json = this.gson.toJson(obj);
        Intrinsics.i(json, "gson.toJson(obj)");
        return json;
    }
}
