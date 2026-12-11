package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rq0 implements dj0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ w62 f14940a;

    public rq0(EmojiCompatInitializer emojiCompatInitializer, w62 w62Var) {
        this.f14940a = w62Var;
    }

    @Override // p000.dj0
    /* JADX INFO: renamed from: o */
    public final void mo3120o(f72 f72Var) {
        (Build.VERSION.SDK_INT >= 28 ? a60.m176a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC2539mv(1), 500L);
        this.f14940a.mo4829b(this);
    }
}
