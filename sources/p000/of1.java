package p000;

import java.util.LinkedHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class of1 implements on0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11788a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11789b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f11790c;

    public /* synthetic */ of1(int i, Object obj, Object obj2) {
        this.f11788a = i;
        this.f11789b = obj;
        this.f11790c = obj2;
    }

    @Override // p000.on0
    public final void dispose() {
        switch (this.f11788a) {
            case 0:
                pf1 pf1Var = (pf1) this.f11789b;
                pf1Var.f13404b.removeCallbacks((bf4) this.f11790c);
                return;
            default:
                String str = (String) this.f11789b;
                C2845ts c2845ts = (C2845ts) this.f11790c;
                synchronized (sn2.f15596b) {
                    try {
                        sn2.Companion.getClass();
                        LinkedHashMap linkedHashMap = sn2.f15597c;
                        sn2 sn2Var = (sn2) linkedHashMap.get(str);
                        if (sn2Var != null) {
                            sn2Var.f15598a.remove(c2845ts);
                            if (sn2Var.f15598a.isEmpty()) {
                                linkedHashMap.remove(str);
                                sn2Var.stopWatching();
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
