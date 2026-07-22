package com.jetbrains.sample.app

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Contoh unit test. Semua kode test diletakkan di folder `test/`
 * (terpisah dari `src/`) — Amper otomatis mengenalinya sebagai test.
 * Jalankan dengan: ./kotlin test
 */
class ExampleTest {
    @Test
    fun `dua tambah dua sama dengan empat`() {
        assertEquals(4, 2 + 2)
    }
}
