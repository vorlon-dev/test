package p000;

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t30 {

    /* JADX INFO: renamed from: a */
    public static final t30 f15822a;

    /* JADX INFO: renamed from: b */
    public static final HashMap f15823b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ t30[] f15824c;

    /* JADX INFO: Fake field, exist only in values array */
    t30 EF0;

    static {
        t30 t30Var = new t30("X86_32", 0);
        t30 t30Var2 = new t30("X86_64", 1);
        t30 t30Var3 = new t30("ARM_UNKNOWN", 2);
        t30 t30Var4 = new t30("PPC", 3);
        t30 t30Var5 = new t30("PPC64", 4);
        t30 t30Var6 = new t30("ARMV6", 5);
        t30 t30Var7 = new t30("ARMV7", 6);
        t30 t30Var8 = new t30("UNKNOWN", 7);
        f15822a = t30Var8;
        t30 t30Var9 = new t30("ARMV7S", 8);
        t30 t30Var10 = new t30("ARM64", 9);
        f15824c = new t30[]{t30Var, t30Var2, t30Var3, t30Var4, t30Var5, t30Var6, t30Var7, t30Var8, t30Var9, t30Var10};
        HashMap map = new HashMap(4);
        f15823b = map;
        map.put("armeabi-v7a", t30Var7);
        map.put("armeabi", t30Var6);
        map.put("arm64-v8a", t30Var10);
        map.put("x86", t30Var);
    }

    public static t30 valueOf(String str) {
        return (t30) Enum.valueOf(t30.class, str);
    }

    public static t30[] values() {
        return (t30[]) f15824c.clone();
    }
}
