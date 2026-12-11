package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.KtorDsl;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C1337dz;
import p000.da1;
import p000.ff0;
import p000.fm3;
import p000.mm4;
import p000.n32;
import p000.n91;
import p000.si0;
import p000.u30;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpSend {
    public static final Plugin Plugin = new Plugin(0 == true ? 1 : 0);
    private static final AttributeKey<HttpSend> key;
    private final List<da1> interceptors;
    private final int maxSendCount;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @KtorDsl
    public static final class Config {
        private int maxSendCount = 20;

        public final int getMaxSendCount() {
            return this.maxSendCount;
        }

        public final void setMaxSendCount(int i) {
            this.maxSendCount = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultSender implements Sender {
        private final HttpClient client;
        private HttpClientCall currentCall;
        private final int maxSendCount;
        private int sentCount;

        public DefaultSender(int i, HttpClient httpClient) {
            httpClient.getClass();
            this.maxSendCount = i;
            this.client = httpClient;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // io.ktor.client.plugins.Sender
        public Object execute(HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
            HttpSend$DefaultSender$execute$1 httpSend$DefaultSender$execute$1;
            if (continuation instanceof HttpSend$DefaultSender$execute$1) {
                httpSend$DefaultSender$execute$1 = (HttpSend$DefaultSender$execute$1) continuation;
                int i = httpSend$DefaultSender$execute$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    httpSend$DefaultSender$execute$1.label = i - Integer.MIN_VALUE;
                } else {
                    httpSend$DefaultSender$execute$1 = new HttpSend$DefaultSender$execute$1(this, continuation);
                }
            } else {
                httpSend$DefaultSender$execute$1 = new HttpSend$DefaultSender$execute$1(this, continuation);
            }
            Object objExecute = httpSend$DefaultSender$execute$1.result;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i2 = httpSend$DefaultSender$execute$1.label;
            if (i2 == 0) {
                AbstractC2425a.m6890b(objExecute);
                HttpClientCall httpClientCall = this.currentCall;
                if (httpClientCall != null) {
                    u30.m10284j(httpClientCall, null);
                }
                int i3 = this.sentCount;
                if (i3 >= this.maxSendCount) {
                    throw new SendCountExceedException(n32.m7630f(this.maxSendCount, " exceeded. Consider increasing the property maxSendCount if more is required.", new StringBuilder("Max send count ")));
                }
                this.sentCount = i3 + 1;
                HttpSendPipeline sendPipeline = this.client.getSendPipeline();
                Object body = httpRequestBuilder.getBody();
                httpSend$DefaultSender$execute$1.label = 1;
                objExecute = sendPipeline.execute(httpRequestBuilder, body, httpSend$DefaultSender$execute$1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(objExecute);
            }
            HttpClientCall httpClientCall2 = objExecute instanceof HttpClientCall ? (HttpClientCall) objExecute : null;
            if (httpClientCall2 != null) {
                this.currentCall = httpClientCall2;
                return httpClientCall2;
            }
            ff0.m3611f(objExecute, "Failed to execute send pipeline. Expected [HttpClientCall], but received ");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InterceptedSender implements Sender {
        private final da1 interceptor;
        private final Sender nextSender;

        public InterceptedSender(da1 da1Var, Sender sender) {
            da1Var.getClass();
            sender.getClass();
            this.interceptor = da1Var;
            this.nextSender = sender;
        }

        @Override // io.ktor.client.plugins.Sender
        public Object execute(HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
            return this.interceptor.invoke(this.nextSender, httpRequestBuilder, continuation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        mm4 mm4VarM3702b = null;
        C1337dz c1337dzM3701a = fm3.m3701a(HttpSend.class);
        try {
            mm4VarM3702b = fm3.m3702b(HttpSend.class);
        } catch (Throwable unused) {
        }
        key = new AttributeKey<>("HttpSend", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
    }

    private HttpSend(int i) {
        this.maxSendCount = i;
        this.interceptors = new ArrayList();
    }

    public final void intercept(da1 da1Var) {
        da1Var.getClass();
        this.interceptors.add(da1Var);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Plugin implements HttpClientPlugin<Config, HttpSend> {
        public /* synthetic */ Plugin(si0 si0Var) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey<HttpSend> getKey() {
            return HttpSend.key;
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public void install(HttpSend httpSend, HttpClient httpClient) {
            httpSend.getClass();
            httpClient.getClass();
            httpClient.getRequestPipeline().intercept(HttpRequestPipeline.Phases.getSend(), new HttpSend$Plugin$install$1(httpSend, httpClient, null));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.client.plugins.HttpClientPlugin
        public HttpSend prepare(n91 n91Var) {
            n91Var.getClass();
            Config config = new Config();
            n91Var.invoke(config);
            return new HttpSend(config.getMaxSendCount(), null);
        }

        private Plugin() {
        }
    }

    public /* synthetic */ HttpSend(int i, si0 si0Var) {
        this(i);
    }

    public /* synthetic */ HttpSend(int i, int i2, si0 si0Var) {
        this((i2 & 1) != 0 ? 20 : i);
    }
}
