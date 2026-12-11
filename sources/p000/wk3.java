package p000;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.pipeline.GenericArg;
import com.google.firebase.firestore.pipeline.Ordering;
import com.google.firebase.firestore.pipeline.RawStage;
import com.google.firebase.firestore.pipeline.SortStage;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wk3 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18431a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ UserDataReader f18432b;

    public /* synthetic */ wk3(UserDataReader userDataReader, int i) {
        this.f18431a = i;
        this.f18432b = userDataReader;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f18431a;
        UserDataReader userDataReader = this.f18432b;
        switch (i) {
            case 0:
                return RawStage.args$lambda$0(userDataReader, (GenericArg) obj);
            default:
                return SortStage.args$lambda$1(userDataReader, (Ordering) obj);
        }
    }
}
