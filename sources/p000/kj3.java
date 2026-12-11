package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kj3 {

    /* JADX INFO: renamed from: a */
    public static final kj3 f9294a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ kj3[] f9295b;

    static {
        kj3 kj3Var = new kj3("DEFAULT", 0);
        f9294a = kj3Var;
        kj3 kj3Var2 = new kj3("UNMETERED_ONLY", 1);
        kj3 kj3Var3 = new kj3("UNMETERED_OR_DAILY", 2);
        kj3 kj3Var4 = new kj3("FAST_IF_RADIO_AWAKE", 3);
        kj3 kj3Var5 = new kj3("NEVER", 4);
        kj3 kj3Var6 = new kj3("UNRECOGNIZED", 5);
        f9295b = new kj3[]{kj3Var, kj3Var2, kj3Var3, kj3Var4, kj3Var5, kj3Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, kj3Var);
        sparseArray.put(1, kj3Var2);
        sparseArray.put(2, kj3Var3);
        sparseArray.put(3, kj3Var4);
        sparseArray.put(4, kj3Var5);
        sparseArray.put(-1, kj3Var6);
    }

    public static kj3 valueOf(String str) {
        return (kj3) Enum.valueOf(kj3.class, str);
    }

    public static kj3[] values() {
        return (kj3[]) f9295b.clone();
    }
}
