package in.gaonkar.hindidocmaker;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.WindowManager;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(KeepAlivePlugin.class);
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        // The page engine runs in its own process. By default Android lowers it (and often kills it) when the
        // app is minimized — that is what reset the app. Keep it important even when not on screen.
        if (Build.VERSION.SDK_INT >= 26) {
            try { getBridge().getWebView().setRendererPriorityPolicy(android.webkit.WebView.RENDERER_PRIORITY_IMPORTANT, false); } catch (Exception ignored) { }
        }
        if (Build.VERSION.SDK_INT >= 33
                && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 7);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        // keep JavaScript running while minimized (network work continues)
        try { getBridge().getWebView().resumeTimers(); } catch (Exception ignored) { }
    }

    @Override
    public void onStop() {
        super.onStop();
        // while a video is being made, keep the page running at full speed in the background
        if (KeepAliveService.running) {
            try { getBridge().getWebView().onResume(); getBridge().getWebView().resumeTimers(); } catch (Exception ignored) { }
        }
    }

    @Override
    public void onDestroy() {
        try { stopService(new Intent(this, KeepAliveService.class)); } catch (Exception ignored) { }
        super.onDestroy();
    }
}
