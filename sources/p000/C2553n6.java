package p000;

import androidx.window.extensions.layout.WindowLayoutComponent;

/* JADX INFO: renamed from: n6 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2553n6 extends o52 implements l91 {

    /* JADX INFO: renamed from: b */
    public static final C2553n6 f10983b;

    /* JADX INFO: renamed from: c */
    public static final C2553n6 f10984c;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10985a;

    static {
        int i = 0;
        f10983b = new C2553n6(i, 0);
        f10984c = new C2553n6(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2553n6(int i, int i2) {
        super(i);
        this.f10985a = i2;
    }

    @Override // p000.l91
    public final Object invoke() {
        WindowLayoutComponent windowLayoutComponentM12040a;
        Object kv0Var;
        switch (this.f10985a) {
            case 0:
                mk3 mk3Var = nk3.f11211a;
                return Integer.valueOf(nk3.f11212b.mo7875h().nextInt(2147418112) + 65536);
            default:
                try {
                    ClassLoader classLoader = jv4.class.getClassLoader();
                    zs3 zs3Var = classLoader != null ? new zs3(classLoader, new q70(classLoader)) : null;
                    if (zs3Var == null || (windowLayoutComponentM12040a = zs3Var.m12040a()) == null) {
                        return null;
                    }
                    gv0 gv0Var = hv0.Companion;
                    classLoader.getClass();
                    q70 q70Var = new q70(classLoader);
                    gv0Var.getClass();
                    int iM7578a = mv0.m7578a();
                    if (iM7578a >= 2) {
                        kv0Var = new lv0(windowLayoutComponentM12040a);
                    } else {
                        kv0Var = iM7578a == 1 ? new kv0(windowLayoutComponentM12040a, q70Var) : new iv0();
                    }
                    return kv0Var;
                } catch (Throwable unused) {
                    iv4 iv4Var = iv4.f7553a;
                    return null;
                }
        }
    }
}
