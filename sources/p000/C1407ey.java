package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: ey */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1407ey implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4657a = 0;

    /* JADX INFO: renamed from: b */
    public final int f4658b;

    /* JADX INFO: renamed from: c */
    public final int f4659c;

    /* JADX INFO: renamed from: d */
    public boolean f4660d;

    /* JADX INFO: renamed from: e */
    public int f4661e;

    public C1407ey(int i, int i2, int i3) {
        this.f4658b = i3;
        this.f4659c = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.f4660d = z;
        this.f4661e = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4657a) {
            case 0:
                break;
        }
        return this.f4660d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4657a) {
            case 0:
                int i = this.f4661e;
                if (i != this.f4659c) {
                    this.f4661e = this.f4658b + i;
                } else {
                    if (!this.f4660d) {
                        qg1.m9207o();
                        return null;
                    }
                    this.f4660d = false;
                }
                return Character.valueOf((char) i);
            default:
                return Integer.valueOf(nextInt());
        }
    }

    public int nextInt() {
        int i = this.f4661e;
        if (i != this.f4659c) {
            this.f4661e = this.f4658b + i;
            return i;
        }
        if (this.f4660d) {
            this.f4660d = false;
            return i;
        }
        qg1.m9207o();
        return 0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4657a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1407ey(char c, char c2, int i) {
        boolean z = false;
        this.f4658b = i;
        this.f4659c = c2;
        if (i <= 0 ? c >= c2 : c <= c2) {
            z = true;
        }
        this.f4660d = z;
        this.f4661e = z ? c : c2;
    }
}
