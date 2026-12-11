package okhttp3.internal.http;

import java.io.IOException;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.connection.RealCall;
import p000.h44;
import p000.x34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface ExchangeCodec {
    public static final Companion Companion = Companion.f12434a;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface Carrier {
        /* JADX INFO: renamed from: b */
        void mo8347b();

        void cancel();

        /* JADX INFO: renamed from: d */
        Route mo8349d();

        /* JADX INFO: renamed from: f */
        void mo8351f(RealCall realCall, IOException iOException);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f12434a = new Companion();
    }

    /* JADX INFO: renamed from: a */
    void mo8401a();

    /* JADX INFO: renamed from: b */
    h44 mo8402b(Response response);

    /* JADX INFO: renamed from: c */
    long mo8403c(Response response);

    void cancel();

    /* JADX INFO: renamed from: d */
    x34 mo8404d(Request request, long j);

    /* JADX INFO: renamed from: e */
    void mo8405e(Request request);

    /* JADX INFO: renamed from: f */
    boolean mo8406f();

    /* JADX INFO: renamed from: g */
    Response.Builder mo8407g(boolean z);

    /* JADX INFO: renamed from: h */
    void mo8408h();

    /* JADX INFO: renamed from: i */
    Carrier mo8409i();
}
