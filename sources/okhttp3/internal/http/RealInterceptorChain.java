package okhttp3.internal.http;

import java.util.ArrayList;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import p000.C0522cg;
import p000.a73;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RealInterceptorChain implements Interceptor.Chain {

    /* JADX INFO: renamed from: a */
    public final RealCall f12437a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f12438b;

    /* JADX INFO: renamed from: c */
    public final int f12439c;

    /* JADX INFO: renamed from: d */
    public final Exchange f12440d;

    /* JADX INFO: renamed from: e */
    public final Request f12441e;

    /* JADX INFO: renamed from: f */
    public final int f12442f;

    /* JADX INFO: renamed from: g */
    public final int f12443g;

    /* JADX INFO: renamed from: h */
    public final int f12444h;

    /* JADX INFO: renamed from: i */
    public int f12445i;

    public RealInterceptorChain(RealCall realCall, ArrayList arrayList, int i, Exchange exchange, Request request, int i2, int i3, int i4) {
        request.getClass();
        this.f12437a = realCall;
        this.f12438b = arrayList;
        this.f12439c = i;
        this.f12440d = exchange;
        this.f12441e = request;
        this.f12442f = i2;
        this.f12443g = i3;
        this.f12444h = i4;
    }

    /* JADX INFO: renamed from: a */
    public static RealInterceptorChain m8417a(RealInterceptorChain realInterceptorChain, int i, Exchange exchange, Request request, int i2) {
        if ((i2 & 1) != 0) {
            i = realInterceptorChain.f12439c;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            exchange = realInterceptorChain.f12440d;
        }
        Exchange exchange2 = exchange;
        if ((i2 & 4) != 0) {
            request = realInterceptorChain.f12441e;
        }
        Request request2 = request;
        int i4 = realInterceptorChain.f12442f;
        int i5 = realInterceptorChain.f12443g;
        int i6 = realInterceptorChain.f12444h;
        request2.getClass();
        return new RealInterceptorChain(realInterceptorChain.f12437a, realInterceptorChain.f12438b, i3, exchange2, request2, i4, i5, i6);
    }

    /* JADX INFO: renamed from: b */
    public final Response m8418b(Request request) {
        request.getClass();
        ArrayList arrayList = this.f12438b;
        int size = arrayList.size();
        int i = this.f12439c;
        if (i >= size) {
            C0522cg.m1953m("Check failed.");
            return null;
        }
        this.f12445i++;
        Exchange exchange = this.f12440d;
        if (exchange != null) {
            if (!exchange.f12320c.mo8368b().mo8376f(request.f12120a)) {
                a73.m201l(arrayList.get(i - 1), " must retain the same host and port", "network interceptor ");
                return null;
            }
            if (this.f12445i != 1) {
                a73.m201l(arrayList.get(i - 1), " must call proceed() exactly once", "network interceptor ");
                return null;
            }
        }
        int i2 = i + 1;
        RealInterceptorChain realInterceptorChainM8417a = m8417a(this, i2, null, request, 58);
        Interceptor interceptor = (Interceptor) arrayList.get(i);
        Response responseMo8226a = interceptor.mo8226a(realInterceptorChainM8417a);
        if (responseMo8226a == null) {
            throw new NullPointerException("interceptor " + interceptor + " returned null");
        }
        if (exchange == null || i2 >= arrayList.size() || realInterceptorChainM8417a.f12445i == 1) {
            return responseMo8226a;
        }
        a73.m201l(interceptor, " must call proceed() exactly once", "network interceptor ");
        return null;
    }
}
