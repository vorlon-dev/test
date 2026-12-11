package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class we0 implements Comparable, Serializable {

    /* JADX INFO: renamed from: c */
    public static final we0 f18257c = new we0("", 0);

    /* JADX INFO: renamed from: d */
    public static final we0 f18258d = new we0("", 1);

    /* JADX INFO: renamed from: a */
    public final Comparable f18259a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f18260b;

    public we0(Comparable comparable, int i) {
        this.f18260b = i;
        this.f18259a = comparable;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int m10996b(we0 we0Var) {
        switch (this.f18260b) {
            case 0:
                return we0Var == this ? 0 : 1;
            case 1:
                return we0Var == this ? 0 : -1;
            default:
                if (we0Var == f18258d) {
                    return 1;
                }
                if (we0Var == f18257c) {
                    return -1;
                }
                Comparable comparable = we0Var.f18259a;
                sk3 sk3Var = sk3.f15504c;
                int iCompareTo = this.f18259a.compareTo(comparable);
                return iCompareTo != 0 ? iCompareTo : Boolean.compare(false, false);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10997c(StringBuilder sb) {
        switch (this.f18260b) {
            case 0:
                throw new AssertionError();
            case 1:
                sb.append("(-∞");
                return;
            default:
                sb.append('[');
                sb.append(this.f18259a);
                return;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        switch (this.f18260b) {
            case 0:
                return ((we0) obj) == this ? 0 : 1;
            case 1:
                return ((we0) obj) == this ? 0 : -1;
            default:
                return m10996b(obj);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10998d(StringBuilder sb) {
        switch (this.f18260b) {
            case 0:
                sb.append("+∞)");
                return;
            case 1:
                throw new AssertionError();
            default:
                sb.append(this.f18259a);
                sb.append(')');
                return;
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10999e(Comparable comparable) {
        switch (this.f18260b) {
            case 0:
                return false;
            case 1:
                return true;
            default:
                sk3 sk3Var = sk3.f15504c;
                return this.f18259a.compareTo(comparable) <= 0;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof we0) {
            try {
                if (m10996b((we0) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        switch (this.f18260b) {
            case 0:
                return System.identityHashCode(this);
            case 1:
                return System.identityHashCode(this);
            default:
                return this.f18259a.hashCode();
        }
    }

    public final String toString() {
        switch (this.f18260b) {
            case 0:
                return "+∞";
            case 1:
                return "-∞";
            default:
                return "\\" + this.f18259a + "/";
        }
    }
}
