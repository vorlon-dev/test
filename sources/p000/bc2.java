package p000;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bc2 {

    /* JADX INFO: renamed from: a */
    public final nm1 f1440a;

    public bc2(nm1 nm1Var) {
        nm1Var.getClass();
        this.f1440a = nm1Var;
    }

    /* JADX INFO: renamed from: a */
    public final Map m1400a() {
        List list;
        Object objInvoke;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = UUID.randomUUID().toString();
        string.getClass();
        linkedHashMap.put("log.record.uid", string);
        ld2 ld2Var = (ld2) this.f1440a;
        String str = (String) ld2Var.f9823r.getValue();
        Set set = ac2.f192a;
        if (str != null) {
            linkedHashMap.put("ossdk.app_id", str);
        }
        String str2 = (String) ld2Var.f9824s.getValue();
        if (str2 != null) {
            linkedHashMap.put("ossdk.onesignal_id", str2);
        }
        String str3 = (String) ld2Var.f9825t.getValue();
        if (str3 != null) {
            linkedHashMap.put("ossdk.push_subscription_id", str3);
        }
        linkedHashMap.put("app.state", ld2Var.m7182a());
        linkedHashMap.put("process.uptime", String.valueOf(SystemClock.uptimeMillis() - ld2.f9805z));
        String name = Thread.currentThread().getName();
        name.getClass();
        linkedHashMap.put("thread.name", name);
        try {
            qx0 qx0Var = ((jx0) ((el1) ld2Var.f9806a.invoke())).f8766c;
            wb3 wb3Var = qx0Var.f14431a;
            lx0 lx0Var = new lx0(qx0Var);
            synchronized (wb3Var) {
                objInvoke = lx0Var.invoke();
            }
            list = (List) objInvoke;
        } catch (Throwable unused) {
            list = mr0.f10746a;
        }
        if (!list.isEmpty()) {
            linkedHashMap.put("ossdk.feature_flags", h10.m4367I0(h10.m4380V0(list), ",", null, null, null, 62));
        }
        return jh2.m6514T(linkedHashMap);
    }
}
