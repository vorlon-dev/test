package p000;

import android.content.Context;
import com.google.android.gms.internal.measurement.zzql;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a70 {

    /* JADX INFO: renamed from: a */
    public volatile Object f137a;

    /* JADX INFO: renamed from: b */
    public Object f138b;

    /* JADX INFO: renamed from: a */
    public n00 m186a(mb3 mb3Var) {
        m92 m92Var = ((eg2) this.f138b).f4371y;
        if (((eg2) this.f138b).f4324G.get()) {
            return ((eg2) this.f138b).f4322E;
        }
        if (m92Var == null) {
            ((eg2) this.f138b).f4359m.execute(new RunnableC0022af(this, 12));
            return ((eg2) this.f138b).f4322E;
        }
        n00 n00VarM6758f = kf1.m6758f(m92Var.mo3351a(mb3Var), Boolean.TRUE.equals(mb3Var.f10465a.f1118g));
        return n00VarM6758f != null ? n00VarM6758f : ((eg2) this.f138b).f4322E;
    }

    /* JADX INFO: renamed from: b */
    public void m187b(x60 x60Var) {
        jd1.m6448t(x60Var, "newState");
        if (((x60) this.f137a) == x60Var || ((x60) this.f137a) == x60.f18737e) {
            return;
        }
        this.f137a = x60Var;
        if (((ArrayList) this.f138b).isEmpty()) {
            return;
        }
        ArrayList<z60> arrayList = (ArrayList) this.f138b;
        this.f138b = new ArrayList();
        for (z60 z60Var : arrayList) {
            z60Var.f20358b.execute(z60Var.f20357a);
        }
    }

    /* JADX INFO: renamed from: c */
    public z36 m188c(final ay5 ay5Var) {
        final z26 z26Var = (z26) this.f137a;
        z26 z26Var2 = z36.f20280j;
        if (z26Var != z26Var2) {
            v45 v45Var = z36.f20279i;
            v45Var.getClass();
            final kf0 kf0Var = new kf0();
            kf0Var.f9157a = false;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) v45Var.f17465b;
            Context context = ay5Var.f1217b;
            String str = z26Var.f20261d;
            if (str == null) {
                str = (String) z26Var.f20258a.apply(context);
                z26Var.f20261d = str;
            }
            b36 b36Var = (b36) concurrentHashMap.computeIfAbsent(str, new Function() { // from class: u36
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    b36 b36Var2 = new b36(new z36(ay5Var, z26Var));
                    kf0Var.f9157a = true;
                    return b36Var2;
                }
            });
            if (kf0Var.f9157a) {
                zzql.zza(ay5Var.f1217b, new m75(v45Var, 11), new p06(1));
            }
            this.f138b = b36Var.f1289a;
            this.f137a = z26Var2;
        }
        return (z36) this.f138b;
    }
}
