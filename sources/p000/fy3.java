package p000;

import com.google.firebase.sessions.SessionData$Companion;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
@dx3
public final class fy3 {
    public static final SessionData$Companion Companion = new SessionData$Companion();

    /* JADX INFO: renamed from: d */
    public static final w52[] f5458d = {null, null, tx3.m10190r(i62.f6985a, new ep3(10))};

    /* JADX INFO: renamed from: a */
    public final iy3 f5459a;

    /* JADX INFO: renamed from: b */
    public final te4 f5460b;

    /* JADX INFO: renamed from: c */
    public final Map f5461c;

    public /* synthetic */ fy3(int i, iy3 iy3Var, te4 te4Var, Map map) {
        if (1 != (i & 1)) {
            u30.m10260U(i, 1, ey3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f5459a = iy3Var;
        if ((i & 2) == 0) {
            this.f5460b = null;
        } else {
            this.f5460b = te4Var;
        }
        if ((i & 4) == 0) {
            this.f5461c = null;
        } else {
            this.f5461c = map;
        }
    }

    /* JADX INFO: renamed from: a */
    public static fy3 m3981a(fy3 fy3Var, iy3 iy3Var, te4 te4Var, Map map, int i) {
        if ((i & 1) != 0) {
            iy3Var = fy3Var.f5459a;
        }
        if ((i & 2) != 0) {
            te4Var = fy3Var.f5460b;
        }
        if ((i & 4) != 0) {
            map = fy3Var.f5461c;
        }
        fy3Var.getClass();
        iy3Var.getClass();
        return new fy3(iy3Var, te4Var, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fy3)) {
            return false;
        }
        fy3 fy3Var = (fy3) obj;
        return nz1.m7903b(this.f5459a, fy3Var.f5459a) && nz1.m7903b(this.f5460b, fy3Var.f5460b) && nz1.m7903b(this.f5461c, fy3Var.f5461c);
    }

    public final int hashCode() {
        int iHashCode = this.f5459a.hashCode() * 31;
        te4 te4Var = this.f5460b;
        int iHashCode2 = (iHashCode + (te4Var == null ? 0 : Long.hashCode(te4Var.f16062a))) * 31;
        Map map = this.f5461c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.f5459a + ", backgroundTime=" + this.f5460b + ", processDataMap=" + this.f5461c + ')';
    }

    public fy3(iy3 iy3Var, te4 te4Var, Map map) {
        iy3Var.getClass();
        this.f5459a = iy3Var;
        this.f5460b = te4Var;
        this.f5461c = map;
    }
}
