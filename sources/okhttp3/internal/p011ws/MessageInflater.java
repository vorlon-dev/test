package okhttp3.internal.p011ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import p000.C2714qs;
import p000.iw1;
import p000.ll3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MessageInflater implements Closeable {

    /* JADX INFO: renamed from: a */
    public final boolean f12684a;

    /* JADX INFO: renamed from: b */
    public final C2714qs f12685b;

    /* JADX INFO: renamed from: c */
    public final Inflater f12686c;

    /* JADX INFO: renamed from: d */
    public final iw1 f12687d;

    public MessageInflater(boolean z) {
        this.f12684a = z;
        C2714qs c2714qs = new C2714qs();
        this.f12685b = c2714qs;
        Inflater inflater = new Inflater(true);
        this.f12686c = inflater;
        this.f12687d = new iw1(new ll3(c2714qs), inflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f12687d.close();
    }
}
