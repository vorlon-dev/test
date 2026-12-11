package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k40 {

    /* JADX INFO: renamed from: a */
    public static final k40 f8938a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ k40[] f8939b;

    /* JADX INFO: Fake field, exist only in values array */
    k40 EF0;

    static {
        k40 k40Var = new k40("NOT_SET", 0);
        k40 k40Var2 = new k40("EVENT_OVERRIDE", 1);
        f8938a = k40Var2;
        f8939b = new k40[]{k40Var, k40Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, k40Var);
        sparseArray.put(5, k40Var2);
    }

    public static k40 valueOf(String str) {
        return (k40) Enum.valueOf(k40.class, str);
    }

    public static k40[] values() {
        return (k40[]) f8939b.clone();
    }
}
