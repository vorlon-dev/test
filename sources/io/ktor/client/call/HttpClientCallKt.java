package io.ktor.client.call;

import io.ktor.client.statement.HttpResponse;
import io.ktor.util.reflect.TypeInfo;
import kotlin.coroutines.Continuation;
import p000.nz1;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpClientCallKt {
    public static final <T> Object body(HttpResponse httpResponse, TypeInfo typeInfo, Continuation<? super T> continuation) {
        Object objBodyNullable = httpResponse.getCall().bodyNullable(typeInfo, continuation);
        vz1.getCOROUTINE_SUSPENDED();
        return objBodyNullable;
    }

    public static final <T> Object body(HttpResponse httpResponse, Continuation<? super T> continuation) {
        httpResponse.getCall();
        nz1.m7895K();
        throw null;
    }

    public static final <T> Object body(HttpClientCall httpClientCall, Continuation<? super T> continuation) {
        nz1.m7895K();
        throw null;
    }
}
