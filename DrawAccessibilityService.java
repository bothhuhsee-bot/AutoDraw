package com.example.floating;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.view.accessibility.AccessibilityEvent;

/* Gesture bridge. It deliberately does not draw automatically yet:
   image contour extraction, square-area calibration and stroke planning
   must be implemented and user-confirmed before dispatching gestures. */
public class DrawAccessibilityService extends AccessibilityService {
 @Override public void onAccessibilityEvent(AccessibilityEvent event) {}
 @Override public void onInterrupt() {}
 public void drawPath(Path path,long durationMs) {
   if(path==null || durationMs<1) return;
   GestureDescription.StrokeDescription stroke =
     new GestureDescription.StrokeDescription(path,0,durationMs);
   dispatchGesture(new GestureDescription.Builder().addStroke(stroke).build(),null,null);
 }
}
