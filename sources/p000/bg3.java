package p000;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bg3 {

    /* JADX INFO: renamed from: a */
    public final Context f1520a;

    /* JADX INFO: renamed from: b */
    public final bb4 f1521b;

    /* JADX INFO: renamed from: c */
    public final int f1522c;

    /* JADX INFO: renamed from: d */
    public final bb4 f1523d;

    /* JADX INFO: renamed from: e */
    public final bb4 f1524e;

    /* JADX INFO: renamed from: f */
    public boolean f1525f;

    public bg3(Context context, kq4 kq4Var) {
        context.getClass();
        kq4Var.getClass();
        this.f1520a = context;
        final int i = 0;
        this.f1521b = new bb4(new l91(this) { // from class: ag3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ bg3 f298b;

            {
                this.f298b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                int i2 = i;
                bg3 bg3Var = this.f298b;
                switch (i2) {
                    case 0:
                        return ((cg3) bg3Var.f1524e.getValue()).f2240a;
                    default:
                        return AbstractC2985x2.m11158e(bg3Var.f1520a);
                }
            }
        });
        this.f1522c = Process.myPid();
        this.f1523d = new bb4(new C2465le(kq4Var, 15));
        final int i2 = 1;
        this.f1524e = new bb4(new l91(this) { // from class: ag3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ bg3 f298b;

            {
                this.f298b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                int i3 = i2;
                bg3 bg3Var = this.f298b;
                switch (i3) {
                    case 0:
                        return ((cg3) bg3Var.f1524e.getValue()).f2240a;
                    default:
                        return AbstractC2985x2.m11158e(bg3Var.f1520a);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final String m1457a() {
        return (String) this.f1521b.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final Map m1458b(Map map) {
        bb4 bb4Var = this.f1523d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(m1457a(), new zf3(Process.myPid(), (String) bb4Var.getValue()));
            return jh2.m6514T(linkedHashMap);
        }
        Map mapSingletonMap = Collections.singletonMap(m1457a(), new zf3(Process.myPid(), (String) bb4Var.getValue()));
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }
}
