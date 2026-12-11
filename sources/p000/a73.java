package p000;

import ai.onnxruntime.OrtProviderOptions;
import ai.onnxruntime.providers.OrtTensorRTProviderOptions;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.core.FieldFilter;
import com.google.firebase.firestore.core.Query;
import com.google.firebase.firestore.pipeline.Expression;
import com.google.firebase.firestore.util.BiFunction;
import com.google.firebase.firestore.util.IntFunction;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a73 implements OrtProviderOptions.OrtProviderSupplier, IntFunction, BiFunction, kk0, es3, Continuation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f139a;

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m192c() {
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m193d(int i, int i2) {
        throw new IndexOutOfBoundsException("position=" + i + ((Object) ", limit=") + i2);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m194e(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m195f(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m196g(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m197h(String str, int i, Object obj, Object obj2) {
        throw new IllegalStateException(str + i + obj + obj2);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m198i(String str, FieldFilter.Operator operator, Object obj) {
        throw new IllegalArgumentException(str + ((Object) operator.toString()) + obj);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m199j() {
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m200k(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m201l(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m202m(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m203n() {
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m204o(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m205p(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m206q(Object obj, Object obj2, String str) {
        throw new j40(str + obj + obj2, 1);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m207r(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m208s(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    @Override // p000.es3
    public Object apply(Object obj) {
        Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorRawQuery.moveToNext()) {
                lx4 lx4VarM3422a = C1393em.m3422a();
                lx4VarM3422a.m7335N(cursorRawQuery.getString(1));
                lx4VarM3422a.f10257d = xf3.m11289b(cursorRawQuery.getInt(2));
                String string = cursorRawQuery.getString(3);
                lx4VarM3422a.f10256c = string == null ? null : Base64.decode(string, 0);
                arrayList.add(lx4VarM3422a.m7341q());
            }
            return arrayList;
        } finally {
            cursorRawQuery.close();
        }
    }

    @Override // p000.kk0
    /* JADX INFO: renamed from: b */
    public void mo209b(uh3 uh3Var) {
        uh3Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // ai.onnxruntime.OrtProviderOptions.OrtProviderSupplier
    public long create() {
        return OrtTensorRTProviderOptions.lambda$new$0();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            C2566nj c2566nj = (C2566nj) task.getResult();
            sn5 sn5Var = sn5.f15607d;
            sn5Var.m9889j("Crashlytics report successfully enqueued to DataTransport: " + c2566nj.f11182b);
            File file = c2566nj.f11183c;
            z = true;
            if (file.delete()) {
                sn5Var.m9889j("Deleted report file: " + file.getPath());
            } else {
                sn5Var.m9891r("Crashlytics could not delete report file: " + file.getPath(), null);
            }
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ a73(int i) {
        this.f139a = i;
    }

    @Override // com.google.firebase.firestore.util.BiFunction
    public Object apply(Object obj, Object obj2) {
        Expression expression = (Expression) obj;
        switch (this.f139a) {
            case 19:
                return Expression.greaterThan(expression, obj2);
            default:
                return Expression.lessThan(expression, obj2);
        }
    }

    @Override // com.google.firebase.firestore.util.IntFunction
    public Object apply(int i) {
        return Query.lambda$convertToStages$0(i);
    }
}
