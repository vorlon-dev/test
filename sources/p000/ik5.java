package p000;

import android.os.Bundle;
import io.ktor.sse.ServerSentEventKt;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ik5 {

    /* JADX INFO: renamed from: f */
    public static final ik5 f7281f = new ik5((Boolean) null, 100, (Boolean) null, (String) null);

    /* JADX INFO: renamed from: a */
    public final int f7282a;

    /* JADX INFO: renamed from: b */
    public final String f7283b;

    /* JADX INFO: renamed from: c */
    public final Boolean f7284c;

    /* JADX INFO: renamed from: d */
    public final String f7285d;

    /* JADX INFO: renamed from: e */
    public final EnumMap f7286e;

    public ik5(Boolean bool, int i, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(tv5.class);
        this.f7286e = enumMap;
        enumMap.put(tv5.AD_USER_DATA, bool == null ? pv5.UNINITIALIZED : bool.booleanValue() ? pv5.GRANTED : pv5.DENIED);
        this.f7282a = i;
        this.f7283b = m4956d();
        this.f7284c = bool2;
        this.f7285d = str;
    }

    /* JADX INFO: renamed from: b */
    public static ik5 m4953b(String str) {
        if (str == null || str.length() <= 0) {
            return f7281f;
        }
        String[] strArrSplit = str.split(ServerSentEventKt.COLON);
        int i = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(tv5.class);
        tv5[] tv5VarArr = rv5.DMA.f15043a;
        int length = tv5VarArr.length;
        int i2 = 1;
        int i3 = 0;
        while (i3 < length) {
            enumMap.put(tv5VarArr[i3], vv5.m10741e(strArrSplit[i2].charAt(0)));
            i3++;
            i2++;
        }
        return new ik5(enumMap, i, (Boolean) null, (String) null);
    }

    /* JADX INFO: renamed from: c */
    public static ik5 m4954c(int i, Bundle bundle) {
        if (bundle == null) {
            return new ik5((Boolean) null, i, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(tv5.class);
        for (tv5 tv5Var : rv5.DMA.f15043a) {
            enumMap.put(tv5Var, vv5.m10740d(bundle.getString(tv5Var.f16534a)));
        }
        return new ik5(enumMap, i, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    /* JADX INFO: renamed from: a */
    public final pv5 m4955a() {
        pv5 pv5Var = (pv5) this.f7286e.get(tv5.AD_USER_DATA);
        return pv5Var == null ? pv5.UNINITIALIZED : pv5Var;
    }

    /* JADX INFO: renamed from: d */
    public final String m4956d() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7282a);
        for (tv5 tv5Var : rv5.DMA.f15043a) {
            sb.append(ServerSentEventKt.COLON);
            sb.append(vv5.m10742h((pv5) this.f7286e.get(tv5Var)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ik5)) {
            return false;
        }
        ik5 ik5Var = (ik5) obj;
        if (this.f7283b.equalsIgnoreCase(ik5Var.f7283b) && Objects.equals(this.f7284c, ik5Var.f7284c)) {
            return Objects.equals(this.f7285d, ik5Var.f7285d);
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Boolean bool = this.f7284c;
        if (bool == null) {
            i = 3;
        } else {
            i = true != bool.booleanValue() ? 13 : 7;
        }
        String str = this.f7285d;
        return ((str == null ? 17 : str.hashCode()) * 137) + this.f7283b.hashCode() + (i * 29);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(vv5.m10737a(this.f7282a));
        for (tv5 tv5Var : rv5.DMA.f15043a) {
            sb.append(",");
            sb.append(tv5Var.f16534a);
            sb.append("=");
            pv5 pv5Var = (pv5) this.f7286e.get(tv5Var);
            if (pv5Var == null) {
                sb.append("uninitialized");
            } else {
                int iOrdinal = pv5Var.ordinal();
                if (iOrdinal == 0) {
                    sb.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb.append("denied");
                } else if (iOrdinal == 3) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.f7284c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.f7285d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    public ik5(EnumMap enumMap, int i, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(tv5.class);
        this.f7286e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f7282a = i;
        this.f7283b = m4956d();
        this.f7284c = bool;
        this.f7285d = str;
    }
}
