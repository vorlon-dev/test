package p000;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vv5 {

    /* JADX INFO: renamed from: c */
    public static final vv5 f17896c = new vv5(100);

    /* JADX INFO: renamed from: a */
    public final EnumMap f17897a;

    /* JADX INFO: renamed from: b */
    public final int f17898b;

    public vv5(int i) {
        EnumMap enumMap = new EnumMap(tv5.class);
        this.f17897a = enumMap;
        tv5 tv5Var = tv5.AD_STORAGE;
        pv5 pv5Var = pv5.UNINITIALIZED;
        enumMap.put(tv5Var, pv5Var);
        enumMap.put(tv5.ANALYTICS_STORAGE, pv5Var);
        this.f17898b = i;
    }

    /* JADX INFO: renamed from: a */
    public static String m10737a(int i) {
        if (i == -30) {
            return "TCF";
        }
        if (i == -20) {
            return "API";
        }
        if (i == -10) {
            return "MANIFEST";
        }
        if (i == 0) {
            return "1P_API";
        }
        if (i == 30) {
            return "1P_INIT";
        }
        if (i != 90) {
            return i != 100 ? "OTHER" : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    /* JADX INFO: renamed from: b */
    public static vv5 m10738b(int i, Bundle bundle) {
        if (bundle == null) {
            return new vv5(i);
        }
        EnumMap enumMap = new EnumMap(tv5.class);
        for (tv5 tv5Var : rv5.STORAGE.f15043a) {
            enumMap.put(tv5Var, m10740d(bundle.getString(tv5Var.f16534a)));
        }
        return new vv5(enumMap, i);
    }

    /* JADX INFO: renamed from: c */
    public static vv5 m10739c(int i, String str) {
        EnumMap enumMap = new EnumMap(tv5.class);
        tv5[] tv5VarArr = rv5.STORAGE.f15043a;
        for (int i2 = 0; i2 < tv5VarArr.length; i2++) {
            String str2 = str == null ? "" : str;
            tv5 tv5Var = tv5VarArr[i2];
            int i3 = i2 + 2;
            if (i3 < str2.length()) {
                enumMap.put(tv5Var, m10741e(str2.charAt(i3)));
            } else {
                enumMap.put(tv5Var, pv5.UNINITIALIZED);
            }
        }
        return new vv5(enumMap, i);
    }

    /* JADX INFO: renamed from: d */
    public static pv5 m10740d(String str) {
        pv5 pv5Var = pv5.UNINITIALIZED;
        if (str == null) {
            return pv5Var;
        }
        if (str.equals("granted")) {
            return pv5.GRANTED;
        }
        return str.equals("denied") ? pv5.DENIED : pv5Var;
    }

    /* JADX INFO: renamed from: e */
    public static pv5 m10741e(char c) {
        if (c == '+') {
            return pv5.POLICY;
        }
        if (c != '0') {
            return c != '1' ? pv5.UNINITIALIZED : pv5.GRANTED;
        }
        return pv5.DENIED;
    }

    /* JADX INFO: renamed from: h */
    public static char m10742h(pv5 pv5Var) {
        if (pv5Var == null) {
            return '-';
        }
        int iOrdinal = pv5Var.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    /* JADX INFO: renamed from: l */
    public static boolean m10743l(int i, int i2) {
        int i3 = -30;
        if (i == -20) {
            if (i2 == -30) {
                return true;
            }
            i = -20;
        }
        if (i != -30) {
            i3 = i;
        } else if (i2 == -20) {
            return true;
        }
        return i3 == i2 || i < i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vv5) {
            vv5 vv5Var = (vv5) obj;
            for (tv5 tv5Var : rv5.STORAGE.f15043a) {
                if (this.f17897a.get(tv5Var) == vv5Var.f17897a.get(tv5Var)) {
                }
            }
            if (this.f17898b == vv5Var.f17898b) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX INFO: renamed from: f */
    public final String m10744f() {
        int iOrdinal;
        StringBuilder sb = new StringBuilder("G1");
        for (tv5 tv5Var : rv5.STORAGE.f15043a) {
            pv5 pv5Var = (pv5) this.f17897a.get(tv5Var);
            char c = '-';
            if (pv5Var != null && (iOrdinal = pv5Var.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c = '1';
                } else if (iOrdinal == 2) {
                    c = '0';
                } else if (iOrdinal == 3) {
                    c = '1';
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    public final String m10745g() {
        StringBuilder sb = new StringBuilder("G1");
        for (tv5 tv5Var : rv5.STORAGE.f15043a) {
            sb.append(m10742h((pv5) this.f17897a.get(tv5Var)));
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.f17897a.values().iterator();
        int iHashCode = this.f17898b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((pv5) it.next()).hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m10746i(tv5 tv5Var) {
        return ((pv5) this.f17897a.get(tv5Var)) != pv5.DENIED;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX INFO: renamed from: j */
    public final vv5 m10747j(vv5 vv5Var) {
        EnumMap enumMap = new EnumMap(tv5.class);
        for (tv5 tv5Var : rv5.STORAGE.f15043a) {
            pv5 pv5Var = (pv5) this.f17897a.get(tv5Var);
            pv5 pv5Var2 = (pv5) vv5Var.f17897a.get(tv5Var);
            if (pv5Var == null) {
                pv5Var = pv5Var2;
            } else if (pv5Var2 != null) {
                pv5 pv5Var3 = pv5.UNINITIALIZED;
                if (pv5Var == pv5Var3) {
                    pv5Var = pv5Var2;
                } else if (pv5Var2 != pv5Var3) {
                    pv5 pv5Var4 = pv5.POLICY;
                    if (pv5Var == pv5Var4) {
                        pv5Var = pv5Var2;
                    } else if (pv5Var2 != pv5Var4) {
                        pv5 pv5Var5 = pv5.DENIED;
                        pv5Var = (pv5Var == pv5Var5 || pv5Var2 == pv5Var5) ? pv5Var5 : pv5.GRANTED;
                    }
                }
            }
            if (pv5Var != null) {
                enumMap.put(tv5Var, pv5Var);
            }
        }
        return new vv5(enumMap, 100);
    }

    /* JADX INFO: renamed from: k */
    public final vv5 m10748k(vv5 vv5Var) {
        EnumMap enumMap = new EnumMap(tv5.class);
        for (tv5 tv5Var : rv5.STORAGE.f15043a) {
            pv5 pv5Var = (pv5) this.f17897a.get(tv5Var);
            if (pv5Var == pv5.UNINITIALIZED) {
                pv5Var = (pv5) vv5Var.f17897a.get(tv5Var);
            }
            if (pv5Var != null) {
                enumMap.put(tv5Var, pv5Var);
            }
        }
        return new vv5(enumMap, this.f17898b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(m10737a(this.f17898b));
        for (tv5 tv5Var : rv5.STORAGE.f15043a) {
            sb.append(",");
            sb.append(tv5Var.f16534a);
            sb.append("=");
            pv5 pv5Var = (pv5) this.f17897a.get(tv5Var);
            if (pv5Var == null) {
                pv5Var = pv5.UNINITIALIZED;
            }
            sb.append(pv5Var);
        }
        return sb.toString();
    }

    public vv5(EnumMap enumMap, int i) {
        EnumMap enumMap2 = new EnumMap(tv5.class);
        this.f17897a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f17898b = i;
    }
}
