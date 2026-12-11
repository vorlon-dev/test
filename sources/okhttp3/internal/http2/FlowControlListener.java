package okhttp3.internal.http2;

import okhttp3.internal.http2.flowcontrol.WindowCounter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface FlowControlListener {
    /* JADX INFO: renamed from: a */
    void mo8428a(WindowCounter windowCounter);

    /* JADX INFO: renamed from: b */
    void mo8429b(WindowCounter windowCounter);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class None implements FlowControlListener {

        /* JADX INFO: renamed from: a */
        public static final None f12486a = new None();

        @Override // okhttp3.internal.http2.FlowControlListener
        /* JADX INFO: renamed from: b */
        public final void mo8429b(WindowCounter windowCounter) {
            windowCounter.getClass();
        }

        @Override // okhttp3.internal.http2.FlowControlListener
        /* JADX INFO: renamed from: a */
        public final void mo8428a(WindowCounter windowCounter) {
        }
    }
}
