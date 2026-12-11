package p000;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.pipeline.evaluation.ArrayKt;
import com.google.firebase.firestore.pipeline.evaluation.GenericsKt;
import com.google.firebase.firestore.pipeline.evaluation.LogicalKt;
import com.google.firebase.firestore.pipeline.evaluation.MapsKt;
import java.util.List;

/* JADX INFO: renamed from: vd */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2914vd implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17593a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f17594b;

    public /* synthetic */ C2914vd(int i, List list) {
        this.f17593a = i;
        this.f17594b = list;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f17593a;
        List list = this.f17594b;
        MutableDocument mutableDocument = (MutableDocument) obj;
        switch (i) {
            case 0:
                return ArrayKt.evaluateArrayIndexOf$lambda$36$lambda$35(list, mutableDocument);
            case 1:
                return ArrayKt.evaluateArrayMinimumN$lambda$22$lambda$21(list, mutableDocument);
            case 2:
                return ArrayKt.evaluateArrayLastN$lambda$14$lambda$13(list, mutableDocument);
            case 3:
                return ArrayKt.evaluateJoin$lambda$28$lambda$27(list, mutableDocument);
            case 4:
                return ArrayKt.evaluateArrayMaximum$lambda$18$lambda$17(list, mutableDocument);
            case 5:
                return ArrayKt.evaluateArrayGet$lambda$32$lambda$31(list, mutableDocument);
            case 6:
                return ArrayKt.evaluateArrayConcat$lambda$34$lambda$33(list, mutableDocument);
            case 7:
                return ArrayKt.evaluateArrayLast$lambda$10$lambda$9(list, mutableDocument);
            case 8:
                return ArrayKt.evaluateArrayFirstN$lambda$12$lambda$11(list, mutableDocument);
            case 9:
                return ArrayKt.evaluateArrayFirst$lambda$8$lambda$7(list, mutableDocument);
            case 10:
                return ArrayKt.evaluateArrayMinimum$lambda$16$lambda$15(list, mutableDocument);
            case 11:
                return ArrayKt.evaluateArrayIndexOfAll$lambda$38$lambda$37(list, mutableDocument);
            case 12:
                return ArrayKt.evaluateArrayMaximumN$lambda$26$lambda$25(list, mutableDocument);
            case 13:
                return GenericsKt.evaluateConcat$lambda$6$lambda$5(list, mutableDocument);
            case 14:
                return LogicalKt.evaluateOr$lambda$3$lambda$2(list, mutableDocument);
            case 15:
                return LogicalKt.evaluateAnd$lambda$1$lambda$0(list, mutableDocument);
            default:
                return MapsKt.evaluateMap$lambda$2$lambda$1(list, mutableDocument);
        }
    }
}
