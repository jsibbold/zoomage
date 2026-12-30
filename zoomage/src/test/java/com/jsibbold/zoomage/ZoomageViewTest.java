package com.jsibbold.zoomage;

import android.graphics.Bitmap;
import android.os.Looper;
import android.view.MotionEvent;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import static org.junit.Assert.*;
import static org.robolectric.Shadows.shadowOf;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 35)
public class ZoomageViewTest {
    private ZoomageView view;

    @Before public void setup() {
        view = new ZoomageView(RuntimeEnvironment.getApplication());
        view.setImageBitmap(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        view.layout(0, 0, 100, 100);
    }

    private void tap(long time) {
        for (int action : new int[]{MotionEvent.ACTION_DOWN, MotionEvent.ACTION_UP}) {
            MotionEvent event = MotionEvent.obtain(time, time + action * 10, action, 50, 50, 0);
            view.onTouchEvent(event);
            event.recycle();
        }
    }

    @Test public void doubleTapWithoutZoomNotifiesOnce() {
        List<Boolean> calls = new ArrayList<>();
        view.setDoubleTapToZoom(false);
        view.setOnDoubleTapListener((v, enabled) -> calls.add(enabled));
        tap(100);
        tap(200);
        assertEquals(java.util.Collections.singletonList(false), calls);
        assertEquals(1f, view.getCurrentScaleFactor(), 0f);
    }

    @Test public void scaleTracksAnimationAndImmediateResetWithoutTapListener() {
        List<Float> scales = new ArrayList<>();
        view.setOnScaleChangeListener(scales::add);
        view.setScaleRange(1f, 2f);
        tap(100);
        tap(200);
        shadowOf(Looper.getMainLooper()).idleFor(500, TimeUnit.MILLISECONDS);
        assertEquals(2f, view.getCurrentScaleFactor(), 0.001f);
        assertEquals(2f, scales.get(scales.size() - 1), 0.001f);
        view.reset(false);
        assertEquals(1f, scales.get(scales.size() - 1), 0.001f);
    }

    @Test public void clickAndDoubleTapCoexist() {
        List<String> calls = new ArrayList<>();
        view.setOnClickListener(v -> calls.add("single"));
        view.setOnDoubleTapListener((v, enabled) -> calls.add("double"));
        tap(100);
        shadowOf(Looper.getMainLooper()).idleFor(500, TimeUnit.MILLISECONDS);
        tap(700);
        tap(800);
        shadowOf(Looper.getMainLooper()).idleFor(500, TimeUnit.MILLISECONDS);
        assertEquals(java.util.Arrays.asList("single", "double"), calls);
        assertTrue(view.getCurrentScaleFactor() > 1f);
    }

    @Test public void replacingImageClearsZoom() {
        tap(100);
        tap(200);
        shadowOf(Looper.getMainLooper()).idleFor(500, TimeUnit.MILLISECONDS);
        assertTrue(view.getCurrentScaleFactor() > 1f);
        view.setImageBitmap(Bitmap.createBitmap(200, 200, Bitmap.Config.ARGB_8888));
        assertEquals(1f, view.getCurrentScaleFactor(), 0f);
    }

    @Test public void restrictedDragReleasesOnlyOutwardMovement() {
        view.setRestrictBounds(true);
        tap(100);
        tap(200);
        shadowOf(Looper.getMainLooper()).idleFor(500, TimeUnit.MILLISECONDS);
        drag(800, 0, 50, true);
        drag(820, 150, 50, true);
        drag(840, 160, 50, false);
        drag(860, 140, 50, true);
    }

    private void drag(long time, int offset, float y, boolean interceptBlocked) {
        int action = offset == 0 ? MotionEvent.ACTION_DOWN : MotionEvent.ACTION_MOVE;
        MotionEvent event = MotionEvent.obtain(800, time, action, 50 + offset, y, 0);
        view.onTouchEvent(event);
        assertEquals(interceptBlocked, view.disallowParentTouch(event));
        event.recycle();
    }
}
