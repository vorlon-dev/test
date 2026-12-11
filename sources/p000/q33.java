package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.io.File;
import java.util.ArrayList;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class q33 implements fp1 {
    private static final C2688a Companion = new C2688a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f13831a;

    /* JADX INFO: renamed from: b */
    public final el1 f13832b;

    public q33(ck1 ck1Var, el1 el1Var) {
        ck1Var.getClass();
        el1Var.getClass();
        this.f13831a = ck1Var;
        this.f13832b = el1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12, types: [mr0] */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX INFO: renamed from: a */
    public static final void m9026a(q33 q33Var, String str) {
        ?? arrayList;
        q33Var.getClass();
        try {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) q33Var.f13831a).f3046e;
            context.getClass();
            String strM8882u = pd6.m8882u(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            File[] fileArrListFiles = new File(strM8882u).listFiles();
            if (fileArrListFiles != null) {
                ArrayList<File> arrayList2 = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        arrayList2.add(file);
                    }
                }
                arrayList = new ArrayList(j10.m6215t0(arrayList2, 10));
                for (File file2 : arrayList2) {
                    String name = file2.getName();
                    name.getClass();
                    long jLastModified = file2.lastModified();
                    Long lValueOf = Long.valueOf(jLastModified);
                    if (jLastModified <= 0) {
                        lValueOf = null;
                    }
                    arrayList.add(new ya0(name, lValueOf, file2.length()));
                }
            } else {
                arrayList = 0;
            }
            if (arrayList == 0) {
                arrayList = mr0.f10746a;
            }
            db0.f3562a.getClass();
            String strM2950b = db0.m2950b(str, strM8882u, arrayList, jCurrentTimeMillis, db0.f3563b);
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, strM2950b, null);
        } catch (Throwable th) {
            String strM7638n = n32.m7638n(th, new StringBuilder("OneSignal: Crash storage inventory failed: "));
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.WARN, strM7638n, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: b */
    public static final Object m9027b(q33 q33Var, z80 z80Var) throws Throwable {
        r33 r33Var;
        oc2 oc2Var;
        Throwable th;
        q33Var.getClass();
        if (z80Var instanceof r33) {
            r33Var = (r33) z80Var;
            int i = r33Var.f14555e;
            if ((i & Integer.MIN_VALUE) != 0) {
                r33Var.f14555e = i - Integer.MIN_VALUE;
            } else {
                r33Var = new r33(q33Var, z80Var);
            }
        } else {
            r33Var = new r33(q33Var, z80Var);
        }
        Object obj = r33Var.f14553c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = r33Var.f14555e;
        if (i2 != 0) {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oc2 oc2Var2 = r33Var.f14552b;
            q33 q33Var2 = r33Var.f14551a;
            try {
                AbstractC2425a.m6890b(obj);
                oc2Var = oc2Var2;
                q33Var = q33Var2;
                q33Var.getClass();
                m9028c(oc2Var);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                oc2Var = oc2Var2;
                q33Var = q33Var2;
                q33Var.getClass();
                m9028c(oc2Var);
                throw th;
            }
        }
        AbstractC2425a.m6890b(obj);
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) q33Var.f13831a).f3046e;
        context.getClass();
        ld2 ld2VarM8868h = pd6.m8868h(context, new t33(q33Var));
        C2991x8 c2991x8 = new C2991x8();
        a53 a53Var = new a53(c2991x8, new s33(ld2VarM8868h));
        cd2.f2184a.getClass();
        oc2Var = new oc2(ld2VarM8868h, a53Var, new dc2(ld2VarM8868h), new bc2(ld2VarM8868h), null, null, 48, null);
        try {
            sb2 sb2Var = new sb2(ld2VarM8868h, oc2Var, new qy0((String) ld2VarM8868h.f9826u.getValue()), c2991x8);
            r33Var.f14551a = q33Var;
            r33Var.f14552b = oc2Var;
            r33Var.f14555e = 1;
            if (sb2Var.m9802d(r33Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            q33Var.getClass();
            m9028c(oc2Var);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            q33Var.getClass();
            m9028c(oc2Var);
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m9028c(km1 km1Var) {
        try {
            ((oc2) km1Var).m8032f();
        } catch (Throwable th) {
            String strM7638n = n32.m7638n(th, new StringBuilder("OneSignal: Crash uploader telemetry failed to shut down: "));
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, strM7638n, th);
        }
    }

    @Override // p000.fp1
    public final void start() {
        y13.f19326a.getClass();
        if (y13.f19327b) {
            b43 b43Var = b43.f1297a;
            u33 u33Var = new u33(this, null);
            b43Var.getClass();
            b43.m1326c(u33Var);
        }
    }

    /* JADX INFO: renamed from: q33$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2688a {
        public /* synthetic */ C2688a(si0 si0Var) {
            this();
        }

        private C2688a() {
        }
    }
}
