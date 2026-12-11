package p000;

import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e83 implements go1 {

    /* JADX INFO: renamed from: a */
    public final uk1 f4147a;

    public e83(uk1 uk1Var) {
        uk1Var.getClass();
        this.f4147a = uk1Var;
    }

    /* JADX INFO: renamed from: a */
    public static final void m3331a(e83 e83Var, qw1 qw1Var, g83 g83Var, g83 g83Var2, String str, f83 f83Var) {
        e83Var.getClass();
        int i = t73.f15929a[qw1Var.ordinal()];
        if (i == 1) {
            g83Var.f5693b = new JSONArray(str);
            if (f83Var != null) {
                f83Var.f4882a = g83Var;
                return;
            } else {
                new f83(g83Var, null);
                return;
            }
        }
        if (i != 2) {
            return;
        }
        g83Var2.f5693b = new JSONArray(str);
        if (f83Var != null) {
            f83Var.f4883b = g83Var2;
        } else {
            new f83(null, g83Var2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3332b(ArrayList arrayList, JSONArray jSONArray, kw1 kw1Var) {
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    String string = jSONArray.getString(i);
                    string.getClass();
                    arrayList.add(new C2761ru(string, kw1Var));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m3333c(g73 g73Var, z80 z80Var) throws Throwable {
        kj0 kj0Var = in0.f7320a;
        Object objM11678K = ym4.m11678K(cj0.f2297b, new v73(this, g73Var, null), z80Var);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m3334d(z80 z80Var) {
        w73 w73Var;
        if (z80Var instanceof w73) {
            w73Var = (w73) z80Var;
            int i = w73Var.f18131d;
            if ((i & Integer.MIN_VALUE) != 0) {
                w73Var.f18131d = i - Integer.MIN_VALUE;
            } else {
                w73Var = new w73(this, z80Var);
            }
        } else {
            w73Var = new w73(this, z80Var);
        }
        Object obj = w73Var.f18129b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = w73Var.f18131d;
        if (i2 != 0) {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ArrayList arrayList = w73Var.f18128a;
            AbstractC2425a.m6890b(obj);
            return arrayList;
        }
        AbstractC2425a.m6890b(obj);
        ArrayList arrayList2 = new ArrayList();
        kj0 kj0Var = in0.f7320a;
        cj0 cj0Var = cj0.f2297b;
        y73 y73Var = new y73(this, arrayList2, null);
        w73Var.f18128a = arrayList2;
        w73Var.f18131d = 1;
        return ym4.m11678K(cj0Var, y73Var, w73Var) == coroutine_suspended ? coroutine_suspended : arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m3335e(String str, List list, z80 z80Var) {
        z73 z73Var;
        if (z80Var instanceof z73) {
            z73Var = (z73) z80Var;
            int i = z73Var.f20376d;
            if ((i & Integer.MIN_VALUE) != 0) {
                z73Var.f20376d = i - Integer.MIN_VALUE;
            } else {
                z73Var = new z73(this, z80Var);
            }
        } else {
            z73Var = new z73(this, z80Var);
        }
        Object obj = z73Var.f20374b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = z73Var.f20376d;
        if (i2 != 0) {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ArrayList arrayList = z73Var.f20373a;
            AbstractC2425a.m6890b(obj);
            return arrayList;
        }
        AbstractC2425a.m6890b(obj);
        ArrayList arrayList2 = new ArrayList();
        kj0 kj0Var = in0.f7320a;
        cj0 cj0Var = cj0.f2297b;
        b83 b83Var = new b83(list, str, this, arrayList2, null);
        z73Var.f20373a = arrayList2;
        z73Var.f20376d = 1;
        return ym4.m11678K(cj0Var, b83Var, z73Var) == coroutine_suspended ? coroutine_suspended : arrayList2;
    }
}
