package p000;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class en5 implements by5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qp5 f4487a;

    public en5(qp5 qp5Var) {
        this.f4487a = qp5Var;
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: a */
    public final void mo1503a(Bundle bundle) {
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new wn5(qp5Var, bundle, 0));
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: b */
    public final void mo1504b(String str) {
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new zn5(qp5Var, str, 2));
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: c */
    public final void mo1505c(String str, String str2, Bundle bundle) {
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new un5(qp5Var, str, str2, bundle, true));
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: d */
    public final void mo1506d(String str) {
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new zn5(qp5Var, str, 1));
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: e */
    public final int mo1507e(String str) {
        mm5 mm5Var = new mm5();
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new io5(qp5Var, str, mm5Var, 2));
        Integer num = (Integer) mm5.m7537Q(mm5Var.m7540u(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: f */
    public final Map mo1508f(String str, String str2, boolean z) {
        mm5 mm5Var = new mm5();
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new un5(qp5Var, str, str2, z, mm5Var));
        Bundle bundleM7540u = mm5Var.m7540u(5000L);
        if (bundleM7540u == null || bundleM7540u.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleM7540u.size());
        for (String str3 : bundleM7540u.keySet()) {
            Object obj = bundleM7540u.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: g */
    public final void mo1509g(String str, String str2, Bundle bundle) {
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new xn5(qp5Var, str, str2, bundle, 0));
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: h */
    public final List mo1510h(String str, String str2) {
        mm5 mm5Var = new mm5();
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new xn5(qp5Var, str, str2, mm5Var, 1));
        List list = (List) mm5.m7537Q(mm5Var.m7540u(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    @Override // p000.by5
    public final String zzh() {
        mm5 mm5Var = new mm5();
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new mo5(qp5Var, mm5Var, 3, false));
        return mm5Var.m7539c(500L);
    }

    @Override // p000.by5
    public final String zzi() {
        mm5 mm5Var = new mm5();
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new mo5(qp5Var, mm5Var, 4, false));
        return mm5Var.m7539c(500L);
    }

    @Override // p000.by5
    public final String zzj() {
        mm5 mm5Var = new mm5();
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new mo5(qp5Var, mm5Var, 1));
        return mm5Var.m7539c(50L);
    }

    @Override // p000.by5
    public final String zzk() {
        mm5 mm5Var = new mm5();
        qp5 qp5Var = this.f4487a;
        qp5Var.m9313a(new mo5(qp5Var, mm5Var, 0));
        return mm5Var.m7539c(500L);
    }

    @Override // p000.by5
    public final long zzl() {
        return this.f4487a.m9315d();
    }
}
