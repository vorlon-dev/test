package p000;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ly0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qy0 f10264a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f10265b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly0(qy0 qy0Var, long j, Continuation<? super ly0> continuation) {
        super(2, continuation);
        this.f10264a = qy0Var;
        this.f10265b = j;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new ly0(this.f10264a, this.f10265b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((ly0) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        qy0 qy0Var = this.f10264a;
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        int i = 0;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i2 = qy0.f14449c;
            List listM9416f = qy0.m9416f(qy0Var.m9418e());
            Set setM9414b = qy0.m9414b(qy0Var, listM9416f, jCurrentTimeMillis);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listM9416f) {
                if (!setM9414b.contains(((ya0) obj2).f19547a)) {
                    arrayList.add(obj2);
                }
            }
            qy0.m9415c(qy0Var, arrayList, jCurrentTimeMillis);
            db0 db0Var = db0.f3562a;
            long j = this.f10265b;
            eb0 eb0Var = qy0Var.f14451b;
            db0Var.getClass();
            ArrayList<ya0> arrayListM2954f = db0.m2954f(listM9416f, jCurrentTimeMillis, j, eb0Var);
            if (arrayListM2954f.isEmpty()) {
                String str = "FileLogStore: no unrecognized files to purge in " + qy0Var.m9418e().getPath();
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, str, null);
                return new Integer(0);
            }
            ArrayList arrayList2 = new ArrayList();
            int i3 = 0;
            for (ya0 ya0Var : arrayListM2954f) {
                File fileM9418e = qy0Var.m9418e();
                String str2 = ya0Var.f19547a;
                if (new File(fileM9418e, str2).delete()) {
                    i3++;
                    arrayList2.add(str2);
                } else {
                    qd2.m9189d("FileLogStore: failed to purge unrecognized file " + str2);
                }
            }
            String str3 = "FileLogStore: purged " + i3 + " unrecognized file(s) in " + qy0Var.m9418e().getPath() + ": " + arrayList2;
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.INFO, str3, null);
            i = i3;
            return new Integer(i);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            qd2.m9189d("FileLogStore: deleteUnrecognizedEntries failed: " + th.getMessage());
        }
    }
}
