package com.mapbox.navigation.core.internal.dump;

import com.google.gson.JsonSyntaxException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003H&¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/core/internal/dump/MapboxDumpInterceptor;", "", "availableCommands", "", "Lkotlin/Pair;", "", "command", "description", "intercept", "", "fileDescriptor", "Ljava/io/FileDescriptor;", "writer", "Ljava/io/PrintWriter;", "commands", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MapboxDumpInterceptor {
    @NotNull
    List<Pair<String, String>> availableCommands();

    @NotNull
    String command();

    @NotNull
    String description();

    void intercept(@NotNull FileDescriptor fileDescriptor, @NotNull PrintWriter writer, @NotNull List<String> commands) throws JsonSyntaxException;
}
