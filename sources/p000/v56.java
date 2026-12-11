package p000;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v56 {

    /* JADX INFO: renamed from: a */
    public final int f17477a;

    /* JADX INFO: renamed from: b */
    public final TaskCompletionSource f17478b = new TaskCompletionSource();

    /* JADX INFO: renamed from: c */
    public final int f17479c;

    /* JADX INFO: renamed from: d */
    public final Bundle f17480d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f17481e;

    public v56(int i, int i2, Bundle bundle, int i3) {
        this.f17481e = i3;
        this.f17477a = i;
        this.f17479c = i2;
        this.f17480d = bundle;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10584a() {
        switch (this.f17481e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10585b(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String string = toString();
            String strValueOf = String.valueOf(bundle);
            Log.d("MessengerIpcClient", ba0.m1380s(new StringBuilder(string.length() + 16 + strValueOf.length()), "Finishing ", string, " with ", strValueOf));
        }
        this.f17478b.setResult(bundle);
    }

    /* JADX INFO: renamed from: c */
    public final void m10586c(ow3 ow3Var) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String string = toString();
            String string2 = ow3Var.toString();
            Log.d("MessengerIpcClient", ba0.m1380s(new StringBuilder(string.length() + 14 + string2.length()), "Failing ", string, " with ", string2));
        }
        this.f17478b.setException(ow3Var);
    }

    public final String toString() {
        int i = this.f17479c;
        int length = String.valueOf(i).length();
        int i2 = this.f17477a;
        int length2 = String.valueOf(i2).length();
        boolean zM10584a = m10584a();
        StringBuilder sb = new StringBuilder(length + 19 + length2 + 8 + String.valueOf(zM10584a).length() + 1);
        sb.append("Request { what=");
        sb.append(i);
        sb.append(" id=");
        sb.append(i2);
        sb.append(" oneWay=");
        sb.append(zM10584a);
        sb.append("}");
        return sb.toString();
    }
}
