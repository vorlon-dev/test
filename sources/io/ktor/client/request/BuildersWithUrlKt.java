package io.ktor.client.request;

import io.ktor.client.HttpClient;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba0;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BuildersWithUrlKt {
    public static final Object delete(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getDelete());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    private static final Object delete$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getDelete());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object delete$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.delete.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getDelete());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static final Object get(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        httpRequestBuilder.setMethod(HttpMethod.Companion.getGet());
        return new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
    }

    private static final Object get$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        httpRequestBuilder.setMethod(HttpMethod.Companion.getGet());
        return new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
    }

    public static /* synthetic */ Object get$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.get.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        httpRequestBuilder.setMethod(HttpMethod.Companion.getGet());
        return new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
    }

    public static final Object head(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getHead());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    private static final Object head$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getHead());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object head$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.head.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getHead());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static final Object options(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getOptions());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    private static final Object options$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getOptions());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object options$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.options.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getOptions());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static final Object patch(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPatch());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    private static final Object patch$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPatch());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object patch$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.patch.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPatch());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static final Object post(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    private static final Object post$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object post$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.post.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static final Object prepareDelete(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getDelete());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    private static final Object prepareDelete$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getDelete());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object prepareDelete$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.prepareDelete.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getDelete());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static final Object prepareGet(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        httpRequestBuilder.setMethod(HttpMethod.Companion.getGet());
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    private static final Object prepareGet$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        httpRequestBuilder.setMethod(HttpMethod.Companion.getGet());
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object prepareGet$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.prepareGet.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        httpRequestBuilder.setMethod(HttpMethod.Companion.getGet());
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static final Object prepareHead(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getHead());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    private static final Object prepareHead$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getHead());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object prepareHead$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.prepareHead.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getHead());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static final Object prepareOptions(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getOptions());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    private static final Object prepareOptions$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getOptions());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object prepareOptions$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.prepareOptions.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getOptions());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static final Object preparePatch(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPatch());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    private static final Object preparePatch$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPatch());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object preparePatch$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.preparePatch.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPatch());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static final Object preparePost(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    private static final Object preparePost$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object preparePost$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.preparePost.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static final Object preparePut(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPut());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    private static final Object preparePut$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpStatement> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPut());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static /* synthetic */ Object preparePut$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.preparePut.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPut());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return new HttpStatement(httpRequestBuilder, httpClient);
    }

    public static final Object put(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPut());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    private static final Object put$$forInline(HttpClient httpClient, Url url, n91 n91Var, Continuation<? super HttpResponse> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPut());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static /* synthetic */ Object put$default(HttpClient httpClient, Url url, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new n91() { // from class: io.ktor.client.request.BuildersWithUrlKt.put.2
                @Override // p000.n91
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((HttpRequestBuilder) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(HttpRequestBuilder httpRequestBuilder) {
                    httpRequestBuilder.getClass();
                }
            };
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPut());
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
        n91Var.invoke(httpRequestBuilder);
        return ba0.m1369h(httpClient, httpRequestBuilder, continuation);
    }

    public static final void url(HttpRequestBuilder httpRequestBuilder, Url url) {
        httpRequestBuilder.getClass();
        url.getClass();
        URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), url);
    }
}
