/*
 * Copyright (C) 2026 SFG545
 *
 * This file is part of Orchard.
 *
 * Orchard is free software: you can redistribute it and/or modify it under the
 * terms of the GNU Affero General Public License as published by the Free
 * Software Foundation, either version 3 of the License, or (at your option) any
 * later version.
 *
 * Orchard is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR
 * A PARTICULAR PURPOSE. See the GNU Affero General Public License for more
 * details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with Orchard. If not, see <https://www.gnu.org/licenses/>.
 */


package dev.sfg.orchard.mobile.library

import dev.sfg.orchard.mobile.model.Track
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaylistDuplicatesTest {
    @Test
    fun `same id is the same song`() {
        assertTrue(Track("am.songs.1", "Faded", "Alan Walker").isSameSongAs(Track("am.songs.1", "Other", "Someone")))
    }

    @Test
    fun `matching title and artist across sources is the same song`() {
        val youtube = Track("dQw4w9WgXcQ", "Faded", "Alan Walker")
        val apple = Track("am.songs.1", " faded ", "alan walker")
        assertTrue(youtube.isSameSongAs(apple))
    }

    @Test
    fun `different song by the same artist is not a duplicate`() {
        assertFalse(Track("a", "Faded", "Alan Walker").isSameSongAs(Track("b", "Alone", "Alan Walker")))
    }

    @Test
    fun `blank titles never match`() {
        assertFalse(Track("a", "", "Alan Walker").isSameSongAs(Track("b", "", "Alan Walker")))
    }
}
