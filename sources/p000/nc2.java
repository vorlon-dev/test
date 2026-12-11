package p000;

import android.util.Log;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nc2 implements jm1 {

    /* JADX INFO: renamed from: a */
    public final gm1 f11094a;

    /* JADX INFO: renamed from: b */
    public final dc2 f11095b;

    /* JADX INFO: renamed from: c */
    public final bc2 f11096c;

    public nc2(gm1 gm1Var, dc2 dc2Var, bc2 bc2Var) {
        gm1Var.getClass();
        dc2Var.getClass();
        bc2Var.getClass();
        this.f11094a = gm1Var;
        this.f11095b = dc2Var;
        this.f11096c = bc2Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.im1
    /* JADX INFO: renamed from: a */
    public final Object mo4970a(ic2 ic2Var, Continuation continuation) {
        mc2 mc2Var;
        if (continuation instanceof mc2) {
            mc2Var = (mc2) continuation;
            int i = mc2Var.f10482e;
            if ((i & Integer.MIN_VALUE) != 0) {
                mc2Var.f10482e = i - Integer.MIN_VALUE;
            } else {
                mc2Var = new mc2(this, continuation);
            }
        } else {
            mc2Var = new mc2(this, continuation);
        }
        Object objM3038a = mc2Var.f10480c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = mc2Var.f10482e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM3038a);
            mc2Var.f10478a = this;
            mc2Var.f10479b = ic2Var;
            mc2Var.f10482e = 1;
            objM3038a = this.f11095b.m3038a(mc2Var);
            if (objM3038a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ic2Var = mc2Var.f10479b;
            this = mc2Var.f10478a;
            AbstractC2425a.m6890b(objM3038a);
        }
        Map map = (Map) objM3038a;
        LinkedHashMap linkedHashMapM6508N = jh2.m6508N(this.f11096c.m1400a(), ic2Var.f7125c);
        kc2 kc2Var = ic2Var.f7123a;
        String str = ic2Var.f7124b;
        Long l = ic2Var.f7127e;
        rr0 rr0Var = new rr0(kc2Var, str, linkedHashMapM6508N, l != null ? l.longValue() : System.currentTimeMillis() * 1000000, ic2Var.f7126d);
        d73 d73Var = d73.f3497a;
        List listM6413S = jd1.m6413S(rr0Var);
        d73Var.getClass();
        byte[] bArrM2919a = d73.m2919a(map, listM6413S);
        qy0 qy0Var = (qy0) this.f11094a;
        eb0 eb0Var = qy0Var.f14451b;
        try {
            long length = bArrM2919a.length;
            long j = eb0Var.f4215d;
            String str2 = eb0Var.f4216e;
            if (length > j) {
                Log.w("OneSignal", "FileLogStore: refusing record of " + bArrM2919a.length + " bytes, over the " + eb0Var.f4215d + "-byte limit");
                C0522cg.m1953m("ILogFileStore.save returned false");
                return null;
            }
            File fileM9418e = qy0Var.m9418e();
            if (!fileM9418e.exists()) {
                fileM9418e.mkdirs();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            sb.append('-');
            sb.append(UUID.randomUUID());
            String string = sb.toString();
            File file = new File(fileM9418e, string + str2);
            File file2 = new File(fileM9418e, string.concat(str2 + ".tmp"));
            ym4.m11680M(file2, bArrM2919a);
            if (!file2.renameTo(file)) {
                ym4.m11680M(file, bArrM2919a);
                file2.delete();
            }
            Log.i("OneSignal", "FileLogStore: saved name=" + file.getName() + " bytes=" + bArrM2919a.length + " dir=" + fileM9418e.getPath());
            qy0Var.m9417d(fileM9418e, i15.m4788t(file.getName()));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            Log.w("OneSignal", "FileLogStore: save failed: " + th.getMessage());
        }
    }
}
