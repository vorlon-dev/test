package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: dy */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1336dy implements Iterable, h42 {
    public static final C1290cy Companion = new C1290cy();

    /* JADX INFO: renamed from: a */
    public final char f3956a;

    /* JADX INFO: renamed from: b */
    public final char f3957b;

    /* JADX INFO: renamed from: c */
    public final int f3958c = 1;

    public AbstractC1336dy(char c, char c2) {
        this.f3956a = c;
        this.f3957b = (char) ym4.m11701p(c, c2, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1407ey(this.f3956a, this.f3957b, this.f3958c);
    }
}
