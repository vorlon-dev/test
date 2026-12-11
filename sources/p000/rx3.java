package p000;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rx3 {

    /* JADX INFO: renamed from: a */
    public final String f15073a;

    /* JADX INFO: renamed from: b */
    public final Map f15074b;

    public rx3(String str, Map map) {
        jd1.m6448t(str, "policyName");
        this.f15073a = str;
        jd1.m6448t(map, "rawConfigValue");
        this.f15074b = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rx3) {
            rx3 rx3Var = (rx3) obj;
            if (this.f15073a.equals(rx3Var.f15073a) && this.f15074b.equals(rx3Var.f15074b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15073a, this.f15074b});
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f15073a, "policyName");
        u11VarM9565A.m10230b(this.f15074b, "rawConfigValue");
        return u11VarM9565A.toString();
    }
}
