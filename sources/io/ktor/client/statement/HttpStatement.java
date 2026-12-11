package io.ktor.client.statement;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.utils.p007io.ByteReadChannelKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.c22;
import p000.da0;
import p000.f40;
import p000.h12;
import p000.kh0;
import p000.nz1;
import p000.vz1;
import p000.xp0;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpStatement {
    private final HttpRequestBuilder builder;
    private final HttpClient client;

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$cleanup$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.statement.HttpStatement", m6770f = "HttpStatement.kt", m6771l = {182}, m6772m = "cleanup")
    public static final class C19331 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19331(Continuation<? super C19331> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpStatement.this.cleanup(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$execute$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.statement.HttpStatement", m6770f = "HttpStatement.kt", m6771l = {54, 57, 59, 59}, m6772m = "execute")
    public static final class C19341<T> extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19341(Continuation<? super C19341> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpStatement.this.execute(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$fetchResponse$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.statement.HttpStatement", m6770f = "HttpStatement.kt", m6771l = {161, 162, 163}, m6772m = "fetchResponse")
    public static final class C19351 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19351(Continuation<? super C19351> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpStatement.this.fetchResponse(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$fetchStreamingResponse$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.statement.HttpStatement", m6770f = "HttpStatement.kt", m6771l = {150}, m6772m = "fetchStreamingResponse")
    public static final class C19361 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C19361(Continuation<? super C19361> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpStatement.this.fetchStreamingResponse(this);
        }
    }

    public HttpStatement(HttpRequestBuilder httpRequestBuilder, HttpClient httpClient) {
        httpRequestBuilder.getClass();
        httpClient.getClass();
        this.builder = httpRequestBuilder;
        this.client = httpClient;
    }

    public final <T> Object body(Continuation<? super T> continuation) throws Throwable {
        try {
            HttpResponse httpResponse = (HttpResponse) fetchStreamingResponse(null);
            try {
                httpResponse.getCall();
                nz1.m7895K();
                throw null;
            } catch (Throwable th) {
                HttpResponseKt.complete(httpResponse);
                throw th;
            }
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object cleanup(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        C19331 c19331;
        if (continuation instanceof C19331) {
            c19331 = (C19331) continuation;
            int i = c19331.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19331.label = i - Integer.MIN_VALUE;
            } else {
                c19331 = new C19331(continuation);
            }
        } else {
            c19331 = new C19331(continuation);
        }
        Object obj = c19331.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19331.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            da0 da0Var = httpResponse.getCoroutineContext().get(xp0.f19105d);
            da0Var.getClass();
            da0 da0Var2 = (f40) da0Var;
            ((h12) da0Var2).m4397O();
            try {
                ByteReadChannelKt.cancel(httpResponse.getRawContent());
            } catch (Throwable unused) {
            }
            c19331.L$0 = da0Var2;
            c19331.label = 1;
            if (((c22) da0Var2).join(c19331) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T> Object execute(ba1 ba1Var, Continuation<? super T> continuation) throws Throwable {
        C19341 c19341;
        HttpResponse httpResponse;
        HttpResponse httpResponse2;
        if (continuation instanceof C19341) {
            c19341 = (C19341) continuation;
            int i = c19341.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19341.label = i - Integer.MIN_VALUE;
            } else {
                c19341 = new C19341(continuation);
            }
        } else {
            c19341 = new C19341(continuation);
        }
        Object objFetchStreamingResponse = c19341.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19341.label;
        try {
            try {
                if (i2 == 0) {
                    AbstractC2425a.m6890b(objFetchStreamingResponse);
                    c19341.L$0 = ba1Var;
                    c19341.label = 1;
                    objFetchStreamingResponse = fetchStreamingResponse(c19341);
                    if (objFetchStreamingResponse == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i2 == 1) {
                    ba1Var = (ba1) c19341.L$0;
                    AbstractC2425a.m6890b(objFetchStreamingResponse);
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            Object obj = c19341.L$0;
                            AbstractC2425a.m6890b(objFetchStreamingResponse);
                            return obj;
                        }
                        if (i2 != 4) {
                            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th = (Throwable) c19341.L$0;
                        AbstractC2425a.m6890b(objFetchStreamingResponse);
                        throw th;
                    }
                    httpResponse2 = (HttpResponse) c19341.L$0;
                    try {
                        AbstractC2425a.m6890b(objFetchStreamingResponse);
                        c19341.L$0 = objFetchStreamingResponse;
                        c19341.label = 3;
                        if (cleanup(httpResponse2, c19341) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objFetchStreamingResponse;
                    } catch (Throwable th2) {
                        httpResponse = httpResponse2;
                        th = th2;
                        c19341.L$0 = th;
                        c19341.label = 4;
                        if (cleanup(httpResponse, c19341) != coroutine_suspended) {
                            throw th;
                        }
                    }
                }
                c19341.L$0 = httpResponse;
                c19341.label = 2;
                Object objInvoke = ba1Var.invoke(httpResponse, c19341);
                if (objInvoke != coroutine_suspended) {
                    objFetchStreamingResponse = objInvoke;
                    httpResponse2 = httpResponse;
                    c19341.L$0 = objFetchStreamingResponse;
                    c19341.label = 3;
                    if (cleanup(httpResponse2, c19341) != coroutine_suspended) {
                        return objFetchStreamingResponse;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                c19341.L$0 = th;
                c19341.label = 4;
                if (cleanup(httpResponse, c19341) != coroutine_suspended) {
                    throw th;
                }
            }
            httpResponse = (HttpResponse) objFetchStreamingResponse;
            return coroutine_suspended;
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchResponse(Continuation<? super HttpResponse> continuation) throws Throwable {
        C19351 c19351;
        HttpClientCall httpClientCall;
        HttpResponse response;
        HttpResponse response2;
        if (continuation instanceof C19351) {
            c19351 = (C19351) continuation;
            int i = c19351.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19351.label = i - Integer.MIN_VALUE;
            } else {
                c19351 = new C19351(continuation);
            }
        } else {
            c19351 = new C19351(continuation);
        }
        Object objExecute$ktor_client_core = c19351.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19351.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objExecute$ktor_client_core);
                HttpRequestBuilder httpRequestBuilderTakeFromWithExecutionContext = new HttpRequestBuilder().takeFromWithExecutionContext(this.builder);
                HttpClient httpClient = this.client;
                c19351.label = 1;
                objExecute$ktor_client_core = httpClient.execute$ktor_client_core(httpRequestBuilderTakeFromWithExecutionContext, c19351);
                if (objExecute$ktor_client_core == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                AbstractC2425a.m6890b(objExecute$ktor_client_core);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    HttpResponse httpResponse = (HttpResponse) c19351.L$0;
                    AbstractC2425a.m6890b(objExecute$ktor_client_core);
                    return httpResponse;
                }
                httpClientCall = (HttpClientCall) c19351.L$0;
                AbstractC2425a.m6890b(objExecute$ktor_client_core);
            }
            response = ((HttpClientCall) objExecute$ktor_client_core).getResponse();
            response2 = httpClientCall.getResponse();
            c19351.L$0 = response;
            c19351.label = 3;
            if (cleanup(response2, c19351) != coroutine_suspended) {
                return coroutine_suspended;
            }
            return response;
            httpClientCall = (HttpClientCall) objExecute$ktor_client_core;
            c19351.L$0 = httpClientCall;
            c19351.label = 2;
            objExecute$ktor_client_core = SavedCallKt.save(httpClientCall, c19351);
            if (objExecute$ktor_client_core != coroutine_suspended) {
                response = ((HttpClientCall) objExecute$ktor_client_core).getResponse();
                response2 = httpClientCall.getResponse();
                c19351.L$0 = response;
                c19351.label = 3;
                if (cleanup(response2, c19351) != coroutine_suspended) {
                    return response;
                }
            }
            return coroutine_suspended;
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchStreamingResponse(Continuation<? super HttpResponse> continuation) {
        C19361 c19361;
        if (continuation instanceof C19361) {
            c19361 = (C19361) continuation;
            int i = c19361.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19361.label = i - Integer.MIN_VALUE;
            } else {
                c19361 = new C19361(continuation);
            }
        } else {
            c19361 = new C19361(continuation);
        }
        Object objExecute$ktor_client_core = c19361.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19361.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objExecute$ktor_client_core);
                HttpRequestBuilder httpRequestBuilderTakeFromWithExecutionContext = new HttpRequestBuilder().takeFromWithExecutionContext(this.builder);
                DoubleReceivePluginKt.skipSavingBody(httpRequestBuilderTakeFromWithExecutionContext);
                HttpClient httpClient = this.client;
                c19361.label = 1;
                objExecute$ktor_client_core = httpClient.execute$ktor_client_core(httpRequestBuilderTakeFromWithExecutionContext, c19361);
                if (objExecute$ktor_client_core == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(objExecute$ktor_client_core);
            }
            return ((HttpClientCall) objExecute$ktor_client_core).getResponse();
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e);
        }
    }

    public final HttpClient getClient() {
        return this.client;
    }

    public String toString() {
        return "HttpStatement[" + this.builder.getUrl() + ']';
    }

    public static /* synthetic */ void getClient$annotations() {
    }

    public final <T, R> Object body(ba1 ba1Var, Continuation<? super R> continuation) throws Throwable {
        try {
            HttpResponse httpResponse = (HttpResponse) fetchStreamingResponse(null);
            try {
                httpResponse.getCall();
                nz1.m7895K();
                throw null;
            } catch (Throwable th) {
                cleanup(httpResponse, null);
                throw th;
            }
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e);
        }
    }

    public final Object execute(Continuation<? super HttpResponse> continuation) {
        return fetchResponse(continuation);
    }
}
