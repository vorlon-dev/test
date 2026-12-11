package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import java.io.File;
import p000.ExecutorC2605od;
import p000.kl5;
import p000.nz1;
import p000.qg3;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    public static final String ACTION_BENCHMARK_OPERATION = "androidx.profileinstaller.action.BENCHMARK_OPERATION";
    public static final String ACTION_INSTALL_PROFILE = "androidx.profileinstaller.action.INSTALL_PROFILE";
    public static final String ACTION_SAVE_PROFILE = "androidx.profileinstaller.action.SAVE_PROFILE";
    public static final String ACTION_SKIP_FILE = "androidx.profileinstaller.action.SKIP_FILE";
    private static final String EXTRA_BENCHMARK_OPERATION = "EXTRA_BENCHMARK_OPERATION";
    private static final String EXTRA_BENCHMARK_OPERATION_DROP_SHADER_CACHE = "DROP_SHADER_CACHE";
    private static final String EXTRA_SKIP_FILE_OPERATION = "EXTRA_SKIP_FILE_OPERATION";
    private static final String EXTRA_SKIP_FILE_OPERATION_DELETE = "DELETE_SKIP_FILE";
    private static final String EXTRA_SKIP_FILE_OPERATION_WRITE = "WRITE_SKIP_FILE";

    public static void saveProfile(qg3 qg3Var) {
        Process.sendSignal(Process.myPid(), 10);
        qg3Var.mo6386g(12, null);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (ACTION_INSTALL_PROFILE.equals(action)) {
            ym4.m11681N(context, new ExecutorC2605od(1), new kl5(this, 21), true);
            return;
        }
        if (!ACTION_SKIP_FILE.equals(action)) {
            if (ACTION_SAVE_PROFILE.equals(action)) {
                saveProfile(new kl5(this, 21));
                return;
            }
            if (!ACTION_BENCHMARK_OPERATION.equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string = extras.getString(EXTRA_BENCHMARK_OPERATION);
            kl5 kl5Var = new kl5(this, 21);
            if (!EXTRA_BENCHMARK_OPERATION_DROP_SHADER_CACHE.equals(string)) {
                kl5Var.mo6386g(16, null);
                return;
            }
            if (nz1.m7914n(Build.VERSION.SDK_INT >= 34 ? context.createDeviceProtectedStorageContext().getCacheDir() : context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
                kl5Var.mo6386g(14, null);
                return;
            } else {
                kl5Var.mo6386g(15, null);
                return;
            }
        }
        Bundle extras2 = intent.getExtras();
        if (extras2 != null) {
            String string2 = extras2.getString(EXTRA_SKIP_FILE_OPERATION);
            if (!EXTRA_SKIP_FILE_OPERATION_WRITE.equals(string2)) {
                if (EXTRA_SKIP_FILE_OPERATION_DELETE.equals(string2)) {
                    new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                    Log.d("ProfileInstaller", "RESULT_DELETE_SKIP_FILE_SUCCESS");
                    setResultCode(11);
                    return;
                }
                return;
            }
            kl5 kl5Var2 = new kl5(this, 21);
            try {
                ym4.m11709x(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                kl5Var2.mo6386g(10, null);
            } catch (PackageManager.NameNotFoundException e) {
                kl5Var2.mo6386g(7, e);
            }
        }
    }
}
