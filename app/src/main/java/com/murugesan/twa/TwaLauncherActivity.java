package com.murugesan.twa;

import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Bundle;
import com.google.androidbrowserhelper.trusted.LauncherActivity;

/**
 * Trusted Web Activity launcher for Murugesan Jodhidam apps.
 * Opens the GitHub Pages URL in verified full-screen Chrome Custom Tab mode
 * so live HTML/SW pushes reflect automatically without rebuilding APKs.
 */
public class TwaLauncherActivity extends LauncherActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        super.onCreate(savedInstanceState);
    }

    @Override
    protected Uri getLaunchingUrl() {
        return super.getLaunchingUrl();
    }
}
