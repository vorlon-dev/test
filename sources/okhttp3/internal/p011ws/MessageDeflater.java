package okhttp3.internal.p011ws;

import java.io.Closeable;
import java.util.zip.Deflater;
import p000.C2714qs;
import p000.kl3;
import p000.qk0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MessageDeflater implements Closeable {

    /* JADX INFO: renamed from: a */
    public final boolean f12679a;

    /* JADX INFO: renamed from: b */
    public final C2714qs f12680b;

    /* JADX INFO: renamed from: c */
    public final Deflater f12681c;

    /* JADX INFO: renamed from: d */
    public final qk0 f12682d;

    public MessageDeflater(boolean z) {
        this.f12679a = z;
        C2714qs c2714qs = new C2714qs();
        this.f12680b = c2714qs;
        Deflater deflater = new Deflater(-1, true);
        this.f12681c = deflater;
        this.f12682d = new qk0(new kl3(c2714qs), deflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.f12682d.close();
    }
}
