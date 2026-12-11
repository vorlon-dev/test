package p000;

import android.media.AudioManager;
import androidx.media3.common.audio.AudioFocusManager;

/* JADX INFO: renamed from: ag */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0023ag implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AudioFocusManager f274a;

    public /* synthetic */ C0023ag(AudioFocusManager audioFocusManager) {
        this.f274a = audioFocusManager;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.f274a.handlePlatformAudioFocusChange(i);
    }
}
