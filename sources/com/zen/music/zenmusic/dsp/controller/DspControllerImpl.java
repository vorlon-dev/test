package com.zen.music.zenmusic.dsp.controller;

import androidx.media3.common.audio.AudioProcessor;
import com.zen.music.zenmusic.dsp.audio.AutomixDuckAudioProcessor;
import com.zen.music.zenmusic.dsp.audio.CustomEqualizerAudioProcessor;
import com.zen.music.zenmusic.dsp.audio.StereoWidenerAudioProcessor;
import com.zen.music.zenmusic.dsp.core.models.SavedEQProfile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.Unit;
import p000.c64;
import p000.cr2;
import p000.e64;
import p000.h10;
import p000.jl3;
import p000.mr0;
import p000.n32;
import p000.oe4;
import p000.pd6;
import p000.qe4;
import p000.si0;
import p000.w95;
import p000.yk3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DspControllerImpl implements DspController {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DspController";
    private final cr2 _activeProfile;
    private final cr2 _isEnabled;
    private final cr2 _stereoWidth;
    private final c64 activeProfile;
    private final c64 isEnabled;
    private volatile SavedEQProfile pendingProfile;
    private volatile boolean shouldDisable;
    private final c64 stereoWidth;
    private final CopyOnWriteArrayList<CustomEqualizerAudioProcessor> eqProcessors = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<StereoWidenerAudioProcessor> widenerProcessors = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<AutomixDuckAudioProcessor> duckProcessors = new CopyOnWriteArrayList<>();

    public DspControllerImpl() {
        e64 e64VarM8856b = pd6.m8856b(null);
        this._activeProfile = e64VarM8856b;
        this.activeProfile = new jl3(e64VarM8856b);
        e64 e64VarM8856b2 = pd6.m8856b(Boolean.FALSE);
        this._isEnabled = e64VarM8856b2;
        this.isEnabled = new jl3(e64VarM8856b2);
        e64 e64VarM8856b3 = pd6.m8856b(Float.valueOf(1.0f));
        this._stereoWidth = e64VarM8856b3;
        this.stereoWidth = new jl3(e64VarM8856b3);
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void addAudioProcessor(CustomEqualizerAudioProcessor customEqualizerAudioProcessor) {
        customEqualizerAudioProcessor.getClass();
        this.eqProcessors.add(customEqualizerAudioProcessor);
        oe4 oe4Var = qe4.f14116a;
        oe4Var.m8116g(TAG);
        oe4Var.mo8113a(n32.m7629e(this.eqProcessors.size(), "CustomEqualizerAudioProcessor added. Total: "), new Object[0]);
        if (this.shouldDisable) {
            customEqualizerAudioProcessor.disable();
        } else if (this.pendingProfile != null) {
            SavedEQProfile savedEQProfile = this.pendingProfile;
            savedEQProfile.getClass();
            customEqualizerAudioProcessor.applyProfile(savedEQProfile.getParametricEQ());
        }
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void addDuckProcessor(AutomixDuckAudioProcessor automixDuckAudioProcessor) {
        automixDuckAudioProcessor.getClass();
        this.duckProcessors.add(automixDuckAudioProcessor);
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void addStereoWidener(StereoWidenerAudioProcessor stereoWidenerAudioProcessor) {
        stereoWidenerAudioProcessor.getClass();
        stereoWidenerAudioProcessor.setWidth(((Number) ((e64) this._stereoWidth).m3322c()).floatValue());
        this.widenerProcessors.add(stereoWidenerAudioProcessor);
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    /* JADX INFO: renamed from: applyProfile-IoAF18A */
    public Object mo12155applyProfileIoAF18A(SavedEQProfile savedEQProfile) {
        savedEQProfile.getClass();
        this.pendingProfile = savedEQProfile;
        this.shouldDisable = false;
        e64 e64Var = (e64) this._activeProfile;
        e64Var.getClass();
        Exception exc = null;
        e64Var.m3323d(null, savedEQProfile);
        cr2 cr2Var = this._isEnabled;
        Boolean bool = Boolean.TRUE;
        e64 e64Var2 = (e64) cr2Var;
        e64Var2.getClass();
        e64Var2.m3323d(null, bool);
        if (this.eqProcessors.isEmpty()) {
            oe4 oe4Var = qe4.f14116a;
            oe4Var.m8116g(TAG);
            oe4Var.mo8115f(n32.m7632h("No audio processors registered yet. Storing profile as pending: ", savedEQProfile.getName()), new Object[0]);
            return Result.m12273constructorimpl(Unit.INSTANCE);
        }
        Iterator<T> it = this.eqProcessors.iterator();
        boolean z = true;
        while (it.hasNext()) {
            try {
                ((CustomEqualizerAudioProcessor) it.next()).applyProfile(savedEQProfile.getParametricEQ());
            } catch (Exception e) {
                oe4 oe4Var2 = qe4.f14116a;
                oe4Var2.m8116g(TAG);
                oe4Var2.mo8114b(e, "Failed to apply profile to processor", new Object[0]);
                exc = e;
                z = false;
            }
        }
        if (z) {
            return Result.m12273constructorimpl(Unit.INSTANCE);
        }
        if (exc == null) {
            exc = new Exception("Unknown error applying EQ profile");
        }
        return Result.m12273constructorimpl(new Result.Failure(exc));
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public PlayerDspProcessors createProcessors() {
        CustomEqualizerAudioProcessor customEqualizerAudioProcessor = new CustomEqualizerAudioProcessor();
        AutomixDuckAudioProcessor automixDuckAudioProcessor = new AutomixDuckAudioProcessor(0.0d, 0.0d, 3, null);
        StereoWidenerAudioProcessor stereoWidenerAudioProcessor = new StereoWidenerAudioProcessor();
        stereoWidenerAudioProcessor.setWidth(((Number) ((e64) this._stereoWidth).m3322c()).floatValue());
        addAudioProcessor(customEqualizerAudioProcessor);
        addDuckProcessor(automixDuckAudioProcessor);
        addStereoWidener(stereoWidenerAudioProcessor);
        return new PlayerDspProcessors(customEqualizerAudioProcessor, automixDuckAudioProcessor, stereoWidenerAudioProcessor);
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void disable() {
        disableEqualizer();
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void disableEqualizer() {
        this.shouldDisable = true;
        this.pendingProfile = null;
        e64 e64Var = (e64) this._activeProfile;
        e64Var.getClass();
        e64Var.m3323d(null, yk3.f19809c);
        cr2 cr2Var = this._isEnabled;
        Boolean bool = Boolean.FALSE;
        e64 e64Var2 = (e64) cr2Var;
        e64Var2.getClass();
        e64Var2.m3323d(null, bool);
        if (this.eqProcessors.isEmpty()) {
            oe4 oe4Var = qe4.f14116a;
            oe4Var.m8116g(TAG);
            oe4Var.mo8115f("No audio processors registered yet. Storing disable as pending", new Object[0]);
            return;
        }
        Iterator<T> it = this.eqProcessors.iterator();
        while (it.hasNext()) {
            try {
                ((CustomEqualizerAudioProcessor) it.next()).disable();
            } catch (Exception e) {
                oe4 oe4Var2 = qe4.f14116a;
                oe4Var2.m8116g(TAG);
                oe4Var2.mo8114b(e, "Failed to disable equalizer on processor", new Object[0]);
            }
        }
        oe4 oe4Var3 = qe4.f14116a;
        oe4Var3.m8116g(TAG);
        oe4Var3.mo8113a("Equalizer disabled on all processors", new Object[0]);
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public c64 getActiveProfile() {
        return this.activeProfile;
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public List<AudioProcessor> getAudioProcessors() {
        if (this.eqProcessors.isEmpty() && this.widenerProcessors.isEmpty() && this.duckProcessors.isEmpty()) {
            return mr0.f10746a;
        }
        ArrayList arrayList = new ArrayList();
        CustomEqualizerAudioProcessor customEqualizerAudioProcessor = (CustomEqualizerAudioProcessor) h10.m4362D0(this.eqProcessors);
        if (customEqualizerAudioProcessor != null) {
            arrayList.add(customEqualizerAudioProcessor);
        }
        AutomixDuckAudioProcessor automixDuckAudioProcessor = (AutomixDuckAudioProcessor) h10.m4362D0(this.duckProcessors);
        if (automixDuckAudioProcessor != null) {
            arrayList.add(automixDuckAudioProcessor);
        }
        StereoWidenerAudioProcessor stereoWidenerAudioProcessor = (StereoWidenerAudioProcessor) h10.m4362D0(this.widenerProcessors);
        if (stereoWidenerAudioProcessor != null) {
            arrayList.add(stereoWidenerAudioProcessor);
        }
        return arrayList;
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public c64 getStereoWidth() {
        return this.stereoWidth;
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public c64 isEnabled() {
        return this.isEnabled;
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public boolean isInitialized() {
        return !this.eqProcessors.isEmpty();
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void release() {
        this.eqProcessors.clear();
        this.widenerProcessors.clear();
        this.duckProcessors.clear();
        oe4 oe4Var = qe4.f14116a;
        oe4Var.m8116g(TAG);
        oe4Var.mo8113a("All DSP processors released", new Object[0]);
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void releaseProcessors(PlayerDspProcessors playerDspProcessors) {
        playerDspProcessors.getClass();
        removeAudioProcessor(playerDspProcessors.getEqualizer());
        removeDuckProcessor(playerDspProcessors.getDuckProcessor());
        removeStereoWidener(playerDspProcessors.getStereoWidener());
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void removeAudioProcessor(CustomEqualizerAudioProcessor customEqualizerAudioProcessor) {
        customEqualizerAudioProcessor.getClass();
        this.eqProcessors.remove(customEqualizerAudioProcessor);
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void removeDuckProcessor(AutomixDuckAudioProcessor automixDuckAudioProcessor) {
        automixDuckAudioProcessor.getClass();
        this.duckProcessors.remove(automixDuckAudioProcessor);
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void removeStereoWidener(StereoWidenerAudioProcessor stereoWidenerAudioProcessor) {
        stereoWidenerAudioProcessor.getClass();
        this.widenerProcessors.remove(stereoWidenerAudioProcessor);
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void setAutoMixDuck(float f) {
        float fM10940e = w95.m10940e(f, 0.0f, 1.0f);
        Iterator<T> it = this.duckProcessors.iterator();
        while (it.hasNext()) {
            ((AutomixDuckAudioProcessor) it.next()).setMix(fM10940e);
        }
    }

    @Override // com.zen.music.zenmusic.dsp.controller.DspController
    public void setStereoWidth(float f) {
        float fM10940e = w95.m10940e(f, 1.0f, 2.0f);
        cr2 cr2Var = this._stereoWidth;
        Float fValueOf = Float.valueOf(fM10940e);
        e64 e64Var = (e64) cr2Var;
        e64Var.getClass();
        e64Var.m3323d(null, fValueOf);
        Iterator<T> it = this.widenerProcessors.iterator();
        while (it.hasNext()) {
            ((StereoWidenerAudioProcessor) it.next()).setWidth(fM10940e);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }
}
