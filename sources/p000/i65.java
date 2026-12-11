package p000;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i65 {

    /* JADX INFO: renamed from: d */
    public static final xr1 f7012d = xr1.m11375i(3, "_syn", "_err", "_el");

    /* JADX INFO: renamed from: a */
    public String f7013a;

    /* JADX INFO: renamed from: b */
    public final long f7014b;

    /* JADX INFO: renamed from: c */
    public final HashMap f7015c;

    public i65(String str, long j, HashMap map) {
        this.f7013a = str;
        this.f7014b = j;
        HashMap map2 = new HashMap();
        this.f7015c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m4824b(Object obj, Object obj2, String str) {
        if (f7012d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final i65 clone() {
        return new i65(this.f7013a, this.f7014b, new HashMap(this.f7015c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i65)) {
            return false;
        }
        i65 i65Var = (i65) obj;
        if (this.f7014b == i65Var.f7014b && this.f7013a.equals(i65Var.f7013a)) {
            return this.f7015c.equals(i65Var.f7015c);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f7013a.hashCode() * 31;
        long j = this.f7014b;
        return this.f7015c.hashCode() + ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31);
    }

    public final String toString() {
        String str = this.f7013a;
        String string = this.f7015c.toString();
        int length = String.valueOf(str).length();
        long j = this.f7014b;
        StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(j).length() + 9 + string.length() + 1);
        sb.append("Event{name='");
        sb.append(str);
        sb.append("', timestamp=");
        sb.append(j);
        sb.append(", params=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }
}
