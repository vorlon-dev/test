package okhttp3.sse;

import io.ktor.client.engine.okhttp.OkHttpSSESession;
import okhttp3.Request;
import okhttp3.internal.sse.RealEventSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface EventSource {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        RealEventSource mo8122a(Request request, OkHttpSSESession okHttpSSESession);
    }

    void cancel();
}
