package com.ryanheise.audioservice;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class MediaButtonReceiver extends androidx.media.session.MediaButtonReceiver {
    public static final String ACTION_NOTIFICATION_DELETE = "com.ryanheise.audioservice.intent.action.ACTION_NOTIFICATION_DELETE";

    @Override // androidx.media.session.MediaButtonReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AudioService audioService;
        if (intent == null || !ACTION_NOTIFICATION_DELETE.equals(intent.getAction()) || (audioService = AudioService.instance) == null) {
            super.onReceive(context, intent);
        } else {
            audioService.handleDeleteNotification();
        }
    }
}
