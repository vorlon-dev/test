package p000;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class e65 extends Fragment implements d72 {

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap f4126b = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final C1474gb f4127a = new C1474gb();

    @Override // p000.d72
    /* JADX INFO: renamed from: a */
    public final void mo2916a(String str, y62 y62Var) {
        this.f4127a.m4105k(str, y62Var);
    }

    @Override // p000.d72
    /* JADX INFO: renamed from: b */
    public final y62 mo2917b(Class cls, String str) {
        return (y62) cls.cast(((Map) this.f4127a.f5731c).get(str));
    }

    @Override // p000.d72
    /* JADX INFO: renamed from: c */
    public final Activity mo2918c() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f4127a.f5731c).values().iterator();
        while (it.hasNext()) {
            ((y62) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.f4127a.f5731c).values().iterator();
        while (it.hasNext()) {
            ((y62) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f4127a.m4106l(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1474gb c1474gb = this.f4127a;
        c1474gb.f5730b = 5;
        Iterator it = ((Map) c1474gb.f5731c).values().iterator();
        while (it.hasNext()) {
            ((y62) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C1474gb c1474gb = this.f4127a;
        c1474gb.f5730b = 3;
        Iterator it = ((Map) c1474gb.f5731c).values().iterator();
        while (it.hasNext()) {
            ((y62) it.next()).onResume();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f4127a.m4107m(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C1474gb c1474gb = this.f4127a;
        c1474gb.f5730b = 2;
        Iterator it = ((Map) c1474gb.f5731c).values().iterator();
        while (it.hasNext()) {
            ((y62) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        C1474gb c1474gb = this.f4127a;
        c1474gb.f5730b = 4;
        Iterator it = ((Map) c1474gb.f5731c).values().iterator();
        while (it.hasNext()) {
            ((y62) it.next()).onStop();
        }
    }
}
