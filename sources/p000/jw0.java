package p000;

import android.util.Log;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jw0 extends x44 {

    /* JADX INFO: renamed from: a */
    public final Object f8746a;

    /* JADX INFO: renamed from: b */
    public final String f8747b;

    /* JADX INFO: renamed from: c */
    public final int f8748c;

    /* JADX INFO: renamed from: d */
    public final ow3 f8749d;

    public jw0(Object obj, String str, xp0 xp0Var, int i) {
        Collection collectionAsList;
        obj.getClass();
        if (i == 0) {
            throw null;
        }
        this.f8746a = obj;
        this.f8747b = str;
        this.f8748c = i;
        ow3 ow3Var = new ow3(str + " value: " + obj, 1);
        StackTraceElement[] stackTrace = ow3Var.getStackTrace();
        stackTrace.getClass();
        int length = stackTrace.length + (-2);
        length = length < 0 ? 0 : length;
        if (length < 0) {
            C0522cg.m1951k(vc4.m10662o(length, "Requested element count ", " is less than zero."));
            throw null;
        }
        if (length == 0) {
            collectionAsList = mr0.f10746a;
        } else {
            int length2 = stackTrace.length;
            if (length >= length2) {
                collectionAsList = AbstractC2606oe.m8077c0(stackTrace);
            } else if (length == 1) {
                collectionAsList = jd1.m6413S(stackTrace[length2 - 1]);
            } else {
                collectionAsList = Arrays.asList(AbstractC2606oe.m8099o(stackTrace, length2 - length, length2));
                collectionAsList.getClass();
            }
        }
        ow3Var.setStackTrace((StackTraceElement[]) collectionAsList.toArray(new StackTraceElement[0]));
        this.f8749d = ow3Var;
    }

    @Override // p000.x44
    /* JADX INFO: renamed from: a */
    public final Object mo6604a() throws ow3 {
        int iM1357C = ba0.m1357C(this.f8748c);
        if (iM1357C == 0) {
            throw this.f8749d;
        }
        if (iM1357C != 1) {
            if (iM1357C == 2) {
                return null;
            }
            C0522cg.m1945e();
            return null;
        }
        Object obj = this.f8746a;
        obj.getClass();
        Log.d("n24", this.f8747b + " value: " + obj);
        return null;
    }

    @Override // p000.x44
    /* JADX INFO: renamed from: b */
    public final x44 mo6605b(String str, n91 n91Var) {
        return this;
    }
}
