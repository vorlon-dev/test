package okhttp3.internal;

import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UnreadableResponseBodyKt {
    /* JADX INFO: renamed from: a */
    public static final Response m8250a(Response response) {
        response.getClass();
        Response.Builder builderM8242o = response.m8242o();
        ResponseBody responseBody = response.f12155v;
        builderM8242o.f12166g = new UnreadableResponseBody(responseBody.mo8169i(), responseBody.mo8168b());
        return builderM8242o.m8244a();
    }
}
