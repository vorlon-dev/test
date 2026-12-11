package p000;

import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gn4 implements Comparable {
    public static final fn4 Companion = new fn4();

    /* JADX INFO: renamed from: a */
    public final int f6039a;

    public /* synthetic */ gn4(int i) {
        this.f6039a = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return nz1.m7911j(this.f6039a ^ Integer.MIN_VALUE, ((gn4) obj).f6039a ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gn4) {
            return this.f6039a == ((gn4) obj).f6039a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6039a);
    }

    public final String toString() {
        return String.valueOf(((long) this.f6039a) & KeyboardMap.kValueMask);
    }
}
