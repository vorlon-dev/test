package p000;

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j81 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8253a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f8254b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8255c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Serializable f8256d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f8257e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f8258f;

    public /* synthetic */ j81(js5 js5Var, int i, Exception exc, byte[] bArr, Map map) {
        this.f8255c = js5Var;
        this.f8254b = i;
        this.f8256d = exc;
        this.f8257e = bArr;
        this.f8258f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8253a;
        Object obj = this.f8258f;
        Object obj2 = this.f8257e;
        Serializable serializable = this.f8256d;
        Object obj3 = this.f8255c;
        switch (i) {
            case 0:
                for (int i2 = 0; i2 < this.f8254b; i2++) {
                    View view = (View) ((ArrayList) obj3).get(i2);
                    String str = (String) ((ArrayList) serializable).get(i2);
                    WeakHashMap weakHashMap = cs4.f3237a;
                    view.setTransitionName(str);
                    ((View) ((ArrayList) obj2).get(i2)).setTransitionName((String) ((ArrayList) obj).get(i2));
                }
                break;
            default:
                js5 js5Var = (js5) obj3;
                ((ey5) js5Var.f8688f).mo3483b(js5Var.f8686d, this.f8254b, (Exception) serializable, (byte[]) obj2, (Map) obj);
                break;
        }
    }

    public j81(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f8254b = i;
        this.f8255c = arrayList;
        this.f8256d = arrayList2;
        this.f8257e = arrayList3;
        this.f8258f = arrayList4;
    }
}
