package p000;

import android.database.SQLException;
import android.view.View;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.database.DatabaseIOException;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.firestore.core.Transaction;
import com.google.firebase.firestore.util.Util;
import com.zen.music.zenmusic.liquid.ZenLiquidGlassEngine;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.util.ViewUtils;
import java.io.IOException;
import okhttp3.EventListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a34 implements ListenerSet.Event, Continuation, cl4, h50, ViewUtils.ViewVisitor, MethodChannel.MethodCallHandler, EventListener.Factory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f64a;

    public /* synthetic */ a34(int i) {
        this.f64a = i;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m130c() throws na5 {
        throw new na5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m131d(int i, int i2) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m132e(int i, long j) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + j);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m133f(int i, long j, Object obj, String str) {
        throw new IllegalArgumentException((str + j + obj + i + ((Object) ")")).toString());
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m134g(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalStateException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m135h(SQLException sQLException) throws DatabaseIOException {
        throw new DatabaseIOException(sQLException);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m136i(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m137j(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m138k(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m139l(String str, Object[] objArr) {
        throw new ArrayIndexOutOfBoundsException(String.format(str, objArr));
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m140m(Throwable th) {
        throw new IllegalStateException(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m141n(int i, int i2) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + i2);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m142o(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m143q(Throwable th) {
        throw new j40(th, 13);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m144r(int i, int i2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append((Object) "serialized size must be non-negative, was ");
        sb.append(i2);
        throw new IllegalStateException(sb.toString());
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        ZenLiquidGlassEngine.register$lambda$0$0(methodCall, result);
    }

    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public Object mo146p(mj4 mj4Var) {
        switch (this.f64a) {
            case 4:
                return TransportRegistrar.lambda$getComponents$0(mj4Var);
            case 5:
                return TransportRegistrar.lambda$getComponents$1(mj4Var);
            default:
                return TransportRegistrar.lambda$getComponents$2(mj4Var);
        }
    }

    @Override // io.flutter.util.ViewUtils.ViewVisitor
    public boolean run(View view) {
        return view.hasFocus();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f64a) {
            case 2:
                return Transaction.lambda$commit$1(task);
            default:
                return Util.lambda$static$0(task);
        }
    }

    @Override // p000.cl4
    /* JADX INFO: renamed from: a */
    public void mo145a(Exception exc) {
    }
}
