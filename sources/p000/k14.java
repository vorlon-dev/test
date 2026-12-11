package p000;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k14 {

    /* JADX INFO: renamed from: a */
    public final eg0 f8851a;

    /* JADX INFO: renamed from: b */
    public final l14 f8852b;

    /* JADX INFO: renamed from: c */
    public final Context f8853c;

    /* JADX INFO: renamed from: d */
    public final String f8854d;

    /* JADX INFO: renamed from: e */
    public final bb4 f8855e;

    /* JADX INFO: renamed from: f */
    public final Set f8856f;

    public k14(Context context, String str, Set set, eg0 eg0Var, l14 l14Var) {
        context.getClass();
        set.getClass();
        is0 is0Var = new is0(10, context, str);
        this.f8851a = eg0Var;
        this.f8852b = l14Var;
        this.f8853c = context;
        this.f8854d = str;
        this.f8855e = new bb4(is0Var);
        this.f8856f = set == n14.f10923a ? null : new LinkedHashSet(set);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m6653a(Object obj, z80 z80Var) {
        j14 j14Var;
        if (z80Var instanceof j14) {
            j14Var = (j14) z80Var;
            int i = j14Var.f8111c;
            if ((i & Integer.MIN_VALUE) != 0) {
                j14Var.f8111c = i - Integer.MIN_VALUE;
            } else {
                j14Var = new j14(this, z80Var);
            }
        } else {
            j14Var = new j14(this, z80Var);
        }
        Object objInvoke = j14Var.f8109a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = j14Var.f8111c;
        boolean z = true;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objInvoke);
            j14Var.f8111c = 1;
            objInvoke = this.f8851a.invoke(obj, j14Var);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Boolean.FALSE;
        }
        Set set = this.f8856f;
        bb4 bb4Var = this.f8855e;
        if (set == null) {
            Map<String, ?> all = ((SharedPreferences) bb4Var.getValue()).getAll();
            all.getClass();
            if (all.isEmpty()) {
                z = false;
            }
        } else {
            SharedPreferences sharedPreferences = (SharedPreferences) bb4Var.getValue();
            if (set.isEmpty()) {
                z = false;
            } else {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (sharedPreferences.contains((String) it.next())) {
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
