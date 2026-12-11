package p000;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f54 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zg0 f4836a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f4837b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MethodChannel.Result f4838c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ g54 f4839d;

    public f54(g54 g54Var, zg0 zg0Var, String str, MethodChannel.Result result) {
        this.f4839d = g54Var;
        this.f4836a = zg0Var;
        this.f4837b = str;
        this.f4838c = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (g54.f5638f) {
            zg0 zg0Var = this.f4836a;
            if (zg0Var != null) {
                g54.m4050a(this.f4839d, zg0Var);
            }
            try {
                if (vx5.m10768g(g54.f5639v)) {
                    Log.d("Sqflite", "delete database " + this.f4837b);
                }
                SQLiteDatabase.deleteDatabase(new File(this.f4837b));
            } catch (Exception e) {
                Log.e("Sqflite", "error " + e + " while closing database " + g54.f5643z);
            }
        }
        this.f4838c.success(null);
    }
}
