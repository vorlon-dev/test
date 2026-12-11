package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ik3 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final long f7277a;

    /* JADX INFO: renamed from: b */
    public final int f7278b;

    public ik3(int i) {
        int i2 = i + 1;
        int iFloor = (int) Math.floor(Math.log(i2) / Math.log(2.0d));
        this.f7278b = iFloor;
        this.f7277a = (((long) Math.pow(2.0d, iFloor)) - 1) & ((long) i2);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2362je(this);
    }
}
