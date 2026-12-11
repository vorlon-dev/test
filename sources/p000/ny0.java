package p000;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ny0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qy0 f11453a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f11454b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny0(qy0 qy0Var, long j, Continuation<? super ny0> continuation) {
        super(2, continuation);
        this.f11453a = qy0Var;
        this.f11454b = j;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new ny0(this.f11453a, this.f11454b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((ny0) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        long j;
        int i3;
        ny0 ny0Var = this;
        qy0 qy0Var = ny0Var.f11453a;
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i4 = qy0.f14449c;
            File fileM9418e = qy0Var.m9418e();
            eb0 eb0Var = qy0Var.f14451b;
            List<ya0> listM9416f = qy0.m9416f(fileM9418e);
            Set setM9414b = qy0.m9414b(qy0Var, listM9416f, jCurrentTimeMillis);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listM9416f) {
                if (!setM9414b.contains(((ya0) obj2).f19547a)) {
                    arrayList.add(obj2);
                }
            }
            Set setM9415c = qy0.m9415c(qy0Var, arrayList, jCurrentTimeMillis);
            LinkedHashSet linkedHashSetM4784p = i15.m4784p(setM9414b, setM9415c);
            ArrayList<ya0> arrayList2 = new ArrayList();
            for (Object obj3 : listM9416f) {
                ya0 ya0Var = (ya0) obj3;
                db0 db0Var = db0.f3562a;
                String str = ya0Var.f19547a;
                db0Var.getClass();
                eb0Var.getClass();
                if (v74.m10598L0(str, eb0Var.f4216e, false) && !linkedHashSetM4784p.contains(ya0Var.f19547a)) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList(j10.m6215t0(arrayList2, 10));
            for (ya0 ya0Var2 : arrayList2) {
                db0.f3562a.getClass();
                arrayList3.add(new c93(ya0Var2, db0.m2949a(ya0Var2, eb0Var)));
            }
            if (arrayList3.isEmpty()) {
                i = 0;
            } else {
                Iterator it = arrayList3.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((Long) ((c93) it.next()).f2127b) == null && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                i2 = i;
                j = ny0Var.f11454b;
                if (!zHasNext) {
                    break;
                }
                Object next = it2.next();
                Long l = (Long) ((c93) next).f2127b;
                if (l != null && jCurrentTimeMillis - l.longValue() >= j) {
                    arrayList4.add(next);
                }
                ny0Var = this;
                i = i2;
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                u64 u64VarM9413a = qy0.m9413a(qy0Var, new File(qy0Var.m9418e(), ((ya0) ((c93) it3.next()).f2126a).f19547a));
                if (u64VarM9413a != null) {
                    arrayList5.add(u64VarM9413a);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("FileLogStore: listReadable minAgeMs=");
            sb.append(j);
            sb.append(" total=");
            sb.append(listM9416f.size());
            sb.append(" suffix=");
            sb.append(arrayList2.size());
            sb.append(" readable=");
            sb.append(arrayList5.size());
            sb.append(" expired=");
            sb.append(setM9414b.size());
            sb.append(" overCap=");
            sb.append(setM9415c.size());
            sb.append(" undatable=");
            sb.append(i2);
            sb.append(" legacy=");
            if (listM9416f.isEmpty()) {
                i3 = 0;
            } else {
                int i5 = 0;
                for (ya0 ya0Var3 : listM9416f) {
                    db0 db0Var2 = db0.f3562a;
                    String str2 = ya0Var3.f19547a;
                    db0Var2.getClass();
                    eb0Var.getClass();
                    if (!v74.m10598L0(str2, eb0Var.f4216e, false) && (i5 = i5 + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
                i3 = i5;
            }
            sb.append(i3);
            String string = sb.toString();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, string, null);
            return arrayList5;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            qd2.m9189d("FileLogStore: listReadable failed: " + th.getMessage());
            return mr0.f10746a;
        }
    }
}
