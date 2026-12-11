package com.ryanheise.audioservice;

import android.content.Context;
import android.os.Bundle;
import io.flutter.embedding.android.FlutterFragmentActivity;
import io.flutter.embedding.engine.FlutterEngine;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class AudioServiceFragmentActivity extends FlutterFragmentActivity {
    @Override // io.flutter.embedding.android.FlutterFragmentActivity
    public String getCachedEngineId() {
        AudioServicePlugin.getFlutterEngine(this);
        return AudioServicePlugin.getFlutterEngineId();
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity
    public String getInitialRoute() {
        return super.getInitialRoute();
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, p000.y61, p000.d50, p000.c50, android.app.Activity
    public void onCreate(Bundle bundle) {
        AudioServicePlugin.getFlutterEngine(this);
        super.onCreate(bundle);
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, io.flutter.embedding.android.FlutterEngineProvider
    public FlutterEngine provideFlutterEngine(Context context) {
        return AudioServicePlugin.getFlutterEngine(context);
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity
    public boolean shouldDestroyEngineWithHost() {
        return false;
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity
    public boolean shouldHandleDeeplinking() {
        return super.shouldHandleDeeplinking();
    }
}
