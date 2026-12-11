package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class js2 {

    /* JADX INFO: renamed from: a */
    public static final SparseArray f8671a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ js2[] f8672b;

    /* JADX INFO: Fake field, exist only in values array */
    js2 EF1;

    static {
        js2 js2Var = new js2("MOBILE", 0);
        js2 js2Var2 = new js2("WIFI", 1);
        js2 js2Var3 = new js2("MOBILE_MMS", 2);
        js2 js2Var4 = new js2("MOBILE_SUPL", 3);
        js2 js2Var5 = new js2("MOBILE_DUN", 4);
        js2 js2Var6 = new js2("MOBILE_HIPRI", 5);
        js2 js2Var7 = new js2("WIMAX", 6);
        js2 js2Var8 = new js2("BLUETOOTH", 7);
        js2 js2Var9 = new js2("DUMMY", 8);
        js2 js2Var10 = new js2("ETHERNET", 9);
        js2 js2Var11 = new js2("MOBILE_FOTA", 10);
        js2 js2Var12 = new js2("MOBILE_IMS", 11);
        js2 js2Var13 = new js2("MOBILE_CBS", 12);
        js2 js2Var14 = new js2("WIFI_P2P", 13);
        js2 js2Var15 = new js2("MOBILE_IA", 14);
        js2 js2Var16 = new js2("MOBILE_EMERGENCY", 15);
        js2 js2Var17 = new js2("PROXY", 16);
        js2 js2Var18 = new js2("VPN", 17);
        js2 js2Var19 = new js2("NONE", 18);
        f8672b = new js2[]{js2Var, js2Var2, js2Var3, js2Var4, js2Var5, js2Var6, js2Var7, js2Var8, js2Var9, js2Var10, js2Var11, js2Var12, js2Var13, js2Var14, js2Var15, js2Var16, js2Var17, js2Var18, js2Var19};
        SparseArray sparseArray = new SparseArray();
        f8671a = sparseArray;
        sparseArray.put(0, js2Var);
        sparseArray.put(1, js2Var2);
        sparseArray.put(2, js2Var3);
        sparseArray.put(3, js2Var4);
        sparseArray.put(4, js2Var5);
        sparseArray.put(5, js2Var6);
        sparseArray.put(6, js2Var7);
        sparseArray.put(7, js2Var8);
        sparseArray.put(8, js2Var9);
        sparseArray.put(9, js2Var10);
        sparseArray.put(10, js2Var11);
        sparseArray.put(11, js2Var12);
        sparseArray.put(12, js2Var13);
        sparseArray.put(13, js2Var14);
        sparseArray.put(14, js2Var15);
        sparseArray.put(15, js2Var16);
        sparseArray.put(16, js2Var17);
        sparseArray.put(17, js2Var18);
        sparseArray.put(-1, js2Var19);
    }

    public static js2 valueOf(String str) {
        return (js2) Enum.valueOf(js2.class, str);
    }

    public static js2[] values() {
        return (js2[]) f8672b.clone();
    }
}
