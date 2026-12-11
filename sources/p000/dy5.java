package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dy5 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3978a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f3979b;

    public /* synthetic */ dy5(Context context, int i) {
        this.f3978a = i;
        this.f3979b = context;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f3978a;
        Context context = this.f3979b;
        switch (i) {
            case 0:
                Object obj = ay5.f1212j;
                final C0017ab c0017ab = new C0017ab();
                c0017ab.f179a = context;
                context.getClass();
                if (((x94) c0017ab.f180b) == null) {
                    c0017ab.f180b = ay5.f1215m;
                }
                final int i2 = 1;
                if (((x94) c0017ab.f181c) == null) {
                    c0017ab.f181c = jd1.m6414T(new dy5((Context) c0017ab.f179a, i2));
                }
                if (((yx5) c0017ab.f182d) == null) {
                    c0017ab.f182d = new x94() { // from class: yx5
                        @Override // p000.x94
                        public final Object get() {
                            int i3 = i2;
                            C0017ab c0017ab2 = c0017ab;
                            switch (i3) {
                                case 0:
                                    Context context2 = (Context) c0017ab2.f179a;
                                    Object obj2 = ay5.f1212j;
                                    try {
                                        ApplicationInfo applicationInfo = context2.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
                                        applicationInfo.getClass();
                                        return new of3(applicationInfo);
                                    } catch (PackageManager.NameNotFoundException unused) {
                                        return C1551i.f6878a;
                                    }
                                default:
                                    return new of3(new b56((x94) c0017ab2.f180b));
                            }
                        }
                    };
                }
                final int i3 = 0;
                if (((x94) c0017ab.f183e) == null) {
                    Context context2 = (Context) c0017ab.f179a;
                    ArrayList arrayList = new ArrayList();
                    n66 n66Var = new n66(new tq0(context2, 1));
                    new ConcurrentHashMap();
                    Collections.addAll(arrayList, n66Var, new s66());
                    c0017ab.f183e = jd1.m6414T(new fy5(arrayList, i3));
                }
                if (((yx5) c0017ab.f184f) == null) {
                    c0017ab.f184f = new x94() { // from class: yx5
                        @Override // p000.x94
                        public final Object get() {
                            int i4 = i3;
                            C0017ab c0017ab2 = c0017ab;
                            switch (i4) {
                                case 0:
                                    Context context3 = (Context) c0017ab2.f179a;
                                    Object obj2 = ay5.f1212j;
                                    try {
                                        ApplicationInfo applicationInfo = context3.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
                                        applicationInfo.getClass();
                                        return new of3(applicationInfo);
                                    } catch (PackageManager.NameNotFoundException unused) {
                                        return C1551i.f6878a;
                                    }
                                default:
                                    return new of3(new b56((x94) c0017ab2.f180b));
                            }
                        }
                    };
                }
                return new ay5((Context) c0017ab.f179a, (x94) c0017ab.f180b, (x94) c0017ab.f181c, (yx5) c0017ab.f182d, (x94) c0017ab.f183e, (yx5) c0017ab.f184f);
            case 1:
                Object obj2 = ay5.f1212j;
                return new uz5(new tw5(this.f3979b, null, iw5.f7579a, InterfaceC2596o9.f11668g, ae1.f230c));
            default:
                Object obj3 = qy5.f14463a;
                return vx5.m10780u(context);
        }
    }
}
