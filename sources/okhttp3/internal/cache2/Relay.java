package okhttp3.internal.cache2;

import okhttp3.internal.concurrent.Lockable;
import p000.C1331du;
import p000.C1545hu;
import p000.C2714qs;
import p000.h44;
import p000.ze4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Relay implements Lockable {
    public static final Companion Companion = new Companion();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    static {
        C1545hu.Companion.getClass();
        C1331du.m3192c("OkHttp cache v1\n");
        C1331du.m3192c("OkHttp DIRTY :(\n");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class RelaySource implements h44 {
        @Override // p000.h44
        /* JADX INFO: renamed from: c */
        public final ze4 mo4418c() {
            return null;
        }

        @Override // p000.h44
        /* JADX INFO: renamed from: u */
        public final long mo4419u(long j, C2714qs c2714qs) {
            c2714qs.getClass();
            throw new IllegalStateException("Check failed.");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }
}
