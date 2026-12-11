package p000;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.WindowManager;
import com.zen.music.zenmusic.C1261R;
import java.util.Arrays;

/* JADX INFO: renamed from: d8 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1304d8 {

    /* JADX INFO: renamed from: a */
    public static final C1304d8 f3501a = new C1304d8();

    private C1304d8() {
    }

    /* JADX INFO: renamed from: a */
    public static void m2926a(Activity activity, String str, String str2, final InterfaceC0512c8 interfaceC0512c8) {
        activity.getClass();
        String string = activity.getString(C1261R.string.permission_not_available_title);
        string.getClass();
        int i = 1;
        String str3 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        String string2 = activity.getString(C1261R.string.permission_not_available_message);
        string2.getClass();
        try {
            new AlertDialog.Builder(activity).setTitle(str3).setMessage(String.format(string2, Arrays.copyOf(new Object[]{str2}, 1))).setPositiveButton(C1261R.string.permission_not_available_open_settings_option, new DialogInterfaceOnClickListenerC3081z7(interfaceC0512c8, 0)).setNegativeButton(R.string.no, new DialogInterfaceOnClickListenerC3081z7(interfaceC0512c8, i)).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: a8
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    C1304d8 c1304d8 = C1304d8.f3501a;
                    interfaceC0512c8.mo1863b();
                }
            }).setOnDismissListener(new DialogInterfaceOnDismissListenerC0462b8()).show();
        } catch (WindowManager.BadTokenException unused) {
            qd2.m9187b(gc2.ERROR, "Alert dialog for Android settings was skipped because the activity was unavailable to display it.");
            interfaceC0512c8.mo1863b();
        }
    }
}
