package p000;

import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zd1 implements Continuation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20445a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f20446b;

    public /* synthetic */ zd1(w92 w92Var, String str) {
        this.f20446b = str;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) throws ExecutionException {
        int i = this.f20445a;
        String str = this.f20446b;
        switch (i) {
            case 0:
                if (!task.isSuccessful()) {
                    throw new ExecutionException(task.getException());
                }
                String str2 = (String) task.getResult();
                if (TextUtils.isEmpty(str2) || !str2.endsWith(str)) {
                    throw new ExecutionException(new IllegalArgumentException("Unexpected Error: FID NOT matching!"));
                }
                return str;
            default:
                return !task.isSuccessful() ? Tasks.forException(w92.m10898c(task)) : Tasks.forResult(new Pair((String) task.getResult(), str));
        }
    }

    public /* synthetic */ zd1(String str) {
        this.f20446b = str;
    }
}
