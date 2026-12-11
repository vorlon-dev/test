package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jf3 implements lo1, fp1 {
    public static final C2364a Companion = new C2364a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f8395a;

    /* JADX INFO: renamed from: b */
    public final mp1 f8396b;

    /* JADX INFO: renamed from: c */
    public final Map f8397c;

    /* JADX INFO: renamed from: d */
    public final nt4 f8398d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f8399e;

    public jf3(ck1 ck1Var, mp1 mp1Var) {
        ck1Var.getClass();
        mp1Var.getClass();
        this.f8395a = ck1Var;
        this.f8396b = mp1Var;
        this.f8397c = jh2.m6506L(new c93("OneSignal", new LinkedHashMap()), new c93("GTPlayerPurchases", new LinkedHashMap()));
        this.f8398d = new nt4();
    }

    /* JADX INFO: renamed from: a */
    public final Object m6470a(String str, String str2, Class cls, Object obj) throws Exception {
        SharedPreferences sharedPreferences;
        if (!this.f8397c.containsKey(str)) {
            throw new Exception("Store not found: ".concat(str));
        }
        Object obj2 = this.f8397c.get(str);
        obj2.getClass();
        Map map = (Map) obj2;
        synchronized (map) {
            Object obj3 = map.get(str2);
            if (obj3 == null && !map.containsKey(str2)) {
                Unit unit = Unit.INSTANCE;
                synchronized (this) {
                    try {
                        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f8395a).f3046e;
                        context.getClass();
                        sharedPreferences = context.getSharedPreferences(str, 0);
                    } catch (Throwable unused) {
                        sharedPreferences = null;
                    }
                }
                if (sharedPreferences != null) {
                    try {
                        if (nz1.m7903b(cls, String.class)) {
                            return sharedPreferences.getString(str2, (String) obj);
                        }
                        if (nz1.m7903b(cls, Boolean.TYPE)) {
                            Boolean bool = (Boolean) obj;
                            return Boolean.valueOf(sharedPreferences.getBoolean(str2, bool != null ? bool.booleanValue() : false));
                        }
                        if (nz1.m7903b(cls, Integer.TYPE)) {
                            Integer num = (Integer) obj;
                            return Integer.valueOf(sharedPreferences.getInt(str2, num != null ? num.intValue() : 0));
                        }
                        if (nz1.m7903b(cls, Long.TYPE)) {
                            Long l = (Long) obj;
                            return Long.valueOf(sharedPreferences.getLong(str2, l != null ? l.longValue() : 0L));
                        }
                        if (nz1.m7903b(cls, Set.class)) {
                            return sharedPreferences.getStringSet(str2, (Set) obj);
                        }
                        return null;
                    } catch (Exception unused2) {
                    }
                }
                if (nz1.m7903b(cls, String.class)) {
                    return (String) obj;
                }
                if (nz1.m7903b(cls, Boolean.TYPE)) {
                    Boolean bool2 = (Boolean) obj;
                    return Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                }
                if (nz1.m7903b(cls, Integer.TYPE)) {
                    Integer num2 = (Integer) obj;
                    return Integer.valueOf(num2 != null ? num2.intValue() : 0);
                }
                if (nz1.m7903b(cls, Long.TYPE)) {
                    Long l2 = (Long) obj;
                    return Long.valueOf(l2 != null ? l2.longValue() : 0L);
                }
                if (nz1.m7903b(cls, Set.class)) {
                    return (Set) obj;
                }
                return null;
            }
            return obj3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Set m6471b(String str) {
        return (Set) m6470a("OneSignal", str, Set.class, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m6472c(String str, String str2, Object obj) {
        if (!this.f8397c.containsKey(str)) {
            throw new Exception("Store not found: ".concat(str));
        }
        Object obj2 = this.f8397c.get(str);
        obj2.getClass();
        Map map = (Map) obj2;
        synchronized (map) {
            map.put(str2, obj);
            Unit unit = Unit.INSTANCE;
        }
        String strM7634j = n32.m7634j("OneSignal: PreferencesService queued write for store=", str, " key=", str2);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strM7634j, null);
        this.f8398d.m7827a();
    }

    @Override // p000.fp1
    public final void start() {
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "OneSignal: PreferencesService starting async write loop", null);
        xd4.m11260b(new kf3(this, null));
    }

    /* JADX INFO: renamed from: jf3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2364a {
        public /* synthetic */ C2364a(si0 si0Var) {
            this();
        }

        private C2364a() {
        }
    }
}
