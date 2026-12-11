package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class is2 {

    /* JADX INFO: renamed from: a */
    public static final SparseArray f7513a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ is2[] f7514b;

    /* JADX INFO: Fake field, exist only in values array */
    is2 EF1;

    static {
        is2 is2Var = new is2("UNKNOWN_MOBILE_SUBTYPE", 0);
        is2 is2Var2 = new is2("GPRS", 1);
        is2 is2Var3 = new is2("EDGE", 2);
        is2 is2Var4 = new is2("UMTS", 3);
        is2 is2Var5 = new is2("CDMA", 4);
        is2 is2Var6 = new is2("EVDO_0", 5);
        is2 is2Var7 = new is2("EVDO_A", 6);
        is2 is2Var8 = new is2("RTT", 7);
        is2 is2Var9 = new is2("HSDPA", 8);
        is2 is2Var10 = new is2("HSUPA", 9);
        is2 is2Var11 = new is2("HSPA", 10);
        is2 is2Var12 = new is2("IDEN", 11);
        is2 is2Var13 = new is2("EVDO_B", 12);
        is2 is2Var14 = new is2("LTE", 13);
        is2 is2Var15 = new is2("EHRPD", 14);
        is2 is2Var16 = new is2("HSPAP", 15);
        is2 is2Var17 = new is2("GSM", 16);
        is2 is2Var18 = new is2("TD_SCDMA", 17);
        is2 is2Var19 = new is2("IWLAN", 18);
        is2 is2Var20 = new is2("LTE_CA", 19);
        f7514b = new is2[]{is2Var, is2Var2, is2Var3, is2Var4, is2Var5, is2Var6, is2Var7, is2Var8, is2Var9, is2Var10, is2Var11, is2Var12, is2Var13, is2Var14, is2Var15, is2Var16, is2Var17, is2Var18, is2Var19, is2Var20, new is2("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        f7513a = sparseArray;
        sparseArray.put(0, is2Var);
        sparseArray.put(1, is2Var2);
        sparseArray.put(2, is2Var3);
        sparseArray.put(3, is2Var4);
        sparseArray.put(4, is2Var5);
        sparseArray.put(5, is2Var6);
        sparseArray.put(6, is2Var7);
        sparseArray.put(7, is2Var8);
        sparseArray.put(8, is2Var9);
        sparseArray.put(9, is2Var10);
        sparseArray.put(10, is2Var11);
        sparseArray.put(11, is2Var12);
        sparseArray.put(12, is2Var13);
        sparseArray.put(13, is2Var14);
        sparseArray.put(14, is2Var15);
        sparseArray.put(15, is2Var16);
        sparseArray.put(16, is2Var17);
        sparseArray.put(17, is2Var18);
        sparseArray.put(18, is2Var19);
        sparseArray.put(19, is2Var20);
    }

    public static is2 valueOf(String str) {
        return (is2) Enum.valueOf(is2.class, str);
    }

    public static is2[] values() {
        return (is2[]) f7514b.clone();
    }
}
