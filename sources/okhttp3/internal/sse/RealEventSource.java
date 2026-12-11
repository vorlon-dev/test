package okhttp3.internal.sse;

import io.ktor.client.engine.okhttp.OkHttpSSESession;
import java.io.IOException;
import kotlin.Unit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.sse.EventSource;
import p000.AbstractC3062yw;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RealEventSource implements EventSource, ServerSentEventReader.Callback, Callback {

    /* JADX INFO: renamed from: a */
    public final OkHttpSSESession f12668a;

    /* JADX INFO: renamed from: b */
    public RealCall f12669b;

    public RealEventSource(Request request, OkHttpSSESession okHttpSSESession) {
        this.f12668a = okHttpSSESession;
    }

    /* JADX INFO: renamed from: a */
    public final void m8517a(Response response) {
        try {
            if (!response.f12148E) {
                this.f12668a.onFailure(this, null, response);
                response.close();
                return;
            }
            ResponseBody responseBody = response.f12155v;
            responseBody.getClass();
            MediaType mediaTypeMo8169i = responseBody.mo8169i();
            if (mediaTypeMo8169i != null && mediaTypeMo8169i.f12044b.equals("text") && mediaTypeMo8169i.f12045c.equals("event-stream")) {
                RealCall realCall = this.f12669b;
                if (realCall == null) {
                    nz1.m7896L("call");
                    throw null;
                }
                realCall.m8386k();
                Response.Builder builderM8242o = response.m8242o();
                ResponseBody responseBody2 = Util.EMPTY_RESPONSE;
                responseBody2.getClass();
                builderM8242o.f12166g = responseBody2;
                Response responseM8244a = builderM8242o.m8244a();
                ServerSentEventReader serverSentEventReader = new ServerSentEventReader(responseBody.mo8170o(), this);
                try {
                    this.f12668a.onOpen(this, responseM8244a);
                    do {
                    } while (serverSentEventReader.m8518a());
                    this.f12668a.onClosed(this);
                    Unit unit = Unit.INSTANCE;
                    response.close();
                    return;
                } catch (Exception e) {
                    this.f12668a.onFailure(this, e, responseM8244a);
                    response.close();
                    return;
                }
            }
            this.f12668a.onFailure(this, new IllegalStateException("Invalid content-type: " + responseBody.mo8169i()), response);
            response.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3062yw.m11776e(response, th);
                throw th2;
            }
        }
    }

    @Override // okhttp3.sse.EventSource
    public final void cancel() {
        RealCall realCall = this.f12669b;
        if (realCall != null) {
            realCall.cancel();
        } else {
            nz1.m7896L("call");
            throw null;
        }
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        this.f12668a.onFailure(this, iOException, null);
    }

    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        m8517a(response);
    }
}
