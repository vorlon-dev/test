package io.ktor.client.request;

import io.ktor.client.HttpClient;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLUtilsJvmKt;
import java.net.URL;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C1400et;
import p000.C2954wd;
import p000.ba0;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BuildersJvmKt {
    public static final Object delete(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getDelete());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object delete$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(16);
        }
        return delete(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$14(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object get(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        httpRequestBuilder.setMethod(HttpMethod.Companion.getGet());
        return new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
    }

    public static /* synthetic */ Object get$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C1400et(0);
        }
        return get(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$2(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object head(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getHead());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object head$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(26);
        }
        return head(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit head$lambda$12(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object options(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getOptions());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object options$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(24);
        }
        return options(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit options$lambda$10(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object patch(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPatch());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object patch$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(25);
        }
        return patch(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit patch$lambda$8(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object post(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object post$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(28);
        }
        return post(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit post$lambda$4(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object prepareDelete(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getDelete());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object prepareDelete$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(19);
        }
        return prepareDelete(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareDelete$lambda$30(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object prepareGet(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        httpRequestBuilder.setMethod(HttpMethod.Companion.getGet());
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object prepareGet$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(21);
        }
        return prepareGet(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareGet$lambda$18(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object prepareHead(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getHead());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object prepareHead$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(29);
        }
        return prepareHead(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareHead$lambda$28(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object prepareOptions(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getOptions());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object prepareOptions$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(15);
        }
        return prepareOptions(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareOptions$lambda$26(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object preparePatch(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPatch());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object preparePatch$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(22);
        }
        return preparePatch(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit preparePatch$lambda$24(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object preparePost(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object preparePost$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(17);
        }
        return preparePost(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit preparePost$lambda$20(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object preparePut(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPut());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object preparePut$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(18);
        }
        return preparePut(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit preparePut$lambda$22(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object prepareRequest(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object prepareRequest$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(27);
        }
        return prepareRequest(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareRequest$lambda$16(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object put(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPut());
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object put$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(20);
        }
        return put(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit put$lambda$6(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object request(HttpClient httpClient, URL url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object request$default(HttpClient httpClient, URL url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C2954wd(23);
        }
        return request(httpClient, url, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$0(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }
}
