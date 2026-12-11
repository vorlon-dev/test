package io.ktor.serialization.kotlinx.json;

import io.ktor.utils.p007io.core.StringsKt;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class JsonArraySymbols {
    private final byte[] beginArray;
    private final byte[] endArray;
    private final byte[] objectSeparator;

    public JsonArraySymbols(Charset charset) {
        charset.getClass();
        this.beginArray = StringsKt.toByteArray("[", charset);
        this.endArray = StringsKt.toByteArray("]", charset);
        this.objectSeparator = StringsKt.toByteArray(",", charset);
    }

    public final byte[] getBeginArray() {
        return this.beginArray;
    }

    public final byte[] getEndArray() {
        return this.endArray;
    }

    public final byte[] getObjectSeparator() {
        return this.objectSeparator;
    }
}
