package okhttp3;

import java.util.Iterator;
import p000.h42;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Cache$urls$1 implements Iterator<String>, h42 {

    /* JADX INFO: renamed from: a */
    public boolean f11941a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        this.f11941a = false;
        throw null;
    }

    @Override // java.util.Iterator
    public final String next() {
        this.f11941a = false;
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f11941a) {
            throw new IllegalStateException("remove() before next()");
        }
        throw null;
    }
}
