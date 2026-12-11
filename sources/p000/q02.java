package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q02 implements Iterator {

    /* JADX INFO: renamed from: a */
    public static final q02 f13790a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ q02[] f13791b;

    static {
        q02 q02Var = new q02("INSTANCE", 0);
        f13790a = q02Var;
        f13791b = new q02[]{q02Var};
    }

    public static q02 valueOf(String str) {
        return (q02) Enum.valueOf(q02.class, str);
    }

    public static q02[] values() {
        return (q02[]) f13791b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        jd1.m6401A(false, "no calls to next() since the last call to remove()");
    }
}
