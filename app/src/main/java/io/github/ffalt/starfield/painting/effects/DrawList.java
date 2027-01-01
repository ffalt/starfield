/*
 * Starfield - Android Live Wallpaper
 * Copyright (C) 2024 https://github.com/ffalt
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 * --
 *
 * The license text is available at: http://www.gnu.org/licenses/gpl-3.0.html
 *
 * If you use Starfield in your own project or redistribute a modified version,
 * ffalt would be happy to hear about it, but this is not required.
 *
 * If you would like to use Starfield under different terms, for example in a
 * closed-source application, contact ffalt at
 * https://github.com/ffalt/starfield
 */

package io.github.ffalt.starfield.painting.effects;

final class DrawList {
    float[] x = new float[0];
    float[] y = new float[0];
    float[] radius = new float[0];
    int[] brightness = new int[0];
    float[] trailX = new float[0];
    float[] trailY = new float[0];
    int count = 0;

    void alloc(int n) {
        x = new float[n];
        y = new float[n];
        radius = new float[n];
        brightness = new int[n];
        trailX = new float[n];
        trailY = new float[n];
        count = 0;
    }
}
