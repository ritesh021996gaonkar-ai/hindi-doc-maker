package in.gaonkar.hindidocmaker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.getcapacitor.CapacitorWebView;

/** While a video is being made, the page is told it is still on screen when the app is minimized,
 *  so Android's WebView does not slow down or freeze its timers (pictures, voice and building the video keep going). */
public class KeepVisibleWebView extends CapacitorWebView {
    public KeepVisibleWebView(Context context, AttributeSet attrs) { super(context, attrs); }

    @Override
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(KeepAliveService.running ? View.VISIBLE : visibility);
    }

    @Override
    protected void onVisibilityChanged(View changedView, int visibility) {
        super.onVisibilityChanged(changedView, KeepAliveService.running ? View.VISIBLE : visibility);
    }
}
