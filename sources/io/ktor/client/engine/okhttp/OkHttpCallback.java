package io.ktor.client.engine.okhttp;

import io.ktor.client.request.HttpRequestData;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Result;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import p000.InterfaceC2810sv;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class OkHttpCallback implements Callback {
    private final InterfaceC2810sv continuation;
    private final HttpRequestData requestData;

    public OkHttpCallback(HttpRequestData httpRequestData, InterfaceC2810sv interfaceC2810sv) {
        httpRequestData.getClass();
        interfaceC2810sv.getClass();
        this.requestData = httpRequestData;
        this.continuation = interfaceC2810sv;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        call.getClass();
        iOException.getClass();
        if (this.continuation.isCancelled()) {
            return;
        }
        this.continuation.resumeWith(Result.m12273constructorimpl(AbstractC2425a.m6889a(OkUtilsKt.mapOkHttpException(this.requestData, iOException))));
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        call.getClass();
        response.getClass();
        if (call.mo8180b()) {
            return;
        }
        this.continuation.resumeWith(Result.m12273constructorimpl(response));
    }
}
