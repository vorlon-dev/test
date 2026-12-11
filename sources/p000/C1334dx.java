package p000;

/* JADX INFO: renamed from: dx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1334dx {
    public static final C0497bx Companion = new C0497bx();

    /* JADX INFO: renamed from: b */
    public static final C1289cx f3939b = new C1289cx();

    /* JADX INFO: renamed from: a */
    public final Object f3940a;

    /* JADX INFO: renamed from: a */
    public static final Throwable m3229a(Object obj) {
        C0449ax c0449ax = obj instanceof C0449ax ? (C0449ax) obj : null;
        if (c0449ax != null) {
            return c0449ax.f1173a;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m3230b(Object obj) {
        if (obj instanceof C1289cx) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1334dx) {
            return nz1.m7903b(this.f3940a, ((C1334dx) obj).f3940a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f3940a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f3940a;
        if (obj instanceof C0449ax) {
            return ((C0449ax) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
