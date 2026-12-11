package p000;

import android.app.Activity;
import com.google.firebase.firestore.LoadBundleTask;
import com.google.firebase.firestore.core.FirestoreClient;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c11 implements n70 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1943a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1944b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1945c;

    public /* synthetic */ c11(int i, Object obj, Object obj2) {
        this.f1943a = i;
        this.f1944b = obj;
        this.f1945c = obj2;
    }

    @Override // p000.n70
    public final void accept(Object obj) {
        int i = this.f1943a;
        Object obj2 = this.f1945c;
        Object obj3 = this.f1944b;
        switch (i) {
            case 0:
                ((FirestoreClient) obj).loadBundle((InputStream) obj3, (LoadBundleTask) obj2);
                break;
            default:
                p24 p24Var = (p24) obj3;
                Activity activity = (Activity) obj2;
                lx4 lx4Var = p24Var.f13097e;
                if (lx4Var != null) {
                    lx4Var.m7332J(activity, p24Var.m8726a(activity));
                }
                break;
        }
    }
}
