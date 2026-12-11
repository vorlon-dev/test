package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class if6 {

    /* JADX INFO: renamed from: a */
    public final String f7178a;

    /* JADX INFO: renamed from: b */
    public final Class f7179b;

    /* JADX INFO: renamed from: c */
    public final boolean f7180c;

    /* JADX INFO: renamed from: d */
    public final boolean f7181d;

    /* JADX INFO: renamed from: e */
    public final long f7182e;

    public if6(String str, Class cls, boolean z, boolean z2) {
        char cCharAt = str.charAt(0);
        if ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z')) {
            C0522cg.m1952l("identifier must start with an ASCII letter: ".concat(str));
            throw null;
        }
        for (int i = 1; i < str.length(); i++) {
            char cCharAt2 = str.charAt(i);
            if ((cCharAt2 < 'a' || cCharAt2 > 'z') && ((cCharAt2 < 'A' || cCharAt2 > 'Z') && ((cCharAt2 < '0' || cCharAt2 > '9') && cCharAt2 != '_'))) {
                C0522cg.m1952l("identifier must contain only ASCII letters, digits or underscore: ".concat(str));
                throw null;
            }
        }
        this.f7178a = str;
        this.f7179b = cls;
        this.f7180c = z;
        this.f7181d = z2;
        int iIdentityHashCode = System.identityHashCode(this);
        long j = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            j |= 1 << (iIdentityHashCode & 63);
            iIdentityHashCode >>>= 6;
        }
        this.f7182e = j;
    }

    /* JADX INFO: renamed from: a */
    public void mo4147a(Iterator it, mg6 mg6Var) {
        while (it.hasNext()) {
            mo4148b(it.next(), mg6Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo4148b(Object obj, mg6 mg6Var) {
        mg6Var.m7478a(obj, this.f7178a);
    }

    public final String toString() {
        String name = getClass().getName();
        String name2 = this.f7179b.getName();
        int length = name.length();
        int length2 = name2.length();
        String str = this.f7178a;
        StringBuilder sb = new StringBuilder(str.length() + length + 1 + 1 + length2 + 1);
        ba0.m1356B(sb, name, "/", str, "[");
        return vc4.m10665r(sb, name2, "]");
    }
}
