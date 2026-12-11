package com.zen.music.zenmusic.innertube;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.qa0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "com.zen.music.zenmusic.innertube.ZenInnertubeResolver$ensureVisitorData$body$1", m6770f = "ZenInnertubeResolver.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
public final class ZenInnertubeResolver$ensureVisitorData$body$1 extends pa4 implements ba1 {
    int label;

    public ZenInnertubeResolver$ensureVisitorData$body$1(Continuation<? super ZenInnertubeResolver$ensureVisitorData$body$1> continuation) {
        super(2, continuation);
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ZenInnertubeResolver$ensureVisitorData$body$1(continuation);
    }

    @Override // p000.ba1
    public final Object invoke(qa0 qa0Var, Continuation<? super String> continuation) {
        return ((ZenInnertubeResolver$ensureVisitorData$body$1) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        OkHttpClient okHttpClient = ZenInnertubeResolver.pageClient;
        Request.Builder builder = new Request.Builder();
        builder.m8236c("https://www.youtube.com/");
        builder.m8234a(RtspHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36");
        Request request = new Request(builder);
        okHttpClient.getClass();
        Response responseM8380e = new RealCall(okHttpClient, request, false).m8380e();
        try {
            ResponseBody responseBody = responseM8380e.f12155v;
            String strM8245p = responseBody != null ? responseBody.m8245p() : null;
            if (strM8245p == null) {
                strM8245p = "";
            }
            responseM8380e.close();
            return strM8245p;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3062yw.m11776e(responseM8380e, th);
                throw th2;
            }
        }
    }
}
