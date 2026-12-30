/**
 * Copyright 2016 Jeffrey Sibbold
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.jsibbold.zoomage;

/** Checks the dominant drag axis against the pre-translation image bounds. */
final class PanBoundary {
    private static final float EPSILON = 0.5f;

    private PanBoundary() {}

    static boolean outward(float dx, float dy, float left, float top, float right, float bottom,
                           int width, int height) {
        if (Math.abs(dx) > Math.abs(dy)) {
            return dx > 0 ? left >= -EPSILON : right <= width + EPSILON;
        }
        return dy > 0 ? top >= -EPSILON : dy < 0 && bottom <= height + EPSILON;
    }
}
