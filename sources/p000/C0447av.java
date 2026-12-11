package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: av */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0447av {

    /* JADX INFO: renamed from: j */
    public static final C0447av f1111j;

    /* JADX INFO: renamed from: a */
    public final ih0 f1112a;

    /* JADX INFO: renamed from: b */
    public final Executor f1113b;

    /* JADX INFO: renamed from: c */
    public final AbstractC2932vu f1114c;

    /* JADX INFO: renamed from: d */
    public final String f1115d;

    /* JADX INFO: renamed from: e */
    public final Object[][] f1116e;

    /* JADX INFO: renamed from: f */
    public final List f1117f;

    /* JADX INFO: renamed from: g */
    public final Boolean f1118g;

    /* JADX INFO: renamed from: h */
    public final Integer f1119h;

    /* JADX INFO: renamed from: i */
    public final Integer f1120i;

    static {
        C2527ml c2527ml = new C2527ml(1);
        c2527ml.f10676v = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        c2527ml.f10677w = Collections.EMPTY_LIST;
        f1111j = new C0447av(c2527ml);
    }

    public C0447av(C2527ml c2527ml) {
        this.f1112a = (ih0) c2527ml.f10673d;
        this.f1113b = (Executor) c2527ml.f10674e;
        this.f1114c = (AbstractC2932vu) c2527ml.f10675f;
        this.f1115d = (String) c2527ml.f10671b;
        this.f1116e = (Object[][]) c2527ml.f10676v;
        this.f1117f = (List) c2527ml.f10677w;
        this.f1118g = (Boolean) c2527ml.f10678x;
        this.f1119h = (Integer) c2527ml.f10672c;
        this.f1120i = (Integer) c2527ml.f10679y;
    }

    /* JADX INFO: renamed from: b */
    public static C2527ml m1254b(C0447av c0447av) {
        C2527ml c2527ml = new C2527ml(1);
        c2527ml.f10673d = c0447av.f1112a;
        c2527ml.f10674e = c0447av.f1113b;
        c2527ml.f10675f = c0447av.f1114c;
        c2527ml.f10671b = c0447av.f1115d;
        c2527ml.f10676v = c0447av.f1116e;
        c2527ml.f10677w = c0447av.f1117f;
        c2527ml.f10678x = c0447av.f1118g;
        c2527ml.f10672c = c0447av.f1119h;
        c2527ml.f10679y = c0447av.f1120i;
        return c2527ml;
    }

    /* JADX INFO: renamed from: a */
    public final Object m1255a(C3108zu c3108zu) {
        jd1.m6448t(c3108zu, Constants.KEY);
        int i = 0;
        while (true) {
            Object[][] objArr = this.f1116e;
            if (i >= objArr.length) {
                return null;
            }
            Object[] objArr2 = objArr[i];
            if (c3108zu == objArr2[0]) {
                return objArr2[1];
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C0447av m1256c(int i) {
        jd1.m6433j(i, "invalid maxsize %s", i >= 0);
        C2527ml c2527mlM1254b = m1254b(this);
        c2527mlM1254b.f10672c = Integer.valueOf(i);
        return new C0447av(c2527mlM1254b);
    }

    /* JADX INFO: renamed from: d */
    public final C0447av m1257d(int i) {
        jd1.m6433j(i, "invalid maxsize %s", i >= 0);
        C2527ml c2527mlM1254b = m1254b(this);
        c2527mlM1254b.f10679y = Integer.valueOf(i);
        return new C0447av(c2527mlM1254b);
    }

    /* JADX INFO: renamed from: e */
    public final C0447av m1258e(C3108zu c3108zu, Object obj) {
        Object[][] objArr;
        jd1.m6448t(c3108zu, Constants.KEY);
        jd1.m6448t(obj, "value");
        C2527ml c2527mlM1254b = m1254b(this);
        int i = 0;
        while (true) {
            objArr = this.f1116e;
            if (i >= objArr.length) {
                i = -1;
                break;
            }
            if (c3108zu == objArr[i][0]) {
                break;
            }
            i++;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length + (i == -1 ? 1 : 0), 2);
        c2527mlM1254b.f10676v = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        Object[][] objArr3 = (Object[][]) c2527mlM1254b.f10676v;
        if (i == -1) {
            objArr3[objArr.length] = new Object[]{c3108zu, obj};
        } else {
            objArr3[i] = new Object[]{c3108zu, obj};
        }
        return new C0447av(c2527mlM1254b);
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f1112a, "deadline");
        u11VarM9565A.m10230b(null, "authority");
        u11VarM9565A.m10230b(this.f1114c, "callCredentials");
        Executor executor = this.f1113b;
        u11VarM9565A.m10230b(executor != null ? executor.getClass() : null, "executor");
        u11VarM9565A.m10230b(this.f1115d, "compressorName");
        u11VarM9565A.m10230b(Arrays.deepToString(this.f1116e), "customOptions");
        u11VarM9565A.m10231c("waitForReady", Boolean.TRUE.equals(this.f1118g));
        u11VarM9565A.m10230b(this.f1119h, "maxInboundMessageSize");
        u11VarM9565A.m10230b(this.f1120i, "maxOutboundMessageSize");
        u11VarM9565A.m10230b(this.f1117f, "streamTracerFactories");
        return u11VarM9565A.toString();
    }
}
