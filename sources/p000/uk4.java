package p000;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uk4 {

    /* JADX INFO: renamed from: b */
    public final View f17061b;

    /* JADX INFO: renamed from: a */
    public final HashMap f17060a = new HashMap();

    /* JADX INFO: renamed from: c */
    public final ArrayList f17062c = new ArrayList();

    public uk4(View view) {
        this.f17061b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uk4)) {
            return false;
        }
        uk4 uk4Var = (uk4) obj;
        return this.f17061b == uk4Var.f17061b && this.f17060a.equals(uk4Var.f17060a);
    }

    public final int hashCode() {
        return this.f17060a.hashCode() + (this.f17061b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM7641q = n32.m7641q("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbM7641q.append(this.f17061b);
        sbM7641q.append("\n");
        String strConcat = sbM7641q.toString().concat("    values:");
        HashMap map = this.f17060a;
        for (String str : map.keySet()) {
            strConcat = strConcat + "    " + str + ": " + map.get(str) + "\n";
        }
        return strConcat;
    }
}
