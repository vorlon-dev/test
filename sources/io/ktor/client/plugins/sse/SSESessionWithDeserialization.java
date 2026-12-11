package io.ktor.client.plugins.sse;

import p000.ba1;
import p000.fa0;
import p000.qa0;
import p000.x21;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface SSESessionWithDeserialization extends qa0 {
    @Override // p000.qa0
    /* synthetic */ fa0 getCoroutineContext();

    ba1 getDeserializer();

    x21 getIncoming();
}
