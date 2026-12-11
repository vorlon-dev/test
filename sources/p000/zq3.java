package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zq3 {

    /* JADX INFO: renamed from: a */
    public final Context f20680a;

    /* JADX INFO: renamed from: b */
    public final String f20681b;

    /* JADX INFO: renamed from: f */
    public Executor f20685f;

    /* JADX INFO: renamed from: g */
    public Executor f20686g;

    /* JADX INFO: renamed from: h */
    public qh2 f20687h;

    /* JADX INFO: renamed from: i */
    public boolean f20688i;

    /* JADX INFO: renamed from: l */
    public boolean f20691l;

    /* JADX INFO: renamed from: p */
    public HashSet f20695p;

    /* JADX INFO: renamed from: c */
    public final ArrayList f20682c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f20683d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final ArrayList f20684e = new ArrayList();

    /* JADX INFO: renamed from: j */
    public final int f20689j = 1;

    /* JADX INFO: renamed from: k */
    public boolean f20690k = true;

    /* JADX INFO: renamed from: m */
    public final long f20692m = -1;

    /* JADX INFO: renamed from: n */
    public final r55 f20693n = new r55(23);

    /* JADX INFO: renamed from: o */
    public final LinkedHashSet f20694o = new LinkedHashSet();

    public zq3(Context context, String str) {
        this.f20680a = context;
        this.f20681b = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m12031a(xl2... xl2VarArr) {
        if (this.f20695p == null) {
            this.f20695p = new HashSet();
        }
        for (xl2 xl2Var : xl2VarArr) {
            HashSet hashSet = this.f20695p;
            hashSet.getClass();
            hashSet.add(Integer.valueOf(xl2Var.f19049a));
            HashSet hashSet2 = this.f20695p;
            hashSet2.getClass();
            hashSet2.add(Integer.valueOf(xl2Var.f19050b));
        }
        this.f20693n.m9457e((xl2[]) Arrays.copyOf(xl2VarArr, xl2VarArr.length));
    }
}
