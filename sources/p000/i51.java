package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i51 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6968a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f6969b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f6970c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f6971d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f6972e;

    public /* synthetic */ i51(String str, Context context, Object obj, int i, int i2) {
        this.f6968a = i2;
        this.f6969b = str;
        this.f6970c = context;
        this.f6972e = obj;
        this.f6971d = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f6968a;
        int i2 = this.f6971d;
        Object obj = this.f6972e;
        Context context = this.f6970c;
        String str = this.f6969b;
        switch (i) {
            case 0:
                Object[] objArr = {(f51) obj};
                ArrayList arrayList = new ArrayList(1);
                Object obj2 = objArr[0];
                Objects.requireNonNull(obj2);
                arrayList.add(obj2);
                return l51.m7103b(str, context, Collections.unmodifiableList(arrayList), i2);
            default:
                try {
                    return l51.m7103b(str, context, (ArrayList) obj, i2);
                } catch (Throwable unused) {
                    return new k51(-3);
                }
        }
    }
}
