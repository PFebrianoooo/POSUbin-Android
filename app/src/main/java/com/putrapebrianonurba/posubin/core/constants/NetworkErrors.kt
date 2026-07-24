package com.putrapebrianonurba.posubin.core.constants

enum class NetworkErrors(val message: String) {
    INVALID_USERNAME_OR_PASSWORD("Username atau password yang kamu masukkan belum sesuai. [IO-401]"),
    NO_INTERNET("Yah, internetnya tidak tersambung. [NET-001]"),
    UNSTABLE_CONNECTION("Koneksi internet kurang stabil, coba lagi ya. [NET-002]"),
    HTTP_ERROR("Maaf, sedang ada kendala. Coba lagi beberapa saat lagi. [SRV-500]"),
    UNKNOWN("Oops, terjadi kesalahan. Coba lagi ya. [SYS-999]")
}