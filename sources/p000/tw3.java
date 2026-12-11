package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class tw3 extends nz1 {
    /* JADX INFO: renamed from: R */
    public static qw3 m10159R(n91 n91Var, Object obj) {
        n91Var.getClass();
        return obj == null ? or0.f12860a : new tz0(new C2465le(obj, 22), n91Var);
    }

    /* JADX INFO: renamed from: S */
    public static Object m10160S(qw3 qw3Var) {
        qw3Var.getClass();
        Iterator it = qw3Var.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: T */
    public static tz0 m10161T(qw3 qw3Var, n91 n91Var) {
        qw3Var.getClass();
        n91Var.getClass();
        return new tz0(qw3Var, n91Var, 1);
    }

    /* JADX INFO: renamed from: U */
    public static List m10162U(qw3 qw3Var) {
        qw3Var.getClass();
        Iterator it = qw3Var.iterator();
        if (!it.hasNext()) {
            return mr0.f10746a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return jd1.m6413S(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
