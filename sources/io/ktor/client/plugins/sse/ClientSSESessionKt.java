package io.ktor.client.plugins.sse;

import io.ktor.sse.TypedServerSentEvent;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ClientSSESessionKt {
    public static final <T> T deserialize(SSESessionWithDeserialization sSESessionWithDeserialization, TypedServerSentEvent<String> typedServerSentEvent) {
        sSESessionWithDeserialization.getClass();
        typedServerSentEvent.getClass();
        if (typedServerSentEvent.getData() == null) {
            return null;
        }
        sSESessionWithDeserialization.getDeserializer();
        nz1.m7895K();
        throw null;
    }

    public static final <T> T deserialize(SSESessionWithDeserialization sSESessionWithDeserialization, String str) {
        sSESessionWithDeserialization.getClass();
        if (str == null) {
            return null;
        }
        sSESessionWithDeserialization.getDeserializer();
        nz1.m7895K();
        throw null;
    }
}
